package com.example.utilitihub

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import coil.compose.rememberAsyncImagePainter
import coil.request.ImageRequest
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
        // Defines the "welcome" screen route
        composable("welcome") {
            WelcomeScreen(
                onSignUpClicked = { navController.navigate("signup") },
                onLogInClicked = { navController.navigate("login") }
            )
        }

        // Defines the "signup" screen route
        composable("signup") {
            SignUpScreen(
                onNavigateBack = { navController.popBackStack() },
                // This is for the "Already have an account?" text
                onSignInClicked = {
                    navController.navigate("login") {
                        popUpTo("signup") { inclusive = true }
                    }
                },
                // This is for the main "Sign Up" button's success action
                // This now correctly navigates to Link Account after a successful sign-up
                onSignUpSuccess = {
                    navController.navigate("linkAccount") {
                        // Clear the entire auth flow (welcome, signup) from the back stack
                        popUpTo("welcome") { inclusive = true }
                    }
                }
            )
        }

        // Defines the "login" screen route
        composable("login") {
            LoginScreen(
                onNavigateBack = { navController.popBackStack() },
                onLoginSuccess = {
                    // On success, go to linkAccount and clear the auth flow from the back stack
                    navController.navigate("linkAccount") {
                        popUpTo("welcome") { inclusive = true }
                    }
                },
                onSignUpClicked = {
                    // Navigate to signup, replacing login on the back stack
                    navController.navigate("signup") {
                        popUpTo("login") { inclusive = true }
                    }
                },
                onForgotPasswordClicked = { /* TODO: Navigate to password reset screen */ }
            )
        }

        // Defines the "linkAccount" screen route
        composable("linkAccount") {
            LinkAccountScreen(
                onNavigateBack = {
                    // Since the back stack is cleared, this might exit the app.
                    navController.popBackStack()
                },
                onLinkAccountSuccess = { /* TODO: Navigate to the main dashboard screen */ }
            )
        }
    }
}

/**
 * The initial welcome/onboarding screen.
 * Recommended: Move this to its own file, "WelcomeScreen.kt".
 */
@Composable
fun WelcomeScreen(onSignUpClicked: () -> Unit, onLogInClicked: () -> Unit) {
    val primaryColor = Color(0xFF1193D4)
    val backgroundColor = MaterialTheme.colorScheme.background

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = backgroundColor
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            Image(
                painter = rememberAsyncImagePainter(
                    ImageRequest.Builder(LocalContext.current)
                        .data(data = "https://lh3.googleusercontent.com/aida-public/AB6AXuDF0Ab0JfSn8e__p4lM53N74LFOaJ8AJphAuour4E4QcCpYGkyufnf_spIdN1EQHWrqsrgCC5_Eu05xr3-sfbwQLj1hxtyyZmuwDPMScP4lD9VA1gIa0oLL2t1zlv69hCDspg8ZKd-vgal8JcPfQKE6JpORjha0j755jGhFu_iqLoCFWZiKUFe93Uzcupf2qGqjzISfAw5juiiLh9zbAMzqN7azO7fkCy4FUAUU0xFX4pUJIvYW0TdOdYzo68khKidtOEDxg3_n1NZr")
                        .crossfade(true).build()
                ),
                contentDescription = "Welcome background",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(320.dp),
                contentScale = ContentScale.Crop
            )

            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(horizontal = 24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "Welcome to Utilitihub",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "Manage your utility accounts, pay bills, and monitor usage all in one place. Get started today!",
                    style = MaterialTheme.typography.bodyLarge,
                    textAlign = TextAlign.Center,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Column(modifier = Modifier.padding(start = 24.dp, end = 24.dp, bottom = 32.dp)) {
                Button(
                    onClick = onSignUpClicked,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp),
                    shape = RoundedCornerShape(8.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = primaryColor)
                ) {
                    Text(text = "Sign Up", fontSize = 16.sp, fontWeight = FontWeight.Bold)
                }

                Spacer(modifier = Modifier.height(16.dp))

                Button(
                    onClick = onLogInClicked,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp),
                    shape = RoundedCornerShape(8.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = primaryColor.copy(alpha = 0.2f),
                        contentColor = primaryColor
                    )
                ) {
                    Text(text = "Log In", fontSize = 16.sp, fontWeight = FontWeight.Bold)
                }

                Spacer(modifier = Modifier.height(32.dp))

                Text(
                    text = "By continuing, you agree to our Terms of Service and Privacy Policy.",
                    style = MaterialTheme.typography.bodySmall,
                    textAlign = TextAlign.Center,
                    color = Color.Gray
                )
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun WelcomeScreenPreview() {
    UtilitihubTheme {
        WelcomeScreen(onSignUpClicked = {}, onLogInClicked = {})
    }
}
