package au.edu.vu.assignment2

import androidx.navigation.ActionOnlyNavDirections
import androidx.navigation.NavDirections

public class NavGraphDirections private constructor() {
  public companion object {
    public fun actionDetailsFragmentToDashboardFragment(): NavDirections =
        ActionOnlyNavDirections(R.id.action_detailsFragment_to_dashboardFragment)
  }
}
