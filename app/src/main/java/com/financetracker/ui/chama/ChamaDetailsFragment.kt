package com.financetracker.ui.chama

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import androidx.recyclerview.widget.LinearLayoutManager
import com.financetracker.databinding.FragmentChamaDetailsBinding
import com.financetracker.utils.CurrencyFormatter
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.financetracker.databinding.DialogCreateChamaBinding
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class ChamaDetailsFragment : Fragment() {

    private var _binding: FragmentChamaDetailsBinding? = null
    private val binding get() = _binding!!
    private val viewModel: ChamaViewModel by viewModels()
    private val args: ChamaDetailsFragmentArgs by navArgs()
    
    private val contributionAdapter = ChamaContributionAdapter()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentChamaDetailsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        binding.toolbar.setNavigationOnClickListener {
            findNavController().navigateUp()
        }

        setupRecyclerView()
        observeData()

        binding.btnContribute.setOnClickListener {
            showContributionDialog()
        }
    }

    private fun setupRecyclerView() {
        binding.rvContributionHistory.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = contributionAdapter
        }
    }

    private fun observeData() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.userChamas.collectLatest { chamas ->
                val chama = chamas.find { it.id == args.chamaId }
                chama?.let {
                    binding.tvChamaName.text = it.name
                    binding.tvChamaDescription.text = it.description
                    binding.toolbar.title = it.name
                }
            }
        }

        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.recentContributions.collectLatest { contributions ->
                val filtered = contributions.filter { it.chamaId == args.chamaId }
                contributionAdapter.submitList(filtered)
                
                val total = filtered.sumOf { it.amount }
                binding.tvUserTotalContribution.text = CurrencyFormatter.format(total)
            }
        }
    }

    private fun showContributionDialog() {
        val dialogBinding = DialogCreateChamaBinding.inflate(layoutInflater)
        dialogBinding.etChamaName.hint = "Amount (KES)"
        dialogBinding.etChamaName.inputType = android.text.InputType.TYPE_CLASS_NUMBER or android.text.InputType.TYPE_NUMBER_FLAG_DECIMAL
        dialogBinding.etChamaDesc.visibility = View.GONE
        
        MaterialAlertDialogBuilder(requireContext())
            .setTitle("Make Contribution")
            .setView(dialogBinding.root)
            .setPositiveButton("Contribute") { _, _ ->
                val amountStr = dialogBinding.etChamaName.text.toString()
                val amount = amountStr.toDoubleOrNull() ?: 0.0
                if (amount > 0) {
                    viewModel.makeContribution(args.chamaId, amount)
                    Toast.makeText(requireContext(), "Contributed ${CurrencyFormatter.format(amount)} successfully!", Toast.LENGTH_SHORT).show()
                } else {
                    Toast.makeText(requireContext(), "Please enter a valid amount", Toast.LENGTH_SHORT).show()
                }
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
