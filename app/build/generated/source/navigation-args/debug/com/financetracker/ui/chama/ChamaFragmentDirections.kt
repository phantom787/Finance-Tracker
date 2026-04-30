package com.financetracker.ui.chama

import android.os.Bundle
import androidx.navigation.NavDirections
import com.financetracker.R
import kotlin.Int
import kotlin.Long

public class ChamaFragmentDirections private constructor() {
  private data class ActionChamaFragmentToChamaDetailsFragment(
    public val chamaId: Long,
  ) : NavDirections {
    public override val actionId: Int = R.id.action_chamaFragment_to_chamaDetailsFragment

    public override val arguments: Bundle
      get() {
        val result = Bundle()
        result.putLong("chamaId", this.chamaId)
        return result
      }
  }

  public companion object {
    public fun actionChamaFragmentToChamaDetailsFragment(chamaId: Long): NavDirections =
        ActionChamaFragmentToChamaDetailsFragment(chamaId)
  }
}
