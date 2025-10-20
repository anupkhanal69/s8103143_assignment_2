package au.edu.vu.assignment2.ui.details

import androidx.navigation.NavDirections
import au.edu.vu.assignment2.NavGraphDirections

public class DetailsFragmentDirections private constructor() {
  public companion object {
    public fun actionDetailsFragmentToDashboardFragment(): NavDirections =
        NavGraphDirections.actionDetailsFragmentToDashboardFragment()
  }
}
