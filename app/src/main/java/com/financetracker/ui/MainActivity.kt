package com.financetracker.ui

import android.Manifest
import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.graphics.Rect
import android.graphics.Typeface
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.view.GravityCompat
import androidx.lifecycle.DefaultLifecycleObserver
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.ProcessLifecycleOwner
import androidx.lifecycle.lifecycleScope
import androidx.navigation.NavController
import androidx.navigation.fragment.NavHostFragment
import com.financetracker.FinanceApp
import com.financetracker.R
import com.financetracker.data.sms.SmsImportWorker
import com.financetracker.data.sms.SmsDirectImporter
import com.financetracker.databinding.ActivityMainBinding
import com.financetracker.ui.auth.AuthActivity
import com.financetracker.utils.PrefsManager
import com.financetracker.utils.SmsParser
import com.financetracker.utils.SmsPermissionHelper
import com.getkeepsafe.taptargetview.TapTarget
import com.getkeepsafe.taptargetview.TapTargetSequence
import com.getkeepsafe.taptargetview.TapTargetView
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.google.android.material.snackbar.Snackbar
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var navController: NavController
    private val prefs by lazy { PrefsManager(this) }

    private var smsSetupDone = false
    private var isAppInForeground = false

    private val appLifecycleObserver = object : DefaultLifecycleObserver {
        override fun onStart(owner: LifecycleOwner) {
            if (!isAppInForeground) {
                isAppInForeground = true
                checkSecurityLock()
            }
        }

        override fun onStop(owner: LifecycleOwner) {
            isAppInForeground = false
        }
    }

    private val navMap = mapOf<Int, Int>(
        R.id.nav_home         to R.id.homeFragment,
        R.id.nav_transactions to R.id.transactionsFragment,
        R.id.nav_insights     to R.id.insightsFragment,
        R.id.nav_budgets      to R.id.budgetsFragment,
        R.id.nav_chama        to R.id.chamaFragment
    )

    private val smsPermissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            SmsImportWorker.schedule(this)
            SmsImportWorker.runOnce(this)
            triggerSmsImport()
        } else {
            Snackbar.make(binding.root, "SMS permission denied. Auto-import disabled.", Snackbar.LENGTH_LONG).show()
        }
        
        if (intent.getBooleanExtra("JUST_REGISTERED", false)) {
            intent.removeExtra("JUST_REGISTERED")
            checkAndStartTour(delay = 500)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayShowTitleEnabled(false)

        setupNavigation()
        setupDarkModeToggle()
        setupDonationSidebar()
        setupNotificationBadge()
        observeUnreadCount()

        binding.btnLogout.setOnClickListener { showLogoutDialog() }

        ProcessLifecycleOwner.get().lifecycle.addObserver(appLifecycleObserver)

        if (intent.getBooleanExtra("JUST_REGISTERED", false)) {
            setupSmsImport(forceShow = true)
        } else {
            checkAndStartTour()
        }
    }

    private fun checkAndStartTour(delay: Long = 1500) {
        if (!prefs.getBoolean("app_tour_shown_v11", false)) {
            binding.root.postDelayed({ startComprehensiveTour() }, delay)
        }
    }

    private fun startComprehensiveTour() {
        val homeSequence = TapTargetSequence(this)
            .targets(
                TapTarget.forView(binding.tvToolbarTitle, "Welcome to FinanceTracker! 🚀", "Let's take a quick smart tour to show you how to master your money.")
                    .outerCircleColor(R.color.primary)
                    .targetCircleColor(android.R.color.white)
                    .titleTextSize(24)
                    .descriptionTextSize(16)
                    .cancelable(false)
                    .transparentTarget(true)
                    .targetRadius(60),

                TapTarget.forView(binding.btnNotifications, "Smart Notifications 🔔", "Stay updated on budget alerts and new transactions automatically detected from your SMS.")
                    .outerCircleColor(R.color.primary)
                    .cancelable(false)
                    .targetRadius(40),

                TapTarget.forView(findViewById(R.id.nav_transactions), "Step 2: Transactions 📜", "We'll switch to the Transactions tab now to see your spending history.")
                    .outerCircleColor(R.color.primary)
                    .cancelable(false)
                    .targetRadius(40)
            )
            .listener(object : TapTargetSequence.Listener {
                override fun onSequenceFinish() {
                    navigateToTransactionsTour()
                }
                override fun onSequenceStep(lastTarget: TapTarget?, targetClicked: Boolean) {}
                override fun onSequenceCanceled(lastTarget: TapTarget?) {}
            })
        
        homeSequence.start()
    }

    private fun navigateToTransactionsTour() {
        navController.navigate(R.id.transactionsFragment)
        binding.bottomNav.selectedItemId = R.id.nav_transactions
        
        binding.root.postDelayed({
            val rv = findViewInHierarchy(binding.root, R.id.rv_transactions)
            val emptyState = findViewInHierarchy(binding.root, R.id.layout_empty)
            
            val transactionsSequence = TapTargetSequence(this)
            
            transactionsSequence.targets(
                TapTarget.forView(binding.fab, "Add Manual Entry ➕", "Did you spend physical cash? Use this button to add it manually so your balance stays accurate.")
                    .outerCircleColor(R.color.primary)
                    .cancelable(false)
                    .targetRadius(45)
            )

            val targetView = if (rv != null && rv.visibility == View.VISIBLE) rv else emptyState
            
            if (targetView != null) {
                val location = IntArray(2)
                targetView.getLocationOnScreen(location)
                val centerX = location[0] + targetView.width / 2
                val centerY = location[1] + (targetView.height / 3)
                
                transactionsSequence.targets(
                    TapTarget.forBounds(Rect(centerX - 50, centerY - 50, centerX + 50, centerY + 50), 
                        "Smart Categorization 🧠", 
                        "Tap on any transaction in this list to change its category. You can even choose to apply this to all future transactions from the same merchant!")
                        .outerCircleColor(R.color.primary)
                        .targetCircleColor(android.R.color.white)
                        .titleTextSize(24)
                        .descriptionTextSize(16)
                        .cancelable(false)
                        .transparentTarget(true)
                        .targetRadius(100)
                )
            }

            transactionsSequence.listener(object : TapTargetSequence.Listener {
                override fun onSequenceFinish() {
                    navigateToInsightsTour()
                }
                override fun onSequenceStep(lastTarget: TapTarget?, targetClicked: Boolean) {}
                override fun onSequenceCanceled(lastTarget: TapTarget?) {}
            })
            transactionsSequence.start()
        }, 1500)
    }

    private fun findViewInHierarchy(root: View, id: Int): View? {
        if (root.id == id) return root
        if (root is ViewGroup) {
            for (i in 0 until root.childCount) {
                val found = findViewInHierarchy(root.getChildAt(i), id)
                if (found != null) return found
            }
        }
        return null
    }

    private fun navigateToInsightsTour() {
        navController.navigate(R.id.insightsFragment)
        binding.bottomNav.selectedItemId = R.id.nav_insights

        binding.root.postDelayed({
            TapTargetView.showFor(this,
                TapTarget.forView(findViewById(R.id.nav_budgets), "Step 3: Budgets & Planning 🎯", "Let's see how you can set limits and save more.")
                    .outerCircleColor(R.color.primary)
                    .cancelable(false)
                    .targetRadius(40),
                object : TapTargetView.Listener() {
                    override fun onTargetClick(view: TapTargetView?) {
                        super.onTargetClick(view)
                        navigateToBudgetsTour()
                    }
                }
            )
        }, 800)
    }

    private fun navigateToBudgetsTour() {
        navController.navigate(R.id.budgetsFragment)
        binding.bottomNav.selectedItemId = R.id.nav_budgets

        binding.root.postDelayed({
            TapTargetView.showFor(this,
                TapTarget.forView(findViewById(R.id.nav_chama), "Step 4: Chamas & Groups 🤝", "Finally, let's look at your investment group manager.")
                    .outerCircleColor(R.color.primary)
                    .cancelable(false)
                    .targetRadius(40),
                object : TapTargetView.Listener() {
                    override fun onTargetClick(view: TapTargetView?) {
                        super.onTargetClick(view)
                        navigateToChamaTour()
                    }
                }
            )
        }, 800)
    }

    private fun navigateToChamaTour() {
        navController.navigate(R.id.chamaFragment)
        binding.bottomNav.selectedItemId = R.id.nav_chama

        binding.root.postDelayed({
            TapTargetView.showFor(this,
                TapTarget.forView(findViewById(R.id.nav_home), "Finish Tour 🏁", "You're all set! We'll head back home so you can start tracking.")
                    .outerCircleColor(R.color.primary)
                    .cancelable(false)
                    .targetRadius(40),
                object : TapTargetView.Listener() {
                    override fun onTargetClick(view: TapTargetView?) {
                        super.onTargetClick(view)
                        completeTour()
                    }
                    override fun onTargetDismissed(view: TapTargetView?, userInitiated: Boolean) {
                        super.onTargetDismissed(view, userInitiated)
                        completeTour()
                    }
                }
            )
        }, 800)
    }

    private fun completeTour() {
        navController.navigate(R.id.homeFragment)
        binding.bottomNav.selectedItemId = R.id.nav_home
        lifecycleScope.launch {
            prefs.putBoolean("app_tour_shown_v11", true)
            prefs.putBoolean("app_tour_shown", true)
        }
        Toast.makeText(this@MainActivity, "Tour complete! Happy tracking!", Toast.LENGTH_LONG).show()
    }

    private fun checkSecurityLock() {
        if (prefs.isBiometricEnabled()) {
            val intent = Intent(this, AuthActivity::class.java).apply {
                putExtra("FORCE_BIOMETRIC", true)
                putExtra("IS_RE_AUTH", true)
            }
            startActivity(intent)
        }
    }

    private fun showLogoutDialog() {
        MaterialAlertDialogBuilder(this)
            .setTitle("Sign Out")
            .setMessage("Are you sure you want to sign out? Your data will be saved.")
            .setPositiveButton("Sign Out") { _, _ ->
                lifecycleScope.launch {
                    (applicationContext as FinanceApp).prefs.logout()
                    val intent = Intent(this@MainActivity, AuthActivity::class.java)
                    intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                    startActivity(intent)
                    finish()
                }
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun setupSmsImport(forceShow: Boolean = false) {
        val isJustRegistered = intent.getBooleanExtra("JUST_REGISTERED", false)
        if ((!smsSetupDone || forceShow) && !SmsPermissionHelper.hasPermission(this)) {
            smsSetupDone = true
            MaterialAlertDialogBuilder(this)
                .setTitle("📨 Auto-import Transactions")
                .setMessage("FinanceTracker can automatically detect transactions from your messages.\n\nYour messages are read locally.")
                .setPositiveButton("Allow") { _, _ ->
                    SmsPermissionHelper.requestPermission(smsPermissionLauncher)
                }
                .setNegativeButton("Not now") { _, _ ->
                    if (isJustRegistered) {
                        intent.removeExtra("JUST_REGISTERED")
                        checkAndStartTour(delay = 500)
                    }
                }
                .setOnCancelListener {
                    if (isJustRegistered) {
                        intent.removeExtra("JUST_REGISTERED")
                        checkAndStartTour(delay = 500)
                    }
                }
                .setCancelable(false)
                .show()
            return
        }

        if (SmsPermissionHelper.hasPermission(this)) {
            triggerSmsImport()
        }
        
        if (isJustRegistered) {
            intent.removeExtra("JUST_REGISTERED")
            checkAndStartTour(delay = 500)
        }
    }

    private fun triggerSmsImport() {
        SmsImportWorker.schedule(this)
        lifecycleScope.launch {
            val app = applicationContext as FinanceApp
            val userId = app.prefs.getCurrentUserId()
            if (userId != -1L) {
                SmsDirectImporter(applicationContext).importNewMessages(userId)
            }
        }
    }

    private fun setupNavigation() {
        val navHost = supportFragmentManager.findFragmentById(R.id.navHostFragment) as NavHostFragment
        navController = navHost.navController

        binding.bottomNav.setOnItemSelectedListener { item ->
            val dest = navMap[item.itemId] ?: return@setOnItemSelectedListener false
            if (navController.currentDestination?.id != dest) navController.navigate(dest)
            true
        }

        navController.addOnDestinationChangedListener { _, dest, _ ->
            val isMainDest = navMap.values.contains(dest.id)
            binding.bottomNav.visibility = if (isMainDest) View.VISIBLE else View.GONE
            
            binding.fab.visibility = if (dest.id == R.id.transactionsFragment) {
                View.VISIBLE
            } else {
                View.GONE
            }

            binding.tvToolbarTitle.text = when (dest.id) {
                R.id.homeFragment           -> getString(R.string.app_name)
                R.id.transactionsFragment   -> "Transactions"
                R.id.insightsFragment       -> "Insights"
                R.id.budgetsFragment        -> "Budgets"
                R.id.chamaFragment          -> "Chama"
                R.id.notificationsFragment  -> "Alerts"
                R.id.addTransactionFragment -> "Add Transaction"
                R.id.settingsFragment       -> "Settings"
                else                        -> getString(R.string.app_name)
            }

            if (dest.id == R.id.homeFragment) {
                setupSmsImport()
            }
        }

        binding.fab.setOnClickListener {
            navController.navigate(R.id.addTransactionFragment)
        }
        binding.btnNotifications.setOnClickListener { navController.navigate(R.id.notificationsFragment) }
    }

    private fun setupDarkModeToggle() {
        lifecycleScope.launch {
            prefs.isDarkModeFlow().collectLatest { isDark ->
                binding.switchDarkMode.isChecked = isDark
            }
        }
        binding.switchDarkMode.setOnCheckedChangeListener { _, isChecked ->
            lifecycleScope.launch {
                prefs.setDarkMode(isChecked)
                AppCompatDelegate.setDefaultNightMode(
                    if (isChecked) AppCompatDelegate.MODE_NIGHT_YES
                    else AppCompatDelegate.MODE_NIGHT_NO
                )
            }
        }
    }

    private fun setupDonationSidebar() {
        binding.btnDonation.setOnClickListener { toggleDonationSidebar() }
        binding.donationSidebar.btnCopyPaybill.setOnClickListener {
            copyToClipboard("M-Pesa Number", "+254 115807580")
            openMpesaWithAmount(0)
        }
        binding.donationSidebar.btnCopyPaypal.setOnClickListener  {
            copyToClipboard("PayPal Email", "davelockedps@gmail.com")
            openPayPal()
        }
        binding.donationSidebar.btnPaypalAction.setOnClickListener { openPayPal() }
        binding.donationSidebar.btnCopyBank.setOnClickListener {
            copyToClipboard("Bank Details", "Bank: Equity Bank Kenya\nAccount: 0710183084902\nName: Dave Locked")
            Toast.makeText(this, "Bank details copied!", Toast.LENGTH_LONG).show()
        }
        binding.donationSidebar.btn50.setOnClickListener  { openMpesaWithAmount(50) }
        binding.donationSidebar.btn100.setOnClickListener { openMpesaWithAmount(100) }
        binding.donationSidebar.btn500.setOnClickListener { openMpesaWithAmount(500) }
    }

    fun toggleDonationSidebar() {
        if (binding.drawerLayout.isDrawerOpen(GravityCompat.END))
            binding.drawerLayout.closeDrawer(GravityCompat.END)
        else
            binding.drawerLayout.openDrawer(GravityCompat.END)
    }

    private fun copyToClipboard(label: String, text: String) {
        val cb = getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
        cb.setPrimaryClip(ClipData.newPlainText(label, text))
        Snackbar.make(binding.root, "✅ Copied: $text", Snackbar.LENGTH_SHORT).show()
    }

    private fun openMpesaWithAmount(amount: Int) {
        val msg = if (amount > 0) "Send Money to 0115807580, Amount: KES $amount" else "Send Money to 0115807580"
        Toast.makeText(this, msg, Toast.LENGTH_LONG).show()
        binding.drawerLayout.closeDrawer(GravityCompat.END)
    }

    private fun openPayPal() {
        val uri = Uri.parse("https://www.paypal.com/cgi-bin/webscr?cmd=_s-xclick&hosted_button_id=YOUR_ID_OR_EMAIL&email=davelockedps@gmail.com")
        startActivity(Intent(Intent.ACTION_VIEW, uri))
    }

    private fun setupNotificationBadge() {}

    private fun observeUnreadCount() {
        val app = applicationContext as FinanceApp
        val userId = app.prefs.getCurrentUserId()
        if (userId == -1L) return
        lifecycleScope.launch {
            app.repository.getUnreadCount(userId).collectLatest { count ->
                binding.tvNotifBadge.visibility = if (count > 0) View.VISIBLE else View.GONE
                binding.tvNotifBadge.text       = if (count > 9) "9+" else count.toString()
            }
        }
    }

    override fun onBackPressed() {
        if (binding.drawerLayout.isDrawerOpen(GravityCompat.END)) {
            binding.drawerLayout.closeDrawer(GravityCompat.END)
        } else if (navController.currentDestination?.id != R.id.homeFragment) {
            if (!navController.popBackStack()) showLogoutDialog()
        } else {
            showLogoutDialog()
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        ProcessLifecycleOwner.get().lifecycle.removeObserver(appLifecycleObserver)
    }
}
