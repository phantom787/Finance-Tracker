package com.financetracker.ui.transactions

import android.app.Application
import androidx.lifecycle.*
import com.financetracker.FinanceApp
import com.financetracker.data.models.*
import com.financetracker.ui.dashboard.TransactionListItem
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*

class TransactionsViewModel(app: Application) : AndroidViewModel(app) {
    private val financeApp = app as FinanceApp
    private val repo = financeApp.repository
    private val prefs = financeApp.prefs

    private val _typeFilter = MutableStateFlow<TransactionType?>(null)
    private val _categoryFilter = MutableStateFlow<String?>(null)
    private val _searchQuery = MutableStateFlow("")
    private val _isSyncedFilter = MutableStateFlow<Boolean?>(null)

    private val userId: Flow<Long> = prefs.userIdFlow()

    @OptIn(ExperimentalCoroutinesApi::class)
    val allTransactions: StateFlow<List<AppTransaction>> = userId
        .flatMapLatest { id ->
            if (id == -1L) flowOf(emptyList())
            else repo.getAllTransactions(id)
        }
        .flowOn(Dispatchers.IO)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val filteredTransactions: StateFlow<List<TransactionListItem>> = combine(
        allTransactions, _typeFilter, _categoryFilter, _searchQuery, _isSyncedFilter
    ) { txns, type, cat, query, isSynced ->
        val filtered = txns.filter { t ->
            val matchType = type == null || t.type == type
            val matchCat = cat == null || t.category.equals(cat, ignoreCase = true)
            val matchSync = isSynced == null || t.isSynced == isSynced
            val matchSearch = query.isBlank() ||
                t.description.contains(query, ignoreCase = true) ||
                t.merchant.contains(query, ignoreCase = true) ||
                t.category.contains(query, ignoreCase = true)
            matchType && matchCat && matchSearch && matchSync
        }
        groupTransactions(filtered)
    }
    .flowOn(Dispatchers.Default)
    .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val categories: Flow<List<Category>> = repo.getAllCategories()

    private fun groupTransactions(transactions: List<AppTransaction>): List<TransactionListItem> {
        val groupedList = mutableListOf<TransactionListItem>()
        val dateFormat = SimpleDateFormat("EEE, dd MMM yyyy", Locale.getDefault())
        val today = Calendar.getInstance()
        val yesterday = Calendar.getInstance().apply { add(Calendar.DATE, -1) }

        transactions.groupBy {
            val cal = Calendar.getInstance().apply { timeInMillis = it.date }
            when {
                isSameDay(cal, today) -> "Today"
                isSameDay(cal, yesterday) -> "Yesterday"
                else -> dateFormat.format(Date(it.date))
            }
        }.forEach { (date, items) ->
            groupedList.add(TransactionListItem.Header(date))
            groupedList.addAll(items.map { TransactionListItem.Transaction(it) })
        }
        return groupedList
    }

    private fun isSameDay(cal1: Calendar, cal2: Calendar): Boolean {
        return cal1.get(Calendar.YEAR) == cal2.get(Calendar.YEAR) &&
                cal1.get(Calendar.DAY_OF_YEAR) == cal2.get(Calendar.DAY_OF_YEAR)
    }

    fun setTypeFilter(type: TransactionType?) { _typeFilter.value = type }
    fun setCategoryFilter(cat: String?) { _categoryFilter.value = cat }
    fun setSearch(q: String) { _searchQuery.value = q }
    fun setIsSyncedFilter(isSynced: Boolean?) { _isSyncedFilter.value = isSynced }

    fun deleteTransaction(t: AppTransaction) {
        viewModelScope.launch { repo.deleteTransaction(t) }
    }

    fun recategorize(transaction: AppTransaction, newCategory: Category) {
        viewModelScope.launch {
            val uid = prefs.getCurrentUserId()
            if (uid == -1L) return@launch
            if (transaction.merchant.isNotBlank()) {
                repo.recategorizeMerchant(uid, transaction.merchant, newCategory)
            } else {
                repo.updateTransaction(transaction.copy(
                    categoryId = newCategory.id,
                    category = newCategory.name
                ))
            }
        }
    }

    fun recategorizeToChama(transaction: AppTransaction, chama: Chama) {
        viewModelScope.launch {
            val uid = prefs.getCurrentUserId()
            if (uid == -1L) return@launch
            
            repo.updateTransaction(transaction.copy(
                category = "Chama"
            ))
            
            val contribution = ChamaContribution(
                chamaId = chama.id,
                userId = uid,
                amount = transaction.amount,
                date = transaction.date,
                reference = transaction.reference ?: transaction.merchant
            )
            repo.addContribution(contribution)
        }
    }

    fun getUserChamas(userId: Long) = repo.getUserChamas(userId)

    fun createChama(name: String, description: String) {
        viewModelScope.launch {
            val id = prefs.getCurrentUserId()
            if (id != -1L) {
                val newChamaId = repo.createChama(Chama(name = name, description = description, adminId = id))
                repo.joinChama(ChamaMember(chamaId = newChamaId, userId = id, role = "ADMIN"))
            }
        }
    }

    fun createNewCategory(name: String) {
        viewModelScope.launch {
            val category = Category(
                name = name,
                icon = "📁",
                colorHex = "#9E9E9E"
            )
            repo.addCategory(category)
        }
    }
}
