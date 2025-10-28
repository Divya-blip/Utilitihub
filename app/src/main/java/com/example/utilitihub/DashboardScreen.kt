package com.example.utilitihub

import android.content.Context
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ReceiptLong
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.utilitihub.ui.theme.UtilitihubTheme
import com.example.utilitihub.ui.theme.primaryColor
import kotlin.random.Random

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(
    onNavigateToSettings: () -> Unit,
    onNavigateToBilling: () -> Unit,
    onNavigateToUsage: () -> Unit,
    onNavigateToNotifications: () -> Unit,
    onNavigateToSupport: () -> Unit,
    onLogout: () -> Unit,
    userEmail: String,
    userName: String
) {
    val context = LocalContext.current
    var currentLanguage by remember { mutableStateOf(LanguageManager.getLanguage(context)) }

    // Refresh UI when language changes
    LaunchedEffect(currentLanguage) {
        currentLanguage = LanguageManager.getLanguage(context)
    }

    Scaffold(
        topBar = {
            DashboardTopBar(
                onSettingsClick = onNavigateToSettings,
                onLogout = onLogout,
                userName = userName,
                currentLanguage = currentLanguage,
                onLanguageChanged = {
                    currentLanguage = LanguageManager.getLanguage(context)
                }
            )
        },
        bottomBar = {
            AppBottomNavigationBar(
                currentRoute = "dashboard",
                onNavigateToDashboard = { /* Already here */ },
                onNavigateToBilling = onNavigateToBilling,
                onNavigateToUsage = onNavigateToUsage,
                onNavigateToNotifications = onNavigateToNotifications,
                onNavigateToSupport = onNavigateToSupport,
                currentLanguage = currentLanguage
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp)
        ) {
            Spacer(modifier = Modifier.height(16.dp))

            // Welcome Message with User Info
            WelcomeUserSection(
                userName = userName,
                userEmail = userEmail,
                currentLanguage = currentLanguage
            )
            Spacer(modifier = Modifier.height(24.dp))

            CurrentBillSection(currentLanguage = currentLanguage)
            Spacer(modifier = Modifier.height(32.dp))
            UsageSection(currentLanguage = currentLanguage)
            Spacer(modifier = Modifier.height(32.dp))
            QuickActionsSection(currentLanguage = currentLanguage)
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
fun WelcomeUserSection(userName: String, userEmail: String, currentLanguage: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        colors = CardDefaults.cardColors(
            containerColor = primaryColor.copy(alpha = 0.1f)
        )
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(primaryColor),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = userName.take(2).uppercase(),
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text(
                    text = "${StringResources.getString("welcome_back", currentLanguage)}, $userName!",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = userEmail,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardTopBar(
    onSettingsClick: () -> Unit,
    onLogout: () -> Unit,
    userName: String,
    currentLanguage: String,
    onLanguageChanged: () -> Unit
) {
    val context = LocalContext.current
    var showLogoutDialog by remember { mutableStateOf(false) }
    var showLanguageDialog by remember { mutableStateOf(false) }

    CenterAlignedTopAppBar(
        title = {
            Text(
                StringResources.getString("my_utilities", currentLanguage),
                fontWeight = FontWeight.Bold
            )
        },
        navigationIcon = {
            // Language switcher button
            Button(
                onClick = { showLanguageDialog = true },
                shape = RoundedCornerShape(50),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.surfaceVariant,
                    contentColor = MaterialTheme.colorScheme.onSurfaceVariant
                ),
                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp)
            ) {
                Text("EN",
                    fontWeight = FontWeight.Bold,
                    color = if (currentLanguage == LanguageManager.ENGLISH) primaryColor else Color.Gray
                )
                Text("/", fontSize = 12.sp)
                Text("BM",
                    fontSize = 12.sp,
                    color = if (currentLanguage == LanguageManager.MALAY) primaryColor else Color.Gray
                )
            }
        },
        actions = {
            IconButton(onClick = { showLogoutDialog = true }) {
                Icon(Icons.Default.Logout, contentDescription = "Logout")
            }
            IconButton(onClick = onSettingsClick) {
                Icon(Icons.Default.Settings, contentDescription = "Settings")
            }
        }
    )

    // Logout Confirmation Dialog
    if (showLogoutDialog) {
        AlertDialog(
            onDismissRequest = { showLogoutDialog = false },
            title = { Text(StringResources.getString("logout", currentLanguage)) },
            text = { Text("Are you sure you want to logout?") },
            confirmButton = {
                TextButton(
                    onClick = {
                        showLogoutDialog = false
                        onLogout()
                    }
                ) {
                    Text(
                        StringResources.getString("logout", currentLanguage),
                        color = MaterialTheme.colorScheme.error
                    )
                }
            },
            dismissButton = {
                TextButton(onClick = { showLogoutDialog = false }) {
                    Text(StringResources.getString("cancel", currentLanguage))
                }
            }
        )
    }

    // Language Selection Dialog
    if (showLanguageDialog) {
        AlertDialog(
            onDismissRequest = { showLanguageDialog = false },
            title = { Text("Select Language / Pilih Bahasa") },
            text = {
                Column {
                    Text("Choose your preferred language")
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("Pilih bahasa pilihan anda",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            },
            confirmButton = {
                Column {
                    Button(
                        onClick = {
                            LanguageManager.setLanguage(context, LanguageManager.ENGLISH)
                            onLanguageChanged()
                            showLanguageDialog = false
                        },
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (currentLanguage == LanguageManager.ENGLISH) primaryColor else MaterialTheme.colorScheme.surfaceVariant
                        )
                    ) {
                        Text("English")
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Button(
                        onClick = {
                            LanguageManager.setLanguage(context, LanguageManager.MALAY)
                            onLanguageChanged()
                            showLanguageDialog = false
                        },
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (currentLanguage == LanguageManager.MALAY) primaryColor else MaterialTheme.colorScheme.surfaceVariant
                        )
                    ) {
                        Text("Bahasa Malaysia")
                    }
                }
            },
            dismissButton = {
                TextButton(onClick = { showLanguageDialog = false }) {
                    Text(StringResources.getString("cancel", currentLanguage))
                }
            }
        )
    }
}

@Composable
fun CurrentBillSection(currentLanguage: String) {
    Column {
        Text(
            StringResources.getString("current_bill", currentLanguage),
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(16.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            BillCard(
                title = StringResources.getString("electricity", currentLanguage),
                amount = "RM 120.50",
                modifier = Modifier.weight(1f)
            )
            BillCard(
                title = StringResources.getString("water", currentLanguage),
                amount = "RM 45.75",
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
fun BillCard(title: String, amount: String, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(title, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Text(amount, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
fun UsageSection(currentLanguage: String) {
    Column {
        Text(
            StringResources.getString("usage", currentLanguage),
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(16.dp))
        UsageCard(
            title = StringResources.getString("electricity_usage", currentLanguage),
            usage = "120 kWh",
            icon = Icons.Default.ElectricBolt,
            color = primaryColor,
            currentLanguage = currentLanguage
        )
        Spacer(modifier = Modifier.height(16.dp))
        UsageCard(
            title = StringResources.getString("water_usage", currentLanguage),
            usage = "45 m³",
            icon = Icons.Default.WaterDrop,
            color = primaryColor,
            currentLanguage = currentLanguage
        )
    }
}

@Composable
fun UsageCard(title: String, usage: String, icon: ImageVector, color: Color, currentLanguage: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Column {
                    Text(title, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Text(usage, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
                    Text(
                        StringResources.getString("last_30_days", currentLanguage),
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.Gray
                    )
                }
                Icon(icon, contentDescription = title, tint = color, modifier = Modifier.size(32.dp))
            }
            Spacer(modifier = Modifier.height(16.dp))
            BarChartPlaceholder()
        }
    }
}

@Composable
fun BarChartPlaceholder() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(140.dp),
        verticalAlignment = Alignment.Bottom,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        repeat(7) {
            val height = Random.nextFloat() * 0.8f + 0.2f
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight(height)
                    .clip(RoundedCornerShape(topStart = 4.dp, topEnd = 4.dp))
                    .background(primaryColor.copy(alpha = 0.2f))
            )
        }
    }
}

@Composable
fun QuickActionsSection(currentLanguage: String) {
    Column {
        Text(
            StringResources.getString("quick_actions", currentLanguage),
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(16.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            Button(
                onClick = { /*TODO*/ },
                modifier = Modifier
                    .weight(1f)
                    .height(50.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = primaryColor)
            ) {
                Text(
                    StringResources.getString("pay_bills", currentLanguage),
                    fontWeight = FontWeight.Bold
                )
            }
            Button(
                onClick = { /*TODO*/ },
                modifier = Modifier
                    .weight(1f)
                    .height(50.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = primaryColor.copy(alpha = 0.1f),
                    contentColor = primaryColor
                )
            ) {
                Text(
                    StringResources.getString("view_details", currentLanguage),
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
fun AppBottomNavigationBar(
    currentRoute: String?,
    onNavigateToDashboard: () -> Unit,
    onNavigateToBilling: () -> Unit,
    onNavigateToUsage: () -> Unit,
    onNavigateToNotifications: () -> Unit,
    onNavigateToSupport: () -> Unit,
    currentLanguage: String
) {
    NavigationBar {
        NavigationBarItem(
            selected = currentRoute == "dashboard",
            onClick = onNavigateToDashboard,
            icon = { Icon(Icons.Default.Dashboard, contentDescription = "Dashboard") },
            label = { Text(StringResources.getString("dashboard", currentLanguage)) }
        )
        NavigationBarItem(
            selected = currentRoute == "billing",
            onClick = onNavigateToBilling,
            icon = { Icon(Icons.AutoMirrored.Filled.ReceiptLong, contentDescription = "Billing") },
            label = { Text(StringResources.getString("billing", currentLanguage)) }
        )
        NavigationBarItem(
            selected = currentRoute == "usage",
            onClick = onNavigateToUsage,
            icon = { Icon(Icons.Default.Leaderboard, contentDescription = "Usage") },
            label = { Text(StringResources.getString("usage", currentLanguage)) }
        )
        NavigationBarItem(
            selected = currentRoute == "notifications",
            onClick = onNavigateToNotifications,
            icon = { Icon(Icons.Default.Notifications, contentDescription = "Alerts") },
            label = { Text(StringResources.getString("alerts", currentLanguage)) }
        )
        NavigationBarItem(
            selected = currentRoute == "support",
            onClick = onNavigateToSupport,
            icon = { Icon(Icons.Default.SupportAgent, contentDescription = "Support") },
            label = { Text(StringResources.getString("support", currentLanguage)) }
        )
    }
}

@Preview(showBackground = true)
@Composable
fun DashboardScreenPreview() {
    UtilitihubTheme {
        DashboardScreen(
            onNavigateToSettings = {},
            onNavigateToBilling = {},
            onNavigateToUsage = {},
            onNavigateToNotifications = {},
            onNavigateToSupport = {},
            onLogout = {},
            userEmail = "user@example.com",
            userName = "John Doe"
        )
    }
}