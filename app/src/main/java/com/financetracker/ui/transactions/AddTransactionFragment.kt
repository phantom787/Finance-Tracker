package com.financetracker.ui.transactions

import android.os.Bundle
import android.view.*
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.financetracker.FinanceApp
import com.financetracker.data.models.*
import com.financetracker.databinding.FragmentAddTransactionBinding
import com.financetracker.utils.AiEngine
import com.google.android.material.snackbar.Snackbar
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class AddTransactionFragment : Fragment() {
    private var _b: FragmentAddTransactionBinding? = null
    private val b get() = _b!!

    override fun onCreateView(i: LayoutInflater, c: ViewGroup?, s: Bundle?): View {
        _b = FragmentAddTransactionBinding.inflate(i, c, false)
        return b.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val app = (requireContext().applicationContext as FinanceApp)
        val repo = app.repository

        // Load categories into AutoCompleteTextView (Category Dropdown)
        viewLifecycleOwner.lifecycleScope.launch {
            val cats = repo.getAllCategories().first()
            val names = cats.map { it.name }
            val adapter = ArrayAdapter(requireContext(), android.R.layout.simple_dropdown_item_1line, names)
            b.actvCategory.setAdapter(adapter)
            if (names.isNotEmpty()) {
                b.actvCategory.setText(names[0], false)
            }
        }

        b.btnSave.setOnClickListener { save() }
        b.toolbar.setNavigationOnClickListener { findNavController().popBackStack() }
    }

    private fun save() {
        val amountStr = b.etAmount.text.toString().trim()
        val description = b.etDescription.text.toString().trim()
        val merchant = b.etMerchant.text.toString().trim()
        val category = b.actvCategory.text.toString().ifBlank { "Uncategorized" }
        val isIncome = b.rbIncome.isChecked

        if (amountStr.isBlank()) {
            b.etAmount.error = "Enter amount"
            return
        }

        val amount = amountStr.toDoubleOrNull()
        if (amount == null || amount <= 0) {
            b.etAmount.error = "Enter a valid amount"
            return
        }

        val app = (requireContext().applicationContext as FinanceApp)
        val repo = app.repository
        val aiEngine = AiEngine(requireContext())

        viewLifecycleOwner.lifecycleScope.launch {
            val userId = app.prefs.getCurrentUserId()
            val txn = AppTransaction(
                userId = userId,
                categoryId = null,
                amount = amount,
                description = description,
                merchant = merchant,
                category = category,
                type = if (isIncome) TransactionType.INCOME else TransactionType.EXPENSE,
                source = TransactionSource.MANUAL,
                date = System.currentTimeMillis()
            )

            repo.insertTransaction(txn)
            
            // Run AI Analysis for anomalies and predictive alerts
            aiEngine.analyzeSpending(userId, txn)

            Toast.makeText(requireContext(), "Transaction saved!", Toast.LENGTH_SHORT).show()
            findNavController().popBackStack()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _b = null
    }
}
