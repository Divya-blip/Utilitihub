package com.example.utilitihub

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ReceiptLong
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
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
    onNavigateToSupport: () -> Unit
) {
    Scaffold(
        topBar = { DashboardTopBar(onNavigateToSettings) },
        // --- UPDATED: Use the new reusable bottom navigation bar ---
        bottomBar = {
            AppBottomNavigationBar(
                currentRoute = "dashboard",
                onNavigateToDashboard = { /* Already here */ },
                onNavigateToBilling = onNavigateToBilling,
                onNavigateToUsage = onNavigateToUsage,
                onNavigateToNotifications = onNavigateToNotifications,
                onNavigateToSupport = onNavigateToSupport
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
            CurrentBillSection()
            Spacer(modifier = Modifier.height(32.dp))
            UsageSection()
            Spacer(modifier = Modifier.height(32.dp))
            QuickActionsSection()
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

// (DashboardTopBar, CurrentBillSection, BillCard, etc. are unchanged)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardTopBar(onSettingsClick: () -> Unit) {
    CenterAlignedTopAppBar(
        title = { Text("My Utilities", fontWeight = FontWeight.Bold) },
        navigationIcon = {
            Button(
                onClick = { /* TODO: Language switching */ },
                shape = RoundedCornerShape(50),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.surfaceVariant,
                    contentColor = MaterialTheme.colorScheme.onSurfaceVariant
                ),
                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp)
            ) {
                Text("EN", fontWeight = FontWeight.Bold, color = primaryColor)
                Text("/", fontSize = 12.sp)
                Text("BM", fontSize = 12.sp, color = Color.Gray)
            }
        },
        actions = {
            IconButton(onClick = onSettingsClick) {
                Icon(Icons.Default.Settings, contentDescription = "Settings")
            }
        }
    )
}

@Composable
fun CurrentBillSection() {
    Column {
        Text("Current Bill", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(16.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            BillCard(title = "Electricity", amount = "RM 120.50", modifier = Modifier.weight(1f))
            BillCard(title = "Water", amount = "RM 45.75", modifier = Modifier.weight(1f))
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
fun UsageSection() {
    Column {
        Text("Usage", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(16.dp))
        UsageCard(
            title = "Electricity Usage",
            usage = "120 kWh",
            icon = Icons.Default.ElectricBolt,
            color = primaryColor
        )
        Spacer(modifier = Modifier.height(16.dp))
        UsageCard(
            title = "Water Usage",
            usage = "45 m³",
            icon = Icons.Default.WaterDrop,
            color = primaryColor
        )
    }
}

@Composable
fun UsageCard(title: String, usage: String, icon: ImageVector, color: Color) {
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
                    Text("Last 30 Days", style = MaterialTheme.typography.bodySmall, color = Color.Gray)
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
fun QuickActionsSection() {
    Column {
        Text("Quick Actions", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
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
                Text("Pay Bills", fontWeight = FontWeight.Bold)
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
                Text("View Details", fontWeight = FontWeight.Bold)
            }
        }
    }
}

// --- NEW: Reusable Bottom Navigation Bar ---
/**
 * A reusable, intelligent bottom navigation bar for the main app screens.
 * It determines which item to highlight based on the current route.
 */
@Composable
fun AppBottomNavigationBar(
    currentRoute: String?,
    onNavigateToDashboard: () -> Unit,
    onNavigateToBilling: () -> Unit,
    onNavigateToUsage: () -> Unit,
    onNavigateToNotifications: () -> Unit,
    onNavigateToSupport: () -> Unit
) {
    NavigationBar {
        // Dashboard Item
        NavigationBarItem(
            selected = currentRoute == "dashboard",
            onClick = onNavigateToDashboard,
            icon = { Icon(Icons.Default.Dashboard, contentDescription = "Dashboard") },
            label = { Text("Dashboard") }
        )
        // Billing Item
        NavigationBarItem(
            selected = currentRoute == "billing",
            onClick = onNavigateToBilling,
            icon = { Icon(Icons.AutoMirrored.Filled.ReceiptLong, contentDescription = "Billing") },
            label = { Text("Billing") }
        )
        // Usage Item
        NavigationBarItem(
            selected = currentRoute == "usage",
            onClick = onNavigateToUsage,
            icon = { Icon(Icons.Default.Leaderboard, contentDescription = "Usage") },
            label = { Text("Usage") }
        )
        // Alerts/Notifications Item
        NavigationBarItem(
            selected = currentRoute == "notifications",
            onClick = onNavigateToNotifications,
            icon = { Icon(Icons.Default.Notifications, contentDescription = "Alerts") },
            label = { Text("Alerts") }
        )
        // Support Item
        NavigationBarItem(
            selected = currentRoute == "support",
            onClick = onNavigateToSupport,
            icon = { Icon(Icons.Default.SupportAgent, contentDescription = "Support") },
            label = { Text("Support") }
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
            onNavigateToSupport = {}
        )
    }
}
