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
import androidx.recyclerview.widget.LinearLayoutManager
import com.financetracker.databinding.DialogCreateChamaBinding
import com.financetracker.databinding.FragmentChamaBinding
import com.financetracker.utils.BiometricHelper
import com.financetracker.utils.CurrencyFormatter
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class ChamaFragment : Fragment() {

    private var _binding: FragmentChamaBinding? = null
    private val binding get() = _binding!!
    private val viewModel: ChamaViewModel by viewModels()
    
    private val chamaAdapter = ChamaAdapter { chama ->
        val action = ChamaFragmentDirections.actionChamaFragmentToChamaDetailsFragment(chama.id)
        findNavController().navigate(action)
    }
    
    private val contributionAdapter = ChamaContributionAdapter()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentChamaBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupRecyclerViews()
        observeViewModel()
        
        binding.fabCreateChama.setOnClickListener {
            if (BiometricHelper.isBiometricAvailable(requireContext())) {
                BiometricHelper.showBiometricPrompt(
                    this,
                    "Create Investment Group",
                    "Authenticate to create a new group",
                    onSuccess = { showCreateChamaDialog() },
                    onFailure = { Toast.makeText(requireContext(), it, Toast.LENGTH_SHORT).show() }
                )
            } else {
                showCreateChamaDialog()
            }
        }
    }

    private fun showCreateChamaDialog() {
        val dialogBinding = DialogCreateChamaBinding.inflate(layoutInflater)
        
        MaterialAlertDialogBuilder(requireContext())
            .setTitle("New Investment Group")
            .setView(dialogBinding.root)
            .setPositiveButton("Create") { _, _ ->
                val name = dialogBinding.etChamaName.text.toString().trim()
                val desc = dialogBinding.etChamaDesc.text.toString().trim()
                val goalStr = dialogBinding.etChamaGoal.text.toString().trim()
                val goal = goalStr.toDoubleOrNull() ?: 0.0
                
                if (name.isNotEmpty()) {
                    viewModel.createChama(name, desc, goal)
                    Toast.makeText(requireContext(), "Group '$name' created!", Toast.LENGTH_SHORT).show()
                } else {
                    Toast.makeText(requireContext(), "Group name is required", Toast.LENGTH_SHORT).show()
                }
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun setupRecyclerViews() {
        binding.rvChamas.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = chamaAdapter
        }
        binding.rvContributions.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = contributionAdapter
        }
    }

    private fun observeViewModel() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.userChamas.collectLatest { chamas ->
                chamaAdapter.submitList(chamas)
            }
        }

        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.recentContributions.collectLatest { contributions ->
                contributionAdapter.submitList(contributions)
            }
        }

        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.totalContributionAmount.collectLatest { total ->
                binding.tvTotalContributions.text = CurrencyFormatter.format(total)
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
