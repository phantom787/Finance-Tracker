package com.financetracker.ui.budgets

import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.financetracker.data.models.Budget
import com.financetracker.databinding.ItemBudgetBinding
import com.financetracker.utils.CurrencyFormatter

class BudgetAdapter(
    private val budgets: List<Budget>,
    private val spending: Map<Long, Double>,
    private val onDelete: (Budget) -> Unit
) : RecyclerView.Adapter<BudgetAdapter.VH>() {

    inner class VH(val b: ItemBudgetBinding) : RecyclerView.ViewHolder(b.root)

    override fun onCreateViewHolder(p: ViewGroup, t: Int) =
        VH(ItemBudgetBinding.inflate(LayoutInflater.from(p.context), p, false))

    override fun getItemCount() = budgets.size

    override fun onBindViewHolder(h: VH, i: Int) {
        val budget = budgets[i]
        val spent = spending[budget.categoryId] ?: 0.0
        val pct = if (budget.limitAmount > 0) (spent / budget.limitAmount * 100).toInt().coerceAtMost(100) else 0

        h.b.apply {
            // Since we don't have category name in Budget model, we'd ideally need a joined model
            // For now, using ID or a placeholder. In a real app, we'd pass a Map<Long, Category>
            tvCategory.text = "Category ${budget.categoryId}" 
            tvLimit.text = CurrencyFormatter.format(budget.limitAmount)
            tvSpent.text = "Spent: ${CurrencyFormatter.format(spent)}"
            tvPercentage.text = "$pct%"
            progressBudget.progress = pct
            progressBudget.progressDrawable.setColorFilter(
                when {
                    pct >= 100 -> Color.parseColor("#F44336")
                    pct >= 80 -> Color.parseColor("#FF9800")
                    else -> Color.parseColor("#4CAF50")
                },
                android.graphics.PorterDuff.Mode.SRC_IN
            )
            btnDelete.setOnClickListener { onDelete(budget) }
        }
    }
}
