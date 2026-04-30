package com.financetracker.ui.transactions

import android.os.Bundle
import android.text.Editable
import android.text.InputType
import android.text.TextWatcher
import android.view.*
import android.widget.*
import androidx.core.content.ContextCompat
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.financetracker.FinanceApp
import com.financetracker.R
import com.financetracker.data.models.AppTransaction
import com.financetracker.data.models.Category
import com.financetracker.data.models.Chama
import com.financetracker.data.models.TransactionType
import com.financetracker.databinding.DialogCreateChamaBinding
import com.financetracker.databinding.FragmentTransactionsBinding
import com.financetracker.ui.dashboard.TransactionAdapter
import com.financetracker.ui.dashboard.TransactionListItem
import com.google.android.material.chip.Chip
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.google.android.material.switchmaterial.SwitchMaterial
import com.google.android.material.textfield.TextInputLayout
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import java.util.*

class TransactionsFragment : Fragment() {

    private var _b: FragmentTransactionsBinding? = null
    private val b get() = _b!!
    private val vm: TransactionsViewModel by viewModels()
    private lateinit var adapter: TransactionAdapter
    private var searchJob: Job? = null

    private var allCategories: List<Category> = emptyList()

    override fun onCreateView(i: LayoutInflater, c: ViewGroup?, s: Bundle?): View {
        _b = FragmentTransactionsBinding.inflate(i, c, false)
        return b.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        adapter = TransactionAdapter { txn -> 
            showRecategorizeDialog(txn)
        }
        b.rvTransactions.layoutManager = LinearLayoutManager(requireContext())
        b.rvTransactions.adapter = adapter

        val initialCategory = arguments?.getString("category")
        setupTypeChips()
        setupSearch()

        if (initialCategory != null) {
            vm.setCategoryFilter(initialCategory)
        }

        viewLifecycleOwner.lifecycleScope.launch {
            vm.categories.collectLatest { cats ->
                allCategories = cats
                buildCategoryChips(initialCategory)
            }
        }

        viewLifecycleOwner.lifecycleScope.launch {
            vm.filteredTransactions.collectLatest { txns ->
                adapter.submitList(txns)
                val transactionCount = txns.count { it is TransactionListItem.Transaction }
                b.tvCount.text = "$transactionCount transactions"
                b.layoutEmpty.isVisible = txns.isEmpty()
            }
        }
    }

    private fun showRecategorizeDialog(transaction: AppTransaction) {
        val context = requireContext()
        val layout = LinearLayout(context).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(60, 40, 60, 0)
        }

        // 1. Display the raw message / description
        val tvMessageLabel = TextView(context).apply {
            text = "Original Message"
            textSize = 12f
            setTextColor(ContextCompat.getColor(context, R.color.text_secondary))
        }
        layout.addView(tvMessageLabel)

        val tvMessageContent = TextView(context).apply {
            text = transaction.rawSms.ifBlank { transaction.description }
            textSize = 14f
            setPadding(0, 8, 0, 24)
            setTextColor(ContextCompat.getColor(context, R.color.text_primary))
            setTypeface(null, android.graphics.Typeface.ITALIC)
        }
        layout.addView(tvMessageContent)

        val divider = View(context).apply {
            layoutParams = LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, 2).apply {
                bottomMargin = 40
            }
            setBackgroundColor(ContextCompat.getColor(context, R.color.divider))
        }
        layout.addView(divider)

        // 2. Categorize Transaction label and Create Category button
        val headerLayout = RelativeLayout(context).apply {
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )
        }

        val tvCategorizeLabel = TextView(context).apply {
            text = "Categorize Transaction"
            textSize = 14f
            setTypeface(null, android.graphics.Typeface.BOLD)
            val params = RelativeLayout.LayoutParams(
                RelativeLayout.LayoutParams.WRAP_CONTENT,
                RelativeLayout.LayoutParams.WRAP_CONTENT
            )
            params.addRule(RelativeLayout.ALIGN_PARENT_START)
            layoutParams = params
        }
        headerLayout.addView(tvCategorizeLabel)

        val tvCreateCategory = TextView(context).apply {
            text = "+ Create Category"
            setTextColor(ContextCompat.getColor(context, R.color.primary))
            textSize = 14f
            setPadding(0, 0, 0, 10)
            setOnClickListener { showCreateCategoryDialog() }
            val params = RelativeLayout.LayoutParams(
                RelativeLayout.LayoutParams.WRAP_CONTENT,
                RelativeLayout.LayoutParams.WRAP_CONTENT
            )
            params.addRule(RelativeLayout.ALIGN_PARENT_END)
            layoutParams = params
        }
        headerLayout.addView(tvCreateCategory)
        layout.addView(headerLayout)

        // 3. Drop down to choose category
        val textInputLayout = TextInputLayout(context, null, com.google.android.material.R.style.Widget_MaterialComponents_TextInputLayout_OutlinedBox_ExposedDropdownMenu).apply {
            hint = "Choose Category"
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply { topMargin = 10 }
        }

        val autoCompleteTextView = AutoCompleteTextView(context).apply {
            val names = mutableListOf<String>()
            names.addAll(allCategories.map { it.name })
            if (!names.contains("Chama")) names.add("Chama")

            val adapter = object : ArrayAdapter<String>(context, android.R.layout.simple_dropdown_item_1line, names) {
                override fun getFilter(): Filter = object : Filter() {
                    override fun performFiltering(constraint: CharSequence?) = FilterResults().apply {
                        values = names; count = names.size
                    }
                    override fun publishResults(constraint: CharSequence?, results: FilterResults?) {
                        notifyDataSetChanged()
                    }
                }
            }
            setAdapter(adapter)
            setText(transaction.category, false)
            inputType = InputType.TYPE_NULL
            setOnClickListener { showDropDown() }
        }
        textInputLayout.addView(autoCompleteTextView)
        layout.addView(textInputLayout)

        val merchantName = transaction.merchant.ifBlank { "this merchant" }
        val toggle = SwitchMaterial(context).apply {
            text = "Apply to all past & future $merchantName transactions"
            isChecked = true
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply { topMargin = 40 }
        }
        layout.addView(toggle)

        MaterialAlertDialogBuilder(context)
            .setTitle("Transaction Details")
            .setView(layout)
            .setPositiveButton("Update") { _, _ ->
                val selectedName = autoCompleteTextView.text.toString()
                if (selectedName == "Chama") {
                    handleChamaCategorization(transaction)
                } else {
                    val selectedCategory = allCategories.find { it.name == selectedName }
                    if (selectedCategory != null) {
                        if (toggle.isChecked && transaction.merchant.isNotBlank()) {
                            vm.recategorize(transaction, selectedCategory)
                        } else {
                            vm.recategorize(transaction.copy(merchant = ""), selectedCategory)
                        }
                    }
                }
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun handleChamaCategorization(transaction: AppTransaction) {
        viewLifecycleOwner.lifecycleScope.launch {
            val app = (requireContext().applicationContext as FinanceApp)
            val userId = app.prefs.getCurrentUserId()
            val chamas = vm.getUserChamas(userId).first()

            if (chamas.isEmpty()) {
                showNoChamaDialog(transaction)
            } else {
                showSelectChamaDialog(transaction, chamas)
            }
        }
    }

    private fun showSelectChamaDialog(transaction: AppTransaction, chamas: List<Chama>) {
        val names = chamas.map { it.name }.toTypedArray()
        MaterialAlertDialogBuilder(requireContext())
            .setTitle("Select Investment Group")
            .setItems(names) { _, which ->
                val selectedChama = chamas[which]
                vm.recategorizeToChama(transaction, selectedChama)
                Toast.makeText(requireContext(), "Linked to ${selectedChama.name}", Toast.LENGTH_SHORT).show()
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun showNoChamaDialog(transaction: AppTransaction) {
        MaterialAlertDialogBuilder(requireContext())
            .setTitle("No Investment Groups")
            .setMessage("You don't have any Chama groups yet. Would you like to create one to link this transaction?")
            .setPositiveButton("Create Group") { _, _ ->
                showCreateChamaAndLinkDialog(transaction)
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun showCreateChamaAndLinkDialog(transaction: AppTransaction) {
        val dialogBinding = DialogCreateChamaBinding.inflate(layoutInflater)
        MaterialAlertDialogBuilder(requireContext())
            .setTitle("New Investment Group")
            .setView(dialogBinding.root)
            .setPositiveButton("Create & Link") { _, _ ->
                val name = dialogBinding.etChamaName.text.toString().trim()
                val desc = dialogBinding.etChamaDesc.text.toString().trim()
                if (name.isNotEmpty()) {
                    viewLifecycleOwner.lifecycleScope.launch {
                        vm.createChama(name, desc)
                        // Wait a moment for creation and then link
                        delay(500)
                        val app = (requireContext().applicationContext as FinanceApp)
                        val userId = app.prefs.getCurrentUserId()
                        val newChamas = vm.getUserChamas(userId).first()
                        val created = newChamas.find { it.name == name }
                        if (created != null) {
                            vm.recategorizeToChama(transaction, created)
                            Toast.makeText(requireContext(), "Group created and transaction linked!", Toast.LENGTH_SHORT).show()
                        }
                    }
                }
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun showCreateCategoryDialog() {
        val context = requireContext()
        val input = EditText(context).apply {
            hint = "Category Name (e.g. Subscriptions)"
            setSingleLine()
        }
        val container = FrameLayout(context).apply {
            setPadding(60, 20, 60, 0)
            addView(input)
        }

        MaterialAlertDialogBuilder(context)
            .setTitle("New Category")
            .setView(container)
            .setPositiveButton("Create") { _, _ ->
                val name = input.text.toString().trim()
                if (name.isNotEmpty()) {
                    vm.createNewCategory(name)
                    Toast.makeText(context, "Category created", Toast.LENGTH_SHORT).show()
                }
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun buildCategoryChips(selectedCategory: String?) {
        b.chipGroupCategories.removeAllViews()
        val allChip = Chip(requireContext()).apply {
            text = "All Categories"; isCheckable = true; isChecked = selectedCategory == null; chipCornerRadius = 20f
            setOnCheckedChangeListener { _, checked -> if (checked) vm.setCategoryFilter(null) }
        }
        b.chipGroupCategories.addView(allChip)

        allCategories.forEach { cat ->
            val chip = Chip(requireContext()).apply {
                text = cat.name; isCheckable = true; isChecked = cat.name.equals(selectedCategory, true); chipCornerRadius = 20f
                setOnCheckedChangeListener { _, checked -> if (checked) vm.setCategoryFilter(cat.name) }
            }
            b.chipGroupCategories.addView(chip)
        }
    }

    private fun setupTypeChips() {
        b.chipAll.setOnCheckedChangeListener { _, c -> if (c) { 
            vm.setTypeFilter(null)
            vm.setCategoryFilter(null)
        } }
        b.chipIncome.setOnCheckedChangeListener { _, c -> if (c) {
            vm.setTypeFilter(TransactionType.INCOME)
            vm.setCategoryFilter(null)
        } }
        b.chipExpense.setOnCheckedChangeListener { _, c -> if (c) {
            vm.setTypeFilter(TransactionType.EXPENSE)
            vm.setCategoryFilter(null)
        } }
        b.chipChama.setOnCheckedChangeListener { _, c -> if (c) {
            vm.setTypeFilter(null)
            vm.setCategoryFilter("Chama")
        } }
    }

    private fun setupSearch() {
        b.etSearch.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                searchJob?.cancel()
                searchJob = viewLifecycleOwner.lifecycleScope.launch {
                    delay(300)
                    vm.setSearch(s?.toString() ?: "")
                }
            }
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        })
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _b = null
    }
}
