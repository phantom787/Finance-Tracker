package com.financetracker.ui.budgets

import android.os.Bundle
import android.view.*
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.financetracker.FinanceApp
import com.financetracker.R
import com.financetracker.databinding.FragmentBudgetsBinding
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import java.util.Calendar

class BudgetsFragment : Fragment() {
    private var _b: FragmentBudgetsBinding? = null
    private val b get() = _b!!

    override fun onCreateView(i: LayoutInflater, c: ViewGroup?, s: Bundle?): View {
        _b = FragmentBudgetsBinding.inflate(i, c, false)
        return b.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val app = (requireContext().applicationContext as FinanceApp)
        val repo = app.repository
        val userId = app.prefs.getCurrentUserId()
        val cal = Calendar.getInstance()

        b.rvBudgets.layoutManager = LinearLayoutManager(requireContext())

        viewLifecycleOwner.lifecycleScope.launch {
            val month = cal.get(Calendar.MONTH) + 1
            val year = cal.get(Calendar.YEAR)
            
            repo.getBudgetsByMonth(userId, month, year).collectLatest { budgets ->
                val spendingMap = mutableMapOf<Long, Double>()
                budgets.forEach { budget ->
                    spendingMap[budget.categoryId] = repo.getSpentForCategory(userId, budget.categoryId, month, year)
                }
                
                b.rvBudgets.adapter = BudgetAdapter(budgets, spendingMap) { budget ->
                    viewLifecycleOwner.lifecycleScope.launch { repo.deleteBudget(budget) }
                }
                b.emptyState.visibility = if (budgets.isEmpty()) View.VISIBLE else View.GONE
            }
        }

        b.fabAddBudget.setOnClickListener {
            findNavController().navigate(R.id.setBudgetFragment)
        }
    }

    override fun onDestroyView() { super.onDestroyView(); _b = null }
}
