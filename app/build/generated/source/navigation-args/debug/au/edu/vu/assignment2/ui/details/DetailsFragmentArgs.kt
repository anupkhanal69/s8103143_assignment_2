package au.edu.vu.assignment2.ui.details

import android.os.Bundle
import androidx.lifecycle.SavedStateHandle
import androidx.navigation.NavArgs
import java.lang.IllegalArgumentException
import kotlin.String
import kotlin.jvm.JvmStatic

public data class DetailsFragmentArgs(
  public val ticker: String = "",
) : NavArgs {
  public fun toBundle(): Bundle {
    val result = Bundle()
    result.putString("ticker", this.ticker)
    return result
  }

  public fun toSavedStateHandle(): SavedStateHandle {
    val result = SavedStateHandle()
    result.set("ticker", this.ticker)
    return result
  }

  public companion object {
    @JvmStatic
    public fun fromBundle(bundle: Bundle): DetailsFragmentArgs {
      bundle.setClassLoader(DetailsFragmentArgs::class.java.classLoader)
      val __ticker : String?
      if (bundle.containsKey("ticker")) {
        __ticker = bundle.getString("ticker")
        if (__ticker == null) {
          throw IllegalArgumentException("Argument \"ticker\" is marked as non-null but was passed a null value.")
        }
      } else {
        __ticker = ""
      }
      return DetailsFragmentArgs(__ticker)
    }

    @JvmStatic
    public fun fromSavedStateHandle(savedStateHandle: SavedStateHandle): DetailsFragmentArgs {
      val __ticker : String?
      if (savedStateHandle.contains("ticker")) {
        __ticker = savedStateHandle["ticker"]
        if (__ticker == null) {
          throw IllegalArgumentException("Argument \"ticker\" is marked as non-null but was passed a null value")
        }
      } else {
        __ticker = ""
      }
      return DetailsFragmentArgs(__ticker)
    }
  }
}
