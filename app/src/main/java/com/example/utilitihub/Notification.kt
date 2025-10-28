package com.example.utilitihub

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.utilitihub.ui.theme.UtilitihubTheme
import com.example.utilitihub.ui.theme.primaryColor

// (Notification data class and notifications list are unchanged)
data class Notification(
    val title: String,
    val subtitle: String,
    val timestamp: String,
    val icon: ImageVector,
    val isOverdue: Boolean = false
)

private val notifications = listOf(
    Notification("Power outage", "Scheduled maintenance", "9:41 AM", Icons.Default.ElectricBolt),
    Notification("Electricity bill", "Due in 3 days", "Yesterday", Icons.AutoMirrored.Filled.ReceiptLong),
    Notification("Water supply disruption", "Burst pipe", "3d ago", Icons.Default.WaterDrop),
    Notification("Water bill", "Overdue by 1 week", "Overdue", Icons.AutoMirrored.Filled.ReceiptLong, isOverdue = true),
    Notification("Power outage", "Unplanned outage", "4d ago", Icons.Default.ElectricBolt)
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NotificationsScreen(
    onNavigateBack: () -> Unit,
    onNavigateToDashboard: () -> Unit,
    onNavigateToBilling: () -> Unit,
    onNavigateToUsage: () -> Unit,
    onNavigateToSupport: () -> Unit
) {
    val context = LocalContext.current
    var currentLanguage by remember { mutableStateOf(LanguageManager.getLanguage(context)) }

    // Refresh UI when language changes
    LaunchedEffect(currentLanguage) {
        currentLanguage = LanguageManager.getLanguage(context)
    }

    Scaffold(
        topBar = { NotificationsTopBar(onNavigateBack, currentLanguage) },
        bottomBar = {
            AppBottomNavigationBar(
                currentRoute = "notifications",
                onNavigateToDashboard = onNavigateToDashboard,
                onNavigateToBilling = onNavigateToBilling,
                onNavigateToUsage = onNavigateToUsage,
                onNavigateToNotifications = { /* Already here */ },
                onNavigateToSupport = onNavigateToSupport,
                currentLanguage = currentLanguage
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            items(notifications) { notification ->
                NotificationItem(notification = notification)
                HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.2f))
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NotificationsTopBar(onBackClick: () -> Unit, currentLanguage: String) {
    var selectedTabIndex by remember { mutableIntStateOf(0) }
    val tabs = listOf(
        StringResources.getString("all", currentLanguage),
        StringResources.getString("unread", currentLanguage),
        StringResources.getString("alerts_tab", currentLanguage)
    )

    Column {
        TopAppBar(
            title = {
                Text(
                    StringResources.getString("alerts", currentLanguage),
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center
                )
            },
            navigationIcon = {
                IconButton(onClick = onBackClick) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                }
            },
            actions = { Spacer(Modifier.width(48.dp)) },
            colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.surface)
        )
        TabRow(selectedTabIndex = selectedTabIndex) {
            tabs.forEachIndexed { index, title ->
                Tab(
                    selected = selectedTabIndex == index,
                    onClick = { selectedTabIndex = index },
                    text = { Text(title, fontWeight = FontWeight.Bold) }
                )
            }
        }
    }
}

@Composable
fun NotificationItem(notification: Notification) {
    val backgroundColor = if (notification.isOverdue) {
        MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.5f)
    } else {
        Color.Transparent
    }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(backgroundColor)
            .clickable { }
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Box(
            modifier = Modifier
                .size(48.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(primaryColor.copy(alpha = 0.1f)),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = notification.icon,
                contentDescription = notification.title,
                tint = primaryColor,
                modifier = Modifier.size(24.dp)
            )
        }
        Column(modifier = Modifier.weight(1f)) {
            Text(notification.title, fontWeight = FontWeight.SemiBold)
            Text(notification.subtitle, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        Text(
            text = notification.timestamp,
            style = MaterialTheme.typography.bodySmall,
            fontWeight = if (notification.isOverdue) FontWeight.Bold else FontWeight.Normal,
            color = if (notification.isOverdue) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Preview(showBackground = true)
@Composable
fun NotificationsScreenPreview() {
    UtilitihubTheme {
        NotificationsScreen(
            onNavigateBack = {},
            onNavigateToDashboard = {},
            onNavigateToBilling = {},
            onNavigateToUsage = {},
            onNavigateToSupport = {}
        )
    }
}