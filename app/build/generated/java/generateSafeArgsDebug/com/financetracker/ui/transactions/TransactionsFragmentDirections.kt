package com.financetracker.ui.transactions

import androidx.`annotation`.CheckResult
import androidx.navigation.ActionOnlyNavDirections
import androidx.navigation.NavDirections
import com.financetracker.R

public class TransactionsFragmentDirections private constructor() {
  public companion object {
    @CheckResult
    public fun actionTransactionsToAddTransaction(): NavDirections = ActionOnlyNavDirections(R.id.action_transactions_to_addTransaction)
  }
}
