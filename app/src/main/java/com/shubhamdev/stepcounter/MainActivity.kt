package com.shubhamdev.stepcounter

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.rememberNavController
import com.google.firebase.database.FirebaseDatabase
import com.shubhamdev.stepcounter.core.navigation.AppNavGraph
import com.shubhamdev.stepcounter.core.util.ServiceHelper
import com.shubhamdev.stepcounter.data.DebugLogger
import com.shubhamdev.stepcounter.data.datastore.PreferencesManager
import com.shubhamdev.stepcounter.ui.theme.StepCounterTheme
import com.shubhamdev.stepcounter.ui.theme.StepTheme
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    @Inject
    lateinit var prefs: PreferencesManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val onboardingCompletedFlow = prefs.onboardingCompletedFlow
        ServiceHelper.startStepService(this)
        DebugLogger.log("SERVICE", "Foreground service STARTED")
        FirebaseDatabase.getInstance().reference
            .child("debug_test")
            .setValue(System.currentTimeMillis())
            .addOnSuccessListener {
                DebugLogger.log("FB_TEST", "Write success!")
            }
            .addOnFailureListener {
                DebugLogger.log("FB_TEST", "Write failed: ${it.message}")
            }

        setContent {
            StepTheme {
                val navController = rememberNavController()
                AppNavGraph(
                    navController = navController,
                    onboardingCompletedFlow = onboardingCompletedFlow,
                    prefs = prefs
                )
        }
    }
}


@Preview(showBackground = true)
@Composable
fun DefaultPreview() {
    StepCounterTheme {
        // small preview; optionally call AppNavGraph with a fake NavController
    }
}
}
