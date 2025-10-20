// app/src/main/java/au/edu/vu/assignment2/App.kt
package au.edu.vu.assignment2

import android.app.Application
import com.google.android.material.color.DynamicColors
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class App : Application() {
    override fun onCreate() {
        super.onCreate()
        // This applies Material You (dynamic color) on Android 12+
        DynamicColors.applyToActivitiesIfAvailable(this)
    }
}
