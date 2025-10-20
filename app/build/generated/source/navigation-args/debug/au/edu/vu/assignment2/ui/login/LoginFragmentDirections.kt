package au.edu.vu.assignment2.ui.login

import androidx.navigation.ActionOnlyNavDirections
import androidx.navigation.NavDirections
import au.edu.vu.assignment2.NavGraphDirections
import au.edu.vu.assignment2.R

public class LoginFragmentDirections private constructor() {
  public companion object {
    public fun actionLoginFragmentToDashboardFragment(): NavDirections =
        ActionOnlyNavDirections(R.id.action_loginFragment_to_dashboardFragment)

    public fun actionDetailsFragmentToDashboardFragment(): NavDirections =
        NavGraphDirections.actionDetailsFragmentToDashboardFragment()
  }
}
