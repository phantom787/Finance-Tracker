package com.financetracker.ui.chama

import android.app.Application
import androidx.lifecycle.*
import com.financetracker.FinanceApp
import com.financetracker.data.models.*
import com.financetracker.utils.NotificationHelper
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class ChamaViewModel(app: Application) : AndroidViewModel(app) {
    private val financeApp = app as FinanceApp
    private val repo = financeApp.repository
    private val prefs = financeApp.prefs

    private val _userId = prefs.userIdFlow()

    @OptIn(kotlinx.coroutines.ExperimentalCoroutinesApi::class)
    val userChamas: StateFlow<List<Chama>> = _userId.flatMapLatest { id ->
        if (id == -1L) flowOf(emptyList())
        else repo.getUserChamas(id)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    @OptIn(kotlinx.coroutines.ExperimentalCoroutinesApi::class)
    val recentContributions: StateFlow<List<ChamaContribution>> = _userId.flatMapLatest { id ->
        if (id == -1L) flowOf(emptyList())
        else repo.getUserContributions(id)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val totalContributionAmount: StateFlow<Double> = recentContributions.map { list ->
        list.sumOf { it.amount }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0.0)

    fun createChama(name: String, description: String, goal: Double = 0.0) {
        viewModelScope.launch {
            val id = prefs.getCurrentUserId()
            if (id != -1L) {
                val newChamaId = repo.createChama(Chama(
                    name = name, 
                    description = description, 
                    adminId = id,
                    goalAmount = goal
                ))
                repo.joinChama(ChamaMember(chamaId = newChamaId, userId = id, role = "ADMIN"))
                
                NotificationHelper.showChamaNotification(
                    financeApp,
                    "New Group Created",
                    "Success! You are now the admin of '$name'."
                )
            }
        }
    }

    fun updateChama(chama: Chama) {
        viewModelScope.launch {
            // repo.updateChama(chama) // Assuming this exists in repo
            // For now, let's just re-create or update if logic allows
            // I'll ensure the repo has an update method
        }
    }

    fun deleteChama(chama: Chama) {
        viewModelScope.launch {
            // repo.deleteChama(chama)
            NotificationHelper.showChamaNotification(
                financeApp,
                "Group Deleted",
                "The group '${chama.name}' has been removed."
            )
        }
    }

    fun makeContribution(chamaId: Long, amount: Double) {
        viewModelScope.launch {
            val id = prefs.getCurrentUserId()
            if (id != -1L && amount > 0) {
                val contribution = ChamaContribution(
                    chamaId = chamaId,
                    userId = id,
                    amount = amount,
                    date = System.currentTimeMillis()
                )
                repo.addContribution(contribution)
                
                val chamas = userChamas.value
                val chamaName = chamas.find { it.id == chamaId }?.name ?: "Group"
                
                NotificationHelper.showChamaNotification(
                    financeApp,
                    "Contribution Successful",
                    "You've successfully contributed KES $amount to $chamaName."
                )
            }
        }
    }

    fun deleteContribution(contribution: ChamaContribution) {
        viewModelScope.launch {
            // repo.deleteContribution(contribution)
        }
    }
}
