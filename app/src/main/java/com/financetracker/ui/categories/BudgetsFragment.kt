package com.financetracker.ui.categories

import android.os.Bundle
import android.view.*
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.financetracker.FinanceApp
import com.financetracker.R
import com.financetracker.data.models.Budget
import com.financetracker.data.models.Category
import com.financetracker.databinding.FragmentBudgetsBinding
import com.financetracker.databinding.ItemBudgetBinding
import com.financetracker.utils.CurrencyFormatter
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import java.util.Calendar

class BudgetsFragment : Fragment() {
    private var _b: FragmentBudgetsBinding? = null
    private val b get() = _b!!

    override fun onCreateView(i: LayoutInflater, c: ViewGroup?, s: Bundle?): View {
        _b = FragmentBudgetsBinding.inflate(i, c, false); return b.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val app = requireContext().applicationContext as FinanceApp
        val userId = app.prefs.getCurrentUserId()
        val cal = Calendar.getInstance()
        val month = cal.get(Calendar.MONTH) + 1
        val year = cal.get(Calendar.YEAR)

        val adapter = BudgetAdapter()
        b.rvBudgets.adapter = adapter

        viewLifecycleOwner.lifecycleScope.launch {
            val cats = app.repository.getAllCategories().first()
            app.repository.getBudgetsByMonth(userId, month, year).collectLatest { budgets ->
                val items = budgets.map { budget ->
                    val cat = cats.find { it.id == budget.categoryId }
                    val spent = app.repository.getSpentForCategory(userId, budget.categoryId, month, year)
                    BudgetItem(budget, cat, spent)
                }
                adapter.submitList(items)
                b.emptyState.visibility = if (items.isEmpty()) View.VISIBLE else View.GONE
            }
        }

        b.fabAddBudget.setOnClickListener {
            findNavController().navigate(R.id.setBudgetFragment)
        }
    }

    override fun onDestroyView() { super.onDestroyView(); _b = null }
}

data class BudgetItem(val budget: Budget, val category: Category?, val spent: Double)

class BudgetAdapter : ListAdapter<BudgetItem, BudgetAdapter.VH>(DiffCB) {
    inner class VH(val b: ItemBudgetBinding) : RecyclerView.ViewHolder(b.root) {
        fun bind(item: BudgetItem) {
            val cat = item.category
            b.tvCategory.text = cat?.let { "${it.icon} ${it.name}" } ?: "Unknown"
            b.tvSpent.text = CurrencyFormatter.format(item.spent)
            b.tvLimit.text = "of ${CurrencyFormatter.format(item.budget.limitAmount)}"

            val pct = if (item.budget.limitAmount > 0)
                ((item.spent / item.budget.limitAmount) * 100).toInt().coerceIn(0, 100) else 0
            b.progressBudget.progress = pct
            b.tvPercentage.text = "$pct%"

            // Color the progress bar
            val color = when {
                pct >= 100 -> android.graphics.Color.parseColor("#F44336")
                pct >= 80  -> android.graphics.Color.parseColor("#FF9800")
                else       -> android.graphics.Color.parseColor("#00C853")
            }
            // b.progressBudget.setIndicatorColor(color) // setIndicatorColor is for LinearProgressIndicator
            b.progressBudget.progressTintList = android.content.res.ColorStateList.valueOf(color)

            // if (item.budget.isCrucial) b.ivCrucial.visibility = View.VISIBLE
            // else b.ivCrucial.visibility = View.GONE
        }
    }

    override fun onCreateViewHolder(p: ViewGroup, t: Int) =
        VH(ItemBudgetBinding.inflate(LayoutInflater.from(p.context), p, false))

    override fun onBindViewHolder(h: VH, pos: Int) = h.bind(getItem(pos))

    companion object DiffCB : DiffUtil.ItemCallback<BudgetItem>() {
        override fun areItemsTheSame(a: BudgetItem, b: BudgetItem) = a.budget.id == b.budget.id
        override fun areContentsTheSame(a: BudgetItem, b: BudgetItem) = a == b
    }
}
