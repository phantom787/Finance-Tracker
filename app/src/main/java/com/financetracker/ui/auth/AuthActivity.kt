package com.financetracker.ui.auth

import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.biometric.BiometricManager
import androidx.biometric.BiometricPrompt
import androidx.core.content.ContextCompat
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.lifecycle.lifecycleScope
import com.bumptech.glide.Glide
import com.financetracker.FinanceApp
import com.financetracker.R
import com.financetracker.data.models.User
import com.financetracker.databinding.ActivityAuthBinding
import com.financetracker.ui.MainActivity
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import java.security.MessageDigest

class SplashActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen()
        super.onCreate(savedInstanceState)

        lifecycleScope.launch {
            val app = (applicationContext as FinanceApp)
            val prefs = app.prefs
            delay(800)
            
            val isLoggedIn = prefs.isLoggedInFlow().first()
            val isBiometricEnabled = prefs.isBiometricEnabled()

            if (isLoggedIn) {
                if (isBiometricEnabled) {
                    startActivity(Intent(this@SplashActivity, AuthActivity::class.java).apply {
                        putExtra("FORCE_BIOMETRIC", true)
                    })
                } else {
                    startActivity(Intent(this@SplashActivity, MainActivity::class.java))
                }
            } else {
                startActivity(Intent(this@SplashActivity, AuthActivity::class.java))
            }
            finish()
        }
    }
}

class AuthActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAuthBinding
    private var isLoginMode = true
    private var isReAuth = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAuthBinding.inflate(layoutInflater)
        setContentView(binding.root)

        isReAuth = intent.getBooleanExtra("IS_RE_AUTH", false)

        // Load Budget Image
        Glide.with(this)
            .load("https://i.pinimg.com/originals/90/03/49/90034966601f09c735d5a71120040714.jpg")
            .centerCrop()
            .into(binding.ivAuthHeader)

        val forceBiometric = intent.getBooleanExtra("FORCE_BIOMETRIC", false)
        if (forceBiometric) {
            binding.authContainer.visibility = View.INVISIBLE
            showBiometricPrompt(isAutoStart = true)
        }

        updateUiMode()
        setupListeners()
    }

    private fun setupListeners() {
        binding.tvToggleMode.setOnClickListener {
            isLoginMode = !isLoginMode
            updateUiMode()
        }

        binding.btnSubmit.setOnClickListener {
            if (isLoginMode) performLogin()
            else performRegister()
        }

        binding.btnBiometric.setOnClickListener { showBiometricPrompt() }
    }

    private fun updateUiMode() {
        if (isLoginMode) {
            binding.tvTitle.text = if (isReAuth) "Locked 🔐" else "Welcome Back 👋"
            binding.tvSubtitleForm.text = if (isReAuth) "Confirm identity to continue" else "Sign in to your account"
            binding.btnSubmit.text = "Login"
            binding.tilName.visibility = View.GONE
            binding.tilPhone.visibility = View.GONE
            binding.tilConfirmPassword.visibility = View.GONE
            binding.etPassword.hint = "Enter Password"
            binding.tilPassword.hint = "Password"
            binding.tvToggleMode.text = if (isReAuth) "" else "Don't have an account? Register"
            binding.btnBiometric.visibility =
                if ((applicationContext as FinanceApp).prefs.isBiometricEnabled())
                    View.VISIBLE else View.GONE
            
            // For Re-Auth, we can pre-fill email if available
            lifecycleScope.launch {
                val userId = (applicationContext as FinanceApp).prefs.getCurrentUserId()
                if (userId != -1L) {
                    val user = (applicationContext as FinanceApp).repository.getUser(userId)
                    user?.let { binding.etEmail.setText(it.email) }
                }
            }
        } else {
            binding.tvTitle.text = "Create Account"
            binding.tvSubtitleForm.text = "Start your financial journey"
            binding.btnSubmit.text = "Register"
            binding.tilName.visibility = View.VISIBLE
            binding.tilPhone.visibility = View.VISIBLE
            binding.tilConfirmPassword.visibility = View.VISIBLE
            binding.etPassword.hint = "Create Password"
            binding.tilPassword.hint = "Password"
            binding.tvToggleMode.text = "Already have an account? Login"
            binding.btnBiometric.visibility = View.GONE
        }
    }

    private fun showTopError(message: String) {
        val layout = LayoutInflater.from(this).inflate(R.layout.layout_custom_toast, findViewById(android.R.id.content) as? ViewGroup, false)
        layout.findViewById<TextView>(R.id.tvToastMessage).text = message
        
        val toast = Toast(applicationContext)
        toast.duration = Toast.LENGTH_SHORT
        toast.setGravity(Gravity.TOP or Gravity.FILL_HORIZONTAL, 0, 100)
        toast.view = layout
        toast.show()
    }

    private fun performLogin() {
        val email = binding.etEmail.text.toString().trim()
        val password = binding.etPassword.text.toString().trim()

        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            binding.etEmail.error = "Valid email required"; return
        }
        if (!isPasswordValid(password)) {
            showTopError("Incorrect format password")
            return
        }

        lifecycleScope.launch {
            val app = applicationContext as FinanceApp
            val user = app.repository.getUserByEmail(email)
            if (user != null && user.pin == hashPassword(password)) {
                app.prefs.setCurrentUserId(user.id)
                app.prefs.setLoggedIn(true)
                goToMain()
            } else {
                Toast.makeText(this@AuthActivity,
                    "❌ Invalid email or password", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun isPasswordValid(password: String): Boolean {
        val hasMinLength = password.length >= 6
        val hasLetter = password.any { it.isLetter() }
        val hasDigit = password.any { it.isDigit() }
        val hasUpper = password.any { it.isUpperCase() }
        return hasMinLength && hasLetter && hasDigit && hasUpper
    }

    private fun performRegister() {
        val name  = binding.etName.text.toString().trim()
        val email = binding.etEmail.text.toString().trim()
        val phone = binding.etPhone.text.toString().trim()
        val password = binding.etPassword.text.toString().trim()
        val confirmPassword = binding.etConfirmPassword.text.toString().trim()

        if (name.isBlank()) { binding.etName.error = "Name required"; return }
        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            binding.etEmail.error = "Valid email required"; return
        }
        if (!isPasswordValid(password)) {
            showTopError("Incorrect format password")
            return
        }
        if (password != confirmPassword) {
            binding.etConfirmPassword.error = "Passwords do not match"; return
        }

        lifecycleScope.launch {
            val app = applicationContext as FinanceApp
            val existing = app.repository.getUserByEmail(email)
            if (existing != null) {
                Toast.makeText(this@AuthActivity,
                    "Email already registered", Toast.LENGTH_SHORT).show()
                return@launch
            }
            val userId = app.repository.createUser(
                User(name = name, email = email, phone = phone, pin = hashPassword(password))
            )
            app.prefs.setCurrentUserId(userId)
            app.prefs.setLoggedIn(true)
            Toast.makeText(this@AuthActivity, "✅ Account created!", Toast.LENGTH_SHORT).show()
            goToMain(justRegistered = true)
        }
    }

    private fun showBiometricPrompt(isAutoStart: Boolean = false) {
        val biometricManager = BiometricManager.from(this)
        if (biometricManager.canAuthenticate(
                BiometricManager.Authenticators.BIOMETRIC_STRONG) !=
            BiometricManager.BIOMETRIC_SUCCESS) {
            if (!isAutoStart) Toast.makeText(this, "Biometric not available", Toast.LENGTH_SHORT).show()
            binding.authContainer.visibility = View.VISIBLE
            return
        }

        val executor = ContextCompat.getMainExecutor(this)
        val prompt = BiometricPrompt(this, executor, object : BiometricPrompt.AuthenticationCallback() {
            override fun onAuthenticationSucceeded(result: BiometricPrompt.AuthenticationResult) {
                if (isReAuth) {
                    finish()
                } else {
                    lifecycleScope.launch {
                        val app = applicationContext as FinanceApp
                        val user = app.repository.getFirstUser()
                        if (user != null) {
                            app.prefs.setCurrentUserId(user.id)
                            app.prefs.setLoggedIn(true)
                            goToMain()
                        }
                    }
                }
            }
            override fun onAuthenticationError(code: Int, msg: CharSequence) {
                if (!isAutoStart) Toast.makeText(this@AuthActivity, "Auth error: $msg", Toast.LENGTH_SHORT).show()
                binding.authContainer.visibility = View.VISIBLE
                
                // If it's re-auth and they cancel/error, we must show the login form to allow bypass
                if (isReAuth) {
                    binding.tvTitle.text = "Locked 🔐"
                    binding.tvSubtitleForm.text = "Please enter password to unlock"
                }
            }
            override fun onAuthenticationFailed() {
                if (!isAutoStart) Toast.makeText(this@AuthActivity, "Authentication failed", Toast.LENGTH_SHORT).show()
            }
        })

        val info = BiometricPrompt.PromptInfo.Builder()
            .setTitle("FinTrack Security")
            .setSubtitle("Use your biometric to unlock")
            .setNegativeButtonText("Use Password")
            .build()

        prompt.authenticate(info)
    }

    private fun goToMain(justRegistered: Boolean = false) {
        if (isReAuth) {
            finish()
        } else {
            startActivity(Intent(this, MainActivity::class.java).apply {
                flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                if (justRegistered) {
                    putExtra("JUST_REGISTERED", true)
                }
            })
            finish()
        }
    }

    private fun hashPassword(password: String): String {
        val digest = MessageDigest.getInstance("SHA-256")
        return digest.digest(password.toByteArray()).joinToString("") { "%02x".format(it) }
    }
}
