package com.shubhamdev.stepcounter.core.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.shubhamdev.stepcounter.data.datastore.PreferencesManager
import com.shubhamdev.stepcounter.presentation.dashboard.DashboardScreen
import com.shubhamdev.stepcounter.presentation.history.HistoryScreen
import com.shubhamdev.stepcounter.presentation.onboarding.OnboardingPermissionInfoScreen
import com.shubhamdev.stepcounter.presentation.onboarding.OnboardingQuoteScreen
import com.shubhamdev.stepcounter.presentation.onboarding.OnboardingWelcomeScreen
import com.shubhamdev.stepcounter.presentation.onboarding.OnboardingWhyScreen
import com.shubhamdev.stepcounter.presentation.splash.SplashScreen
import kotlinx.coroutines.flow.StateFlow

@Composable
fun AppNavGraph(
    navController: NavHostController,
    onboardingCompletedFlow: StateFlow<Boolean>,
    prefs: PreferencesManager

) {
    val onboardingCompleted by onboardingCompletedFlow.collectAsState()

    NavHost(
        navController = navController,
        startDestination = Screen.Splash.route
    ) {

        // ----------------------------------------
        // Splash
        // ----------------------------------------
        composable(Screen.Splash.route) {
            SplashScreen(
                onFinish = {
                    if (onboardingCompleted) {
                        navController.navigate(Screen.Dashboard.route) {
                            popUpTo(Screen.Splash.route) { inclusive = true }
                        }
                    } else {
                        navController.navigate(Screen.OnboardingWelcome.route) {
                            popUpTo(Screen.Splash.route) { inclusive = true }
                        }
                    }
                }
            )
        }

        // ----------------------------------------
        // Onboarding Screens
        // ----------------------------------------
        composable(Screen.OnboardingWelcome.route) {
            OnboardingWelcomeScreen(
                onNext = { navController.navigate(Screen.OnboardingQuote.route) }
            )
        }

        composable(Screen.OnboardingQuote.route) {
            OnboardingQuoteScreen(
                onNext = { navController.navigate(Screen.OnboardingWhy.route) }
            )
        }

        composable(Screen.OnboardingWhy.route) {
            OnboardingWhyScreen(
                onNext = { navController.navigate(Screen.OnboardingPermissions.route) }
            )
        }

        composable(Screen.OnboardingPermissions.route) {
            OnboardingPermissionInfoScreen(
                prefs = prefs,
                onContinue = {
                    navController.navigate(Screen.Dashboard.route) {
                        popUpTo(Screen.OnboardingWelcome.route) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.History.route) {
            HistoryScreen(navController = navController)
        }



        // ----------------------------------------
        // Dashboard (Pass navController)
        // ----------------------------------------
        composable(Screen.Dashboard.route) {
            DashboardScreen(navController = navController)
        }
    }
}
