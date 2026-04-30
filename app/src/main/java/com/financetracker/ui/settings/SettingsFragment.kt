package com.financetracker.ui.settings

import android.content.Intent
import android.os.Bundle
import android.view.*
import android.widget.Toast
import androidx.biometric.BiometricManager
import androidx.biometric.BiometricPrompt
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.financetracker.FinanceApp
import com.financetracker.databinding.FragmentSettingsBinding
import com.financetracker.ui.auth.AuthActivity
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class SettingsFragment : Fragment() {
    private var _b: FragmentSettingsBinding? = null
    private val b get() = _b!!

    override fun onCreateView(i: LayoutInflater, c: ViewGroup?, s: Bundle?): View {
        _b = FragmentSettingsBinding.inflate(i, c, false); return b.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val app = requireContext().applicationContext as FinanceApp

        // Dark mode
        viewLifecycleOwner.lifecycleScope.launch {
            app.prefs.isDarkModeFlow().collectLatest { b.switchDarkMode.isChecked = it }
        }
        b.switchDarkMode.setOnCheckedChangeListener { _, checked ->
            viewLifecycleOwner.lifecycleScope.launch {
                app.prefs.setDarkMode(checked)
                androidx.appcompat.app.AppCompatDelegate.setDefaultNightMode(
                    if (checked) androidx.appcompat.app.AppCompatDelegate.MODE_NIGHT_YES
                    else androidx.appcompat.app.AppCompatDelegate.MODE_NIGHT_NO
                )
            }
        }

        // SMS parsing
        b.switchSmsParsing.isChecked = app.prefs.isSmsParsing()
        b.switchSmsParsing.setOnCheckedChangeListener { _, checked ->
            viewLifecycleOwner.lifecycleScope.launch { app.prefs.setSmsParsing(checked) }
        }

        // Biometric - Enforce verification when enabling
        b.switchBiometric.isChecked = app.prefs.isBiometricEnabled()
        b.switchBiometric.setOnClickListener {
            val isChecked = b.switchBiometric.isChecked
            if (isChecked) {
                verifyBiometric { success ->
                    if (success) {
                        viewLifecycleOwner.lifecycleScope.launch {
                            app.prefs.setBiometricEnabled(true)
                            Toast.makeText(requireContext(), "Biometric Lock Enforced 🔐", Toast.LENGTH_SHORT).show()
                        }
                    } else {
                        b.switchBiometric.isChecked = false
                    }
                }
            } else {
                viewLifecycleOwner.lifecycleScope.launch {
                    app.prefs.setBiometricEnabled(false)
                }
            }
        }

        // Notifications
        b.switchNotifications.isChecked = app.prefs.isNotificationsEnabled()
        b.switchNotifications.setOnCheckedChangeListener { _, checked ->
            viewLifecycleOwner.lifecycleScope.launch { app.prefs.setNotificationsEnabled(checked) }
        }

        // Logout
        b.btnLogout.setOnClickListener {
            viewLifecycleOwner.lifecycleScope.launch {
                app.prefs.logout()
                startActivity(Intent(requireContext(), AuthActivity::class.java).apply {
                    flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                })
                requireActivity().finish()
            }
        }
    }

    private fun verifyBiometric(onResult: (Boolean) -> Unit) {
        val biometricManager = BiometricManager.from(requireContext())
        if (biometricManager.canAuthenticate(BiometricManager.Authenticators.BIOMETRIC_STRONG) != BiometricManager.BIOMETRIC_SUCCESS) {
            Toast.makeText(requireContext(), "Biometric not supported or not set up on this device.", Toast.LENGTH_LONG).show()
            onResult(false)
            return
        }

        val executor = ContextCompat.getMainExecutor(requireContext())
        val biometricPrompt = BiometricPrompt(this, executor, object : BiometricPrompt.AuthenticationCallback() {
            override fun onAuthenticationSucceeded(result: BiometricPrompt.AuthenticationResult) {
                onResult(true)
            }
            override fun onAuthenticationError(errorCode: Int, errString: CharSequence) {
                Toast.makeText(requireContext(), "Verification failed: $errString", Toast.LENGTH_SHORT).show()
                onResult(false)
            }
            override fun onAuthenticationFailed() {
                onResult(false)
            }
        })

        val promptInfo = BiometricPrompt.PromptInfo.Builder()
            .setTitle("Confirm Biometric")
            .setSubtitle("Verify your identity to enable app locking")
            .setNegativeButtonText("Cancel")
            .build()

        biometricPrompt.authenticate(promptInfo)
    }

    override fun onDestroyView() { super.onDestroyView(); _b = null }
}
