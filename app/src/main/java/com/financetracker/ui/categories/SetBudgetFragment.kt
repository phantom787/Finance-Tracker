package com.financetracker.ui.categories

import android.os.Bundle
import android.view.*
import android.widget.*
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.financetracker.FinanceApp
import com.financetracker.data.models.Budget
import com.financetracker.databinding.FragmentSetBudgetBinding
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import java.util.Calendar

class SetBudgetFragment : Fragment() {
    private var _b: FragmentSetBudgetBinding? = null
    private val b get() = _b!!
    private var selectedCategoryId: Long? = null

    override fun onCreateView(i: LayoutInflater, c: ViewGroup?, s: Bundle?): View {
        _b = FragmentSetBudgetBinding.inflate(i, c, false); return b.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val app = requireContext().applicationContext as FinanceApp
        val userId = app.prefs.getCurrentUserId()
        val cal = Calendar.getInstance()

        viewLifecycleOwner.lifecycleScope.launch {
            val cats = app.repository.getAllCategories().first()
                .filter { it.type == "EXPENSE" || it.type == "BOTH" }
            val names = cats.map { "${it.icon} ${it.name}" }
            val adapter = ArrayAdapter(requireContext(),
                android.R.layout.simple_dropdown_item_1line, names)
            b.spinnerCategory.adapter = adapter
            b.spinnerCategory.onItemSelectedListener = object :
                AdapterView.OnItemSelectedListener {
                override fun onItemSelected(p: AdapterView<*>?, v: View?, pos: Int, id: Long) {
                    selectedCategoryId = cats[pos].id
                }
                override fun onNothingSelected(p: AdapterView<*>?) {}
            }
        }

        b.btnSaveBudget.setOnClickListener {
            val limit = b.etLimit.text.toString().toDoubleOrNull()
            val minSpend = b.etMinSpend.text.toString().toDoubleOrNull() ?: 0.0
            val isCrucial = b.switchCrucial.isChecked

            if (limit == null || limit <= 0) {
                b.etLimit.error = "Enter a valid limit"; return@setOnClickListener
            }
            if (selectedCategoryId == null) {
                Toast.makeText(requireContext(), "Select a category", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            viewLifecycleOwner.lifecycleScope.launch {
                app.repository.setBudget(Budget(
                    userId = userId,
                    categoryId = selectedCategoryId!!,
                    limitAmount = limit,
                    month = cal.get(Calendar.MONTH) + 1,
                    year = cal.get(Calendar.YEAR),
                    isCrucial = isCrucial,
                    minSpendAmount = minSpend
                ))
                Toast.makeText(requireContext(), "✅ Budget set!", Toast.LENGTH_SHORT).show()
                findNavController().popBackStack()
            }
        }
        b.btnCancelBudget.setOnClickListener { findNavController().popBackStack() }
    }

    override fun onDestroyView() { super.onDestroyView(); _b = null }
}
