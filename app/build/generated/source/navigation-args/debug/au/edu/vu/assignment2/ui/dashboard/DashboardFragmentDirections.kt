package au.edu.vu.assignment2.ui.dashboard

import android.os.Bundle
import androidx.navigation.NavDirections
import au.edu.vu.assignment2.NavGraphDirections
import au.edu.vu.assignment2.R
import kotlin.Int
import kotlin.String

public class DashboardFragmentDirections private constructor() {
  private data class ActionDashboardFragmentToDetailsFragment(
    public val ticker: String = "",
  ) : NavDirections {
    public override val actionId: Int = R.id.action_dashboardFragment_to_detailsFragment

    public override val arguments: Bundle
      get() {
        val result = Bundle()
        result.putString("ticker", this.ticker)
        return result
      }
  }

  public companion object {
    public fun actionDashboardFragmentToDetailsFragment(ticker: String = ""): NavDirections =
        ActionDashboardFragmentToDetailsFragment(ticker)

    public fun actionDetailsFragmentToDashboardFragment(): NavDirections =
        NavGraphDirections.actionDetailsFragmentToDashboardFragment()
  }
}
