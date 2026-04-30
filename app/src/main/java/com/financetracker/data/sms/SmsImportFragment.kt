package com.financetracker.data.sms

import android.Manifest
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Bundle
import android.view.*
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.financetracker.FinanceApp
import com.financetracker.databinding.FragmentSmsImportBinding
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class SmsImportFragment : Fragment() {

    private var _b: FragmentSmsImportBinding? = null
    private val b get() = _b!!

    private val requestPermission = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            startImport()
        } else {
            Toast.makeText(
                requireContext(),
                "SMS permission is required to import transactions",
                Toast.LENGTH_LONG
            ).show()
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _b = FragmentSmsImportBinding.inflate(inflater, container, false)
        return b.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        b.btnImport.setOnClickListener {
            when {
                ContextCompat.checkSelfPermission(
                    requireContext(), Manifest.permission.READ_SMS
                ) == PackageManager.PERMISSION_GRANTED -> startImport()

                shouldShowRequestPermissionRationale(Manifest.permission.READ_SMS) -> {
                    // Explain why we need the permission before asking
                    Toast.makeText(
                        requireContext(),
                        "We read your M-Pesa and bank SMS messages to track your spending automatically.",
                        Toast.LENGTH_LONG
                    ).show()
                    requestPermission.launch(Manifest.permission.READ_SMS)
                }

                else -> requestPermission.launch(Manifest.permission.READ_SMS)
            }
        }
    }

    private fun startImport() {
        b.progressBar.isVisible = true
        b.btnImport.isEnabled = false
        b.tvStatus.text = "Reading M-Pesa & bank messages…"

        viewLifecycleOwner.lifecycleScope.launch {
            val result = withContext(Dispatchers.IO) { runImport() }

            b.progressBar.isVisible = false
            b.btnImport.isEnabled = true
            b.tvStatus.text = result

            // Note: Dashboard and other fragments will automatically refresh 
            // because they observe Room's reactive Flows.
        }
    }

    /**
     * Runs on a background thread (Dispatchers.IO).
     * Uses SmsDirectImporter which correctly deduplicates by UC reference code
     * and only imports messages not already in the database.
     */
    private suspend fun runImport(): String {
        return try {
            val app = requireContext().applicationContext as FinanceApp
            val userId = app.prefs.getCurrentUserId()
            val importer = SmsDirectImporter(requireContext())

            // importLastMessages on manual trigger → always re-scans the last 30 days.
            // Deduplication in the importer ensures no double entries.
            val count = importer.importLastMessages(userId, days = 30)

            if (count == 0) {
                "✅ Already up to date — no new transactions found."
            } else {
                "✅ Imported $count new transaction${if (count == 1) "" else "s"}."
            }
        } catch (e: SecurityException) {
            "❌ SMS permission was revoked. Please grant it in Settings."
        } catch (e: Exception) {
            "❌ Import failed: ${e.localizedMessage}"
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _b = null
    }
}
