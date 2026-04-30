package com.financetracker.ui.dashboard

import androidx.navigation.ActionOnlyNavDirections
import androidx.navigation.NavDirections
import com.financetracker.R

public class HomeFragmentDirections private constructor() {
  public companion object {
    public fun actionHomeToTransactions(): NavDirections =
        ActionOnlyNavDirections(R.id.action_home_to_transactions)

    public fun actionHomeToAddTransaction(): NavDirections =
        ActionOnlyNavDirections(R.id.action_home_to_addTransaction)
  }
}
