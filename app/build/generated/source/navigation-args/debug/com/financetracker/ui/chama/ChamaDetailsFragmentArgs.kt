package com.financetracker.ui.chama

import android.os.Bundle
import androidx.lifecycle.SavedStateHandle
import androidx.navigation.NavArgs
import java.lang.IllegalArgumentException
import kotlin.Long
import kotlin.jvm.JvmStatic

public data class ChamaDetailsFragmentArgs(
  public val chamaId: Long,
) : NavArgs {
  public fun toBundle(): Bundle {
    val result = Bundle()
    result.putLong("chamaId", this.chamaId)
    return result
  }

  public fun toSavedStateHandle(): SavedStateHandle {
    val result = SavedStateHandle()
    result.set("chamaId", this.chamaId)
    return result
  }

  public companion object {
    @JvmStatic
    public fun fromBundle(bundle: Bundle): ChamaDetailsFragmentArgs {
      bundle.setClassLoader(ChamaDetailsFragmentArgs::class.java.classLoader)
      val __chamaId : Long
      if (bundle.containsKey("chamaId")) {
        __chamaId = bundle.getLong("chamaId")
      } else {
        throw IllegalArgumentException("Required argument \"chamaId\" is missing and does not have an android:defaultValue")
      }
      return ChamaDetailsFragmentArgs(__chamaId)
    }

    @JvmStatic
    public fun fromSavedStateHandle(savedStateHandle: SavedStateHandle): ChamaDetailsFragmentArgs {
      val __chamaId : Long?
      if (savedStateHandle.contains("chamaId")) {
        __chamaId = savedStateHandle["chamaId"]
        if (__chamaId == null) {
          throw IllegalArgumentException("Argument \"chamaId\" of type long does not support null values")
        }
      } else {
        throw IllegalArgumentException("Required argument \"chamaId\" is missing and does not have an android:defaultValue")
      }
      return ChamaDetailsFragmentArgs(__chamaId)
    }
  }
}
