package com.example.utilitihub

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.utilitihub.ui.theme.UtilitihubTheme
import com.example.utilitihub.ui.theme.primaryColor

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UsageScreen(
    onNavigateBack: () -> Unit,
    onNavigateToDashboard: () -> Unit,
    onNavigateToBilling: () -> Unit,
    onNavigateToNotifications: () -> Unit,
    onNavigateToSupport: () -> Unit
) {
    Scaffold(
        topBar = { UsageTopBar(onNavigateBack) },
        // --- UPDATED: Use the new reusable bottom navigation bar ---
        bottomBar = {
            AppBottomNavigationBar(
                currentRoute = "usage",
                onNavigateToDashboard = onNavigateToDashboard,
                onNavigateToBilling = onNavigateToBilling,
                onNavigateToUsage = { /* Already here */ },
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
        ) {
            TimeframeSelector()
            Spacer(modifier = Modifier.height(16.dp))
            ConsumptionChart()
            Spacer(modifier = Modifier.height(24.dp))
            UsageDetails()
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

// (UsageTopBar, TimeframeSelector, etc. composables remain the same)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UsageTopBar(onBackClick: () -> Unit) {
    var selectedTabIndex by remember { mutableIntStateOf(0) }
    val tabs = listOf("Electricity", "Water")

    Column {
        TopAppBar(
            title = { Text("Usage", fontWeight = FontWeight.Bold) },
            navigationIcon = {
                IconButton(onClick = onBackClick) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                }
            },
            colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent)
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
fun TimeframeSelector() {
    val timeframes = listOf("Daily", "Weekly", "Monthly")
    var selectedTimeframe by remember { mutableStateOf("Daily") }

    SegmentedButton(
        items = timeframes,
        selectedItem = selectedTimeframe,
        onItemSelection = { selectedTimeframe = it },
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
    )
}

@Composable
fun SegmentedButton(
    items: List<String>,
    selectedItem: String,
    onItemSelection: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer),
        elevation = CardDefaults.cardElevation(0.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(4.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            items.forEach { item ->
                val isSelected = item == selectedItem
                TextButton(
                    onClick = { onItemSelection(item) },
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(8.dp)),
                    shape = RoundedCornerShape(8.dp),
                    colors = ButtonDefaults.textButtonColors(
                        containerColor = if (isSelected) MaterialTheme.colorScheme.surface else Color.Transparent,
                        contentColor = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                ) {
                    Text(item, fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal)
                }
            }
        }
    }
}

@Composable
fun ConsumptionChart() {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(24.dp)) {
            Text("Electricity Consumption", style = MaterialTheme.typography.titleMedium)
            Text(
                "120 kWh",
                style = MaterialTheme.typography.displaySmall,
                fontWeight = FontWeight.Bold
            )
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    "Today",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(Modifier.width(8.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    val successColor = Color(0xFF22c55e)
                    Icon(
                        Icons.Default.ArrowUpward,
                        contentDescription = "Increase",
                        modifier = Modifier.size(16.dp),
                        tint = successColor
                    )
                    Text(
                        "10%",
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.Bold,
                        color = successColor
                    )
                }
            }
            Spacer(Modifier.height(24.dp))
            BarChart()
        }
    }
}

@Composable
fun BarChart() {
    val barData = listOf(0.2f, 1.0f, 1.0f, 0.6f, 0.6f)
    val labels = listOf("12AM", "6AM", "12PM", "6PM", "12AM")

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(150.dp),
        verticalAlignment = Alignment.Bottom,
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        barData.forEachIndexed { index, height ->
            Column(
                modifier = Modifier.weight(1f),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                        .fillMaxHeight(height)
                        .clip(RoundedCornerShape(topStart = 6.dp, topEnd = 6.dp))
                        .background(primaryColor.copy(alpha = (height * 0.8f + 0.2f)))
                )
                Text(
                    labels[index],
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
fun UsageDetails() {
    Column(modifier = Modifier.padding(horizontal = 16.dp)) {
        Text(
            "Daily Usage Details",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold
        )
        Spacer(Modifier.height(12.dp))
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                UsageDetailRow("Total Consumption", "120 kWh")
                HorizontalDivider()
                UsageDetailRow("Average Consumption", "10 kWh")
                HorizontalDivider()
                UsageDetailRow("Peak Usage Time", "6 PM - 8 PM")
            }
        }
    }
}

@Composable
fun UsageDetailRow(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            label,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(value, style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.SemiBold)
    }
}

// --- DELETED: The old UsageBottomNav is no longer needed ---

@Preview(showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_NO)
@Composable
fun UsageScreenPreview() {
    UtilitihubTheme {
        UsageScreen(
            onNavigateBack = {},
            onNavigateToDashboard = {},
            onNavigateToBilling = {},
            onNavigateToNotifications = {},
            onNavigateToSupport = {}
        )
    }
}
