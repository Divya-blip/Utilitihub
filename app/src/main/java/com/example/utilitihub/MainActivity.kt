package com.example.utilitihub

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.utilitihub.ui.theme.UtilitihubTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            UtilitihubTheme {
                // AppNavigation is the single source of truth for the app's navigation
                AppNavigation()
            }
        }
    }
}

/**
 * Sets up the navigation graph for the application. This is the central hub
 * for all screen-to-screen navigation.
 */
@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "welcome" // The app always starts at the Welcome screen
    ) {
        // --- AUTHENTICATION FLOW ---
        composable("welcome") {
            WelcomeScreen(
                onSignUpClicked = { navController.navigate("signup") },
                onLogInClicked = { navController.navigate("login") }
            )
        }
        composable("signup") {
            SignUpScreen(
                onNavigateBack = { navController.popBackStack() },
                onSignInClicked = {
                    navController.navigate("login") {
                        popUpTo("signup") { inclusive = true }
                    }
                },
                onSignUpSuccess = {
                    navController.navigate("linkAccount") {
                        popUpTo("welcome") { inclusive = true }
                    }
                }
            )
        }
        composable("login") {
            LoginScreen(
                onNavigateBack = { navController.popBackStack() },
                onLoginSuccess = {
                    navController.navigate("linkAccount") {
                        popUpTo("welcome") { inclusive = true }
                    }
                },
                onSignUpClicked = {
                    navController.navigate("signup") {
                        popUpTo("login") { inclusive = true }
                    }
                },
                onForgotPasswordClicked = { /* TODO: Navigate to password reset screen */ }
            )
        }
        composable("linkAccount") {
            LinkAccountScreen(
                onNavigateBack = { navController.popBackStack() },
                onLinkAccountSuccess = {
                    navController.navigate("dashboard") {
                        popUpTo("welcome") { inclusive = true }
                    }
                }
            )
        }

        // --- MAIN APP FLOW ---
        composable("dashboard") {
            DashboardScreen(
                onNavigateToSettings = { navController.navigate("accounts") },
                onNavigateToBilling = { navController.navigate("billing") },
                onNavigateToUsage = { navController.navigate("usage") },
                onNavigateToNotifications = { navController.navigate("notifications") },
                onNavigateToSupport = { navController.navigate("support") } // <-- FIXED
            )
        }
        composable("accounts") {
            AccountsScreen(
                onNavigateBack = { navController.popBackStack() },
                onAddAccountClicked = { navController.navigate("linkAccount") }
            )
        }
        composable("billing") {
            BillingScreen(
                onNavigateBack = { navController.popBackStack() },
                onNavigateToDashboard = { navController.navigate("dashboard") { popUpTo("dashboard") { inclusive = true } } },
                onNavigateToUsage = { navController.navigate("usage") { popUpTo("dashboard") } },
                onNavigateToNotifications = { navController.navigate("notifications") { popUpTo("dashboard") } },
                onNavigateToSupport = { navController.navigate("support") { popUpTo("dashboard") } } // <-- FIXED
            )
        }
        composable("usage") {
            UsageScreen(
                onNavigateBack = { navController.popBackStack() },
                onNavigateToDashboard = { navController.navigate("dashboard") { popUpTo("dashboard") { inclusive = true } } },
                onNavigateToBilling = { navController.navigate("billing") { popUpTo("dashboard") } },
                onNavigateToNotifications = { navController.navigate("notifications") { popUpTo("dashboard") } },
                onNavigateToSupport = { navController.navigate("support") { popUpTo("dashboard") } } // <-- FIXED
            )
        }
        composable("notifications") {
            NotificationsScreen(
                onNavigateBack = { navController.popBackStack() },
                onNavigateToDashboard = { navController.navigate("dashboard") { popUpTo("dashboard") { inclusive = true } } },
                onNavigateToBilling = { navController.navigate("billing") { popUpTo("dashboard") } },
                onNavigateToUsage = { navController.navigate("usage") { popUpTo("dashboard") } },
                onNavigateToSupport = { navController.navigate("support") { popUpTo("dashboard") } } // <-- FIXED
            )
        }

        // --- NEW: Defines the "support" route ---
        composable("support") {
            SupportScreen(
                onNavigateBack = { navController.popBackStack() },
                onNavigateToDashboard = { navController.navigate("dashboard") { popUpTo("dashboard") { inclusive = true } } },
                onNavigateToBilling = { navController.navigate("billing") { popUpTo("dashboard") } },
                onNavigateToUsage = { navController.navigate("usage") { popUpTo("dashboard") } },
                onNavigateToNotifications = { navController.navigate("notifications") { popUpTo("dashboard") } }
            )
        }
    }
}
