package com.financetracker.ui.dashboard

import androidx.`annotation`.CheckResult
import androidx.navigation.ActionOnlyNavDirections
import androidx.navigation.NavDirections
import com.financetracker.R

public class DashboardFragmentDirections private constructor() {
  public companion object {
    @CheckResult
    public fun actionDashboardToTransactions(): NavDirections = ActionOnlyNavDirections(R.id.action_dashboard_to_transactions)

    @CheckResult
    public fun actionDashboardToAddTransaction(): NavDirections = ActionOnlyNavDirections(R.id.action_dashboard_to_addTransaction)
  }
}
