package com.financetracker.ui.dashboard

import androidx.`annotation`.CheckResult
import androidx.navigation.ActionOnlyNavDirections
import androidx.navigation.NavDirections
import com.financetracker.R

public class HomeFragmentDirections private constructor() {
  public companion object {
    @CheckResult
    public fun actionHomeToTransactions(): NavDirections = ActionOnlyNavDirections(R.id.action_home_to_transactions)

    @CheckResult
    public fun actionHomeToAddTransaction(): NavDirections = ActionOnlyNavDirections(R.id.action_home_to_addTransaction)
  }
}
