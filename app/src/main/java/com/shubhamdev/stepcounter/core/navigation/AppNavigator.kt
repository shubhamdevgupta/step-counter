package com.shubhamdev.stepcounter.core.navigation


sealed class Screen(val route: String) {

    // Splash
    data object Splash : Screen("splash")

    // Onboarding Screens
    data object OnboardingWelcome : Screen("onboarding_welcome")
    data object OnboardingQuote : Screen("onboarding_quote")
    data object OnboardingWhy : Screen("onboarding_why")
    data object OnboardingPermissions : Screen("onboarding_permissions")

    // Main app
    data object Dashboard : Screen("dashboard")
    data object History : Screen("history")
    data object Analytics : Screen("analytics")
    data object Settings : Screen("settings")
    data object Goal : Screen("goal")
    data object Privacy : Screen("privacy")
    data object About : Screen("about")
    object Achievements : Screen("achievements")
    object DailySummary  : Screen("daily_summary")

}
