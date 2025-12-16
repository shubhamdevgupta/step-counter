package com.shubhamdev.stepcounter

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.navigation.compose.rememberNavController
import com.shubhamdev.stepcounter.core.navigation.AppNavGraph
import com.shubhamdev.stepcounter.data.datastore.PreferencesManager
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
}

