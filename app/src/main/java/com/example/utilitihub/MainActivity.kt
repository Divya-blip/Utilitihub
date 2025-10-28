package com.example.utilitihub

import android.content.Context
import android.content.SharedPreferences
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.mutableStateOf
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.utilitihub.ui.theme.UtilitihubTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Initialize language manager
        LanguageManager.initialize(this)

        setContent {
            UtilitihubTheme {
                AppNavigation(this)
            }
        }
    }
}

/**
 * Session Manager for handling login state and user data persistence
 */
object SessionManager {
    private const val PREFS_NAME = "utilitihub_prefs"
    private const val KEY_IS_LOGGED_IN = "is_logged_in"
    private const val KEY_USER_EMAIL = "user_email"
    private const val KEY_USER_NAME = "user_name"

    fun saveLoginState(context: Context, email: String, name: String = "") {
        val editor = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE).edit()
        editor.putBoolean(KEY_IS_LOGGED_IN, true)
        editor.putString(KEY_USER_EMAIL, email)
        editor.putString(KEY_USER_NAME, name)
        editor.apply()
    }

    fun isLoggedIn(context: Context): Boolean {
        return context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .getBoolean(KEY_IS_LOGGED_IN, false)
    }

    fun getUserEmail(context: Context): String {
        return context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .getString(KEY_USER_EMAIL, "") ?: ""
    }

    fun getUserName(context: Context): String {
        return context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .getString(KEY_USER_NAME, "") ?: ""
    }

    fun logout(context: Context) {
        val editor = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE).edit()
        editor.clear()
        editor.apply()
    }
}

@Composable
fun AppNavigation(context: Context) {
    val navController = rememberNavController()
    val isUserLoggedIn = remember { mutableStateOf(SessionManager.isLoggedIn(context)) }

    // Determine start destination based on login state
    val startDestination = if (isUserLoggedIn.value) "dashboard" else "welcome"

    NavHost(
        navController = navController,
        startDestination = startDestination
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
                onSignUpSuccess = { email, name ->
                    SessionManager.saveLoginState(context, email, name)
                    isUserLoggedIn.value = true
                    navController.navigate("linkAccount") {
                        popUpTo("welcome") { inclusive = true }
                    }
                }
            )
        }
        composable("login") {
            LoginScreen(
                onNavigateBack = { navController.popBackStack() },
                onLoginSuccess = { email ->
                    SessionManager.saveLoginState(context, email)
                    isUserLoggedIn.value = true
                    navController.navigate("dashboard") {
                        popUpTo("welcome") { inclusive = true }
                    }
                },
                onSignUpClicked = {
                    navController.navigate("signup") {
                        popUpTo("login") { inclusive = true }
                    }
                },
                onForgotPasswordClicked = { navController.navigate("forgotPassword") }
            )
        }
        composable("forgotPassword") {
            ForgotPasswordScreen(
                onNavigateBack = { navController.popBackStack() },
                onResetLinkSent = {
                    navController.navigate("login") {
                        popUpTo("forgotPassword") { inclusive = true }
                    }
                }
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
                onNavigateToSupport = { navController.navigate("support") },
                onLogout = {
                    SessionManager.logout(context)
                    isUserLoggedIn.value = false
                    navController.navigate("welcome") {
                        popUpTo("dashboard") { inclusive = true }
                    }
                },
                userEmail = SessionManager.getUserEmail(context),
                userName = SessionManager.getUserName(context)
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
                onNavigateToDashboard = { navController.navigate("dashboard") },
                onNavigateToUsage = { navController.navigate("usage") },
                onNavigateToNotifications = { navController.navigate("notifications") },
                onNavigateToSupport = { navController.navigate("support") },
                onNavigateToPaymentMethod = { selectedBills ->
                    // Navigate to payment method screen with selected bills
                    navController.navigate("paymentMethod")
                    // Note: In a real app, you'd pass the selected bills as arguments
                    // For now, we'll use a shared ViewModel or other state management
                }
            )
        }
        composable("usage") {
            UsageScreen(
                onNavigateBack = { navController.popBackStack() },
                onNavigateToDashboard = { navController.navigate("dashboard") },
                onNavigateToBilling = { navController.navigate("billing") },
                onNavigateToNotifications = { navController.navigate("notifications") },
                onNavigateToSupport = { navController.navigate("support") }
            )
        }
        composable("notifications") {
            NotificationsScreen(
                onNavigateBack = { navController.popBackStack() },
                onNavigateToDashboard = { navController.navigate("dashboard") },
                onNavigateToBilling = { navController.navigate("billing") },
                onNavigateToUsage = { navController.navigate("usage") },
                onNavigateToSupport = { navController.navigate("support") }
            )
        }
        composable("support") {
            SupportScreen(
                onNavigateBack = { navController.popBackStack() },
                onNavigateToDashboard = { navController.navigate("dashboard") },
                onNavigateToBilling = { navController.navigate("billing") },
                onNavigateToUsage = { navController.navigate("usage") },
                onNavigateToNotifications = { navController.navigate("notifications") }
            )
        }

        // --- PAYMENT FLOW ---
        composable("paymentMethod") {
            // For demo purposes, using empty list. In real app, pass selected bills
            PaymentMethodScreen(
                selectedBills = emptyList(), // You'll need to pass actual selected bills
                onNavigateBack = { navController.popBackStack() },
                onPaymentComplete = {
                    // Navigate back to billing screen after payment
                    navController.navigate("billing") {
                        popUpTo("paymentMethod") { inclusive = true }
                    }
                }
            )
        }
    }
}