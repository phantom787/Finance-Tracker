package com.financetracker.ui.addtransaction

import android.os.Bundle
import android.view.*
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.financetracker.FinanceApp
import com.financetracker.data.models.AppTransaction
import com.financetracker.data.models.Chama
import com.financetracker.data.models.ChamaContribution
import com.financetracker.data.models.TransactionSource
import com.financetracker.data.models.TransactionType
import com.financetracker.databinding.DialogCreateChamaBinding
import com.financetracker.databinding.FragmentAddTransactionBinding
import com.financetracker.utils.AiEngine
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class AddTransactionFragment : Fragment() {
    private var _b: FragmentAddTransactionBinding? = null
    private val b get() = _b!!

    private val categories = listOf(
        "Food & Dining", "Groceries", "Transport", "Utilities", "Airtime & Data",
        "Rent & Housing", "Health", "Education", "Entertainment", "Insurance",
        "Savings", "Chama", "Cash Withdrawal", "Salary", "Transfer", "Shopping", "Uncategorized"
    )

    private var userChamas: List<Chama> = emptyList()
    private var selectedChamaId: Long? = null

    override fun onCreateView(i: LayoutInflater, c: ViewGroup?, s: Bundle?): View {
        _b = FragmentAddTransactionBinding.inflate(i, c, false)
        return b.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val catAdapter = ArrayAdapter(requireContext(), android.R.layout.simple_dropdown_item_1line, categories)
        b.actvCategory.setAdapter(catAdapter)
        b.actvCategory.setText(categories[0], false)

        b.actvCategory.onItemClickListener = AdapterView.OnItemClickListener { _, _, position, _ ->
            val selectedCat = categories[position]
            updateChamaVisibility(selectedCat)
        }

        loadChamas()

        b.btnSave.setOnClickListener { save() }
        b.toolbar.setNavigationOnClickListener { findNavController().navigateUp() }
    }

    private fun updateChamaVisibility(category: String) {
        if (category == "Savings" || category == "Chama") {
            if (userChamas.isEmpty()) {
                showNoChamaDialog()
            } else {
                b.tilChama.visibility = View.VISIBLE
            }
        } else {
            b.tilChama.visibility = View.GONE
            selectedChamaId = null
        }
    }

    private fun showNoChamaDialog() {
        MaterialAlertDialogBuilder(requireContext())
            .setTitle("No Investment Groups")
            .setMessage("You don't have any Chama groups yet. To link this transaction, you need to create one first.")
            .setPositiveButton("Create Group") { _, _ ->
                showCreateChamaDialog()
            }
            .setNegativeButton("Not Now") { _, _ ->
                b.actvCategory.setText(categories.last(), false) // Reset to Uncategorized
                b.tilChama.visibility = View.GONE
            }
            .show()
    }

    private fun showCreateChamaDialog() {
        val dialogBinding = DialogCreateChamaBinding.inflate(layoutInflater)
        MaterialAlertDialogBuilder(requireContext())
            .setTitle("New Investment Group")
            .setView(dialogBinding.root)
            .setPositiveButton("Create") { _, _ ->
                val name = dialogBinding.etChamaName.text.toString().trim()
                val desc = dialogBinding.etChamaDesc.text.toString().trim()
                if (name.isNotEmpty()) {
                    createChamaAndSelect(name, desc)
                }
            }
            .setNegativeButton("Cancel") { _, _ ->
                b.actvCategory.setText(categories.last(), false)
                b.tilChama.visibility = View.GONE
            }
            .show()
    }

    private fun createChamaAndSelect(name: String, desc: String) {
        val app = (requireContext().applicationContext as FinanceApp)
        viewLifecycleOwner.lifecycleScope.launch {
            val id = app.prefs.getCurrentUserId()
            if (id != -1L) {
                val newChamaId = app.repository.createChama(com.financetracker.data.models.Chama(name = name, description = desc, adminId = id))
                app.repository.joinChama(com.financetracker.data.models.ChamaMember(chamaId = newChamaId, userId = id, role = "ADMIN"))
                
                // Refresh list and select new group
                delay(300)
                loadChamas()
                b.tilChama.visibility = View.VISIBLE
                b.actvChama.setText(name, false)
                selectedChamaId = newChamaId
                Toast.makeText(requireContext(), "Group created and selected!", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun loadChamas() {
        val app = (requireContext().applicationContext as FinanceApp)
        viewLifecycleOwner.lifecycleScope.launch {
            val userId = app.prefs.getCurrentUserId()
            if (userId != -1L) {
                app.repository.getUserChamas(userId).collect { chamas ->
                    userChamas = chamas
                    val chamaNames = chamas.map { it.name }
                    val chamaAdapter = ArrayAdapter(requireContext(), android.R.layout.simple_dropdown_item_1line, chamaNames)
                    b.actvChama.setAdapter(chamaAdapter)
                }
            }
        }

        b.actvChama.onItemClickListener = AdapterView.OnItemClickListener { _, _, position, _ ->
            selectedChamaId = userChamas[position].id
        }
    }

    private fun save() {
        val amountStr = b.etAmount.text.toString().trim()
        if (amountStr.isBlank()) { b.tilAmount.error = "Required"; return }
        val amount = amountStr.toDoubleOrNull() ?: run { b.tilAmount.error = "Invalid amount"; return }
        val isIncome = b.rgType.checkedRadioButtonId == b.rbIncome.id
        val app = (requireContext().applicationContext as FinanceApp)
        val repo = app.repository
        val aiEngine = AiEngine(requireContext())

        viewLifecycleOwner.lifecycleScope.launch {
            val userId = app.prefs.getCurrentUserId()
            val categoryName = b.actvCategory.text.toString().ifBlank { "Uncategorized" }
            
            val transaction = AppTransaction(
                userId = userId,
                categoryId = null,
                amount = amount,
                description = b.etDescription.text.toString().trim(),
                merchant = b.etMerchant.text.toString().trim(),
                category = categoryName,
                type = if (isIncome) TransactionType.INCOME else TransactionType.EXPENSE,
                source = TransactionSource.MANUAL
            )
            
            repo.insertTransaction(transaction)

            if ((categoryName == "Chama" || categoryName == "Savings") && selectedChamaId != null) {
                val contribution = ChamaContribution(
                    chamaId = selectedChamaId!!,
                    userId = userId,
                    amount = amount,
                    date = System.currentTimeMillis(),
                    reference = "Manual Entry"
                )
                repo.addContribution(contribution)
            }
            
            aiEngine.analyzeSpending(userId, transaction)

            Toast.makeText(requireContext(), "Transaction saved!", Toast.LENGTH_SHORT).show()
            findNavController().navigateUp()
        }
    }

    override fun onDestroyView() { super.onDestroyView(); _b = null }
}
