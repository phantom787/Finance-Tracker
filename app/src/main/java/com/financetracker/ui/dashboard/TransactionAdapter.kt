package com.financetracker.ui.dashboard

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.financetracker.R
import com.financetracker.data.models.AppTransaction
import com.financetracker.data.models.TransactionType
import com.financetracker.databinding.ItemTransactionBinding
import com.financetracker.databinding.ItemTransactionHeaderBinding
import com.financetracker.utils.CurrencyFormatter
import java.text.SimpleDateFormat
import java.util.*

sealed class TransactionListItem {
    data class Header(val date: String) : TransactionListItem()
    data class Transaction(val transaction: AppTransaction) : TransactionListItem()
}

class TransactionAdapter(
    private val onClick: (AppTransaction) -> Unit
) : ListAdapter<TransactionListItem, RecyclerView.ViewHolder>(DiffCallback) {

    private val VIEW_TYPE_HEADER = 0
    private val VIEW_TYPE_TRANSACTION = 1

    inner class TransactionViewHolder(val binding: ItemTransactionBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(txn: AppTransaction) {
            binding.apply {
                tvDescription.text = txn.description.ifBlank {
                    txn.merchant.ifBlank { "Transaction" }
                }
                tvCategory.text = txn.category
                tvDate.text = formatTime(txn.date)

                val isIncome = txn.type == TransactionType.INCOME
                val sign = if (isIncome) "+" else "-"
                tvAmount.text = "$sign ${CurrencyFormatter.format(txn.amount)}"
                tvAmount.setTextColor(
                    if (isIncome) Color.parseColor("#4CAF50") else Color.parseColor("#F44336")
                )

                // Category icon background
                val iconBg = getCategoryColor(txn.category)
                viewCategoryIcon.setBackgroundColor(Color.parseColor(iconBg))
                tvCategoryInitial.text = txn.category.firstOrNull()?.uppercase() ?: "?"

                // Balance display - enforced visibility if data exists
                if (txn.balanceAfter != null) {
                    tvBalance.visibility = View.VISIBLE
                    tvBalance.text = "Bal: ${CurrencyFormatter.format(txn.balanceAfter)}"
                } else {
                    tvBalance.visibility = View.GONE
                }

                // Transaction Cost display - enforced visibility if data exists
                if (txn.transactionCost != null) {
                    tvCost.visibility = View.VISIBLE
                    tvCost.text = "Fee: ${CurrencyFormatter.format(txn.transactionCost)}"
                } else {
                    tvCost.visibility = View.GONE
                }

                root.setOnClickListener { onClick(txn) }
            }
        }

        private fun formatTime(ts: Long): String =
            SimpleDateFormat("HH:mm", Locale.getDefault()).format(Date(ts))

        private fun getCategoryColor(category: String): String = when (category.lowercase()) {
            "food & dining" -> "#E91E63"
            "groceries" -> "#4CAF50"
            "transport" -> "#2196F3"
            "utilities" -> "#FF9800"
            "airtime & data" -> "#9C27B0"
            "rent & housing" -> "#795548"
            "health" -> "#F44336"
            "education" -> "#3F51B5"
            "entertainment" -> "#00BCD4"
            "insurance" -> "#607D8B"
            "savings & investment", "savings" -> "#009688"
            "salary", "income" -> "#4CAF50"
            "cash withdrawal" -> "#FF5722"
            "transfer" -> "#607D8B"
            "chama" -> "#3F51B5"
            "pochi" -> "#795548"
            else -> "#2196F3"
        }
    }

    inner class HeaderViewHolder(val binding: ItemTransactionHeaderBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(header: TransactionListItem.Header) {
            binding.tvHeader.text = header.date
        }
    }

    override fun getItemViewType(position: Int): Int {
        return when (getItem(position)) {
            is TransactionListItem.Header -> VIEW_TYPE_HEADER
            is TransactionListItem.Transaction -> VIEW_TYPE_TRANSACTION
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        return if (viewType == VIEW_TYPE_HEADER) {
            val binding = ItemTransactionHeaderBinding.inflate(
                LayoutInflater.from(parent.context), parent, false
            )
            HeaderViewHolder(binding)
        } else {
            val binding = ItemTransactionBinding.inflate(
                LayoutInflater.from(parent.context), parent, false
            )
            TransactionViewHolder(binding)
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val item = getItem(position)
        if (holder is TransactionViewHolder && item is TransactionListItem.Transaction) {
            holder.bind(item.transaction)
        } else if (holder is HeaderViewHolder && item is TransactionListItem.Header) {
            holder.bind(item)
        }
    }

    companion object DiffCallback : DiffUtil.ItemCallback<TransactionListItem>() {
        override fun areItemsTheSame(a: TransactionListItem, b: TransactionListItem): Boolean {
            return if (a is TransactionListItem.Header && b is TransactionListItem.Header) {
                a.date == b.date
            } else if (a is TransactionListItem.Transaction && b is TransactionListItem.Transaction) {
                a.transaction.id == b.transaction.id
            } else {
                false
            }
        }

        override fun areContentsTheSame(a: TransactionListItem, b: TransactionListItem): Boolean {
            return a == b
        }
    }
}
