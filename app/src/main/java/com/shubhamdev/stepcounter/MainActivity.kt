package com.shubhamdev.stepcounter

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.rememberNavController
import com.shubhamdev.stepcounter.core.navigation.AppNavGraph
import com.shubhamdev.stepcounter.data.datastore.PreferencesManager
import com.shubhamdev.stepcounter.ui.theme.StepCounterTheme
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
