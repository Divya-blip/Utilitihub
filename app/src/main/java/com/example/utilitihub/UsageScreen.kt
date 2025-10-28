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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.utilitihub.ui.theme.UtilitihubTheme
import com.example.utilitihub.ui.theme.primaryColor

// Data classes for usage data
data class UsageData(
    val totalConsumption: String,
    val averageConsumption: String,
    val peakUsageTime: String,
    val changePercentage: Int,
    val barData: List<Float>,
    val barLabels: List<String>,
    val timeframeText: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UsageScreen(
    onNavigateBack: () -> Unit,
    onNavigateToDashboard: () -> Unit,
    onNavigateToBilling: () -> Unit,
    onNavigateToNotifications: () -> Unit,
    onNavigateToSupport: () -> Unit
) {
    val context = LocalContext.current
    var currentLanguage by remember { mutableStateOf(LanguageManager.getLanguage(context)) }
    var selectedTabIndex by remember { mutableIntStateOf(0) }
    var selectedTimeframe by remember { mutableStateOf(StringResources.getString("daily", context)) }

    // Refresh UI when language changes
    LaunchedEffect(currentLanguage) {
        currentLanguage = LanguageManager.getLanguage(context)
        // Update selectedTimeframe when language changes to maintain consistency
        selectedTimeframe = StringResources.getString("daily", context)
    }

    Scaffold(
        topBar = {
            UsageTopBar(
                onNavigateBack = onNavigateBack,
                currentLanguage = currentLanguage,
                selectedTabIndex = selectedTabIndex,
                onTabSelected = { selectedTabIndex = it }
            )
        },
        bottomBar = {
            AppBottomNavigationBar(
                currentRoute = "usage",
                onNavigateToDashboard = onNavigateToDashboard,
                onNavigateToBilling = onNavigateToBilling,
                onNavigateToUsage = { /* Already here */ },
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
        ) {
            val isElectricity = selectedTabIndex == 0
            TimeframeSelector(
                currentLanguage = currentLanguage,
                selectedTimeframe = selectedTimeframe,
                onTimeframeSelected = { selectedTimeframe = it }
            )
            Spacer(modifier = Modifier.height(16.dp))
            ConsumptionChart(
                currentLanguage = currentLanguage,
                isElectricity = isElectricity,
                timeframe = selectedTimeframe
            )
            Spacer(modifier = Modifier.height(24.dp))
            UsageDetails(
                currentLanguage = currentLanguage,
                isElectricity = isElectricity,
                timeframe = selectedTimeframe
            )
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UsageTopBar(
    onNavigateBack: () -> Unit,
    currentLanguage: String,
    selectedTabIndex: Int,
    onTabSelected: (Int) -> Unit
) {
    val tabs = listOf(
        StringResources.getString("electricity", currentLanguage),
        StringResources.getString("water", currentLanguage)
    )

    Column {
        TopAppBar(
            title = {
                Text(
                    StringResources.getString("usage", currentLanguage),
                    fontWeight = FontWeight.Bold
                )
            },
            navigationIcon = {
                IconButton(onClick = onNavigateBack) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                }
            },
            colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent)
        )
        TabRow(selectedTabIndex = selectedTabIndex) {
            tabs.forEachIndexed { index, title ->
                Tab(
                    selected = selectedTabIndex == index,
                    onClick = { onTabSelected(index) },
                    text = { Text(title, fontWeight = FontWeight.Bold) }
                )
            }
        }
    }
}

@Composable
fun TimeframeSelector(
    currentLanguage: String,
    selectedTimeframe: String,
    onTimeframeSelected: (String) -> Unit
) {
    val timeframes = listOf(
        StringResources.getString("daily", currentLanguage),
        StringResources.getString("weekly", currentLanguage),
        StringResources.getString("monthly", currentLanguage)
    )

    SegmentedButton(
        items = timeframes,
        selectedItem = selectedTimeframe,
        onItemSelection = onTimeframeSelected,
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
fun ConsumptionChart(
    currentLanguage: String,
    isElectricity: Boolean,
    timeframe: String
) {
    // Get usage data based on utility type and timeframe
    val usageData = getUsageDataByTimeframe(isElectricity, timeframe, currentLanguage)

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(24.dp)) {
            Text(
                if (isElectricity)
                    StringResources.getString("electricity_consumption", currentLanguage)
                else
                    StringResources.getString("water_consumption", currentLanguage),
                style = MaterialTheme.typography.titleMedium
            )
            Text(
                usageData.totalConsumption,
                style = MaterialTheme.typography.displaySmall,
                fontWeight = FontWeight.Bold
            )
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    usageData.timeframeText,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(Modifier.width(8.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    val changeColor = if (usageData.changePercentage >= 0) Color(0xFF22c55e) else Color(0xFFef4444)
                    val icon = if (usageData.changePercentage >= 0) Icons.Default.ArrowUpward else Icons.Default.ArrowDownward
                    Icon(
                        icon,
                        contentDescription = if (usageData.changePercentage >= 0) "Increase" else "Decrease",
                        modifier = Modifier.size(16.dp),
                        tint = changeColor
                    )
                    Text(
                        "${if (usageData.changePercentage >= 0) "+" else ""}${usageData.changePercentage}%",
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.Bold,
                        color = changeColor
                    )
                }
            }
            Spacer(Modifier.height(24.dp))
            BarChart(barData = usageData.barData, barLabels = usageData.barLabels)
        }
    }
}

@Composable
fun BarChart(barData: List<Float>, barLabels: List<String>) {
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
                    barLabels[index],
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
fun UsageDetails(
    currentLanguage: String,
    isElectricity: Boolean,
    timeframe: String
) {
    val usageData = getUsageDataByTimeframe(isElectricity, timeframe, currentLanguage)

    Column(modifier = Modifier.padding(horizontal = 16.dp)) {
        Text(
            getUsageDetailsTitle(timeframe, currentLanguage),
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
                UsageDetailRow(
                    StringResources.getString("total_consumption", currentLanguage),
                    usageData.totalConsumption
                )
                HorizontalDivider()
                UsageDetailRow(
                    StringResources.getString("average_consumption", currentLanguage),
                    usageData.averageConsumption
                )
                HorizontalDivider()
                UsageDetailRow(
                    StringResources.getString("peak_usage_time", currentLanguage),
                    usageData.peakUsageTime
                )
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

// Helper function to get usage details title based on timeframe
private fun getUsageDetailsTitle(timeframe: String, currentLanguage: String): String {
    return when (timeframe) {
        StringResources.getString("daily", currentLanguage) ->
            StringResources.getString("daily_usage_details", currentLanguage)
        StringResources.getString("weekly", currentLanguage) ->
            StringResources.getString("weekly_usage_details", currentLanguage)
        StringResources.getString("monthly", currentLanguage) ->
            StringResources.getString("monthly_usage_details", currentLanguage)
        else -> StringResources.getString("daily_usage_details", currentLanguage)
    }
}

// Function to get dummy usage data for different timeframes
private fun getUsageDataByTimeframe(
    isElectricity: Boolean,
    timeframe: String,
    currentLanguage: String
): UsageData {
    val dailyText = StringResources.getString("daily", currentLanguage)
    val weeklyText = StringResources.getString("weekly", currentLanguage)
    val monthlyText = StringResources.getString("monthly", currentLanguage)

    return when (timeframe) {
        dailyText -> {
            if (isElectricity) {
                // Electricity - Daily
                UsageData(
                    totalConsumption = "120 kWh",
                    averageConsumption = "10 kWh",
                    peakUsageTime = "6 PM - 8 PM",
                    changePercentage = 10,
                    barData = listOf(0.2f, 1.0f, 1.0f, 0.6f, 0.6f),
                    barLabels = listOf("12AM", "6AM", "12PM", "6PM", "12AM"),
                    timeframeText = StringResources.getString("today", currentLanguage)
                )
            } else {
                // Water - Daily
                UsageData(
                    totalConsumption = "50 gallons",
                    averageConsumption = "4.2 gallons",
                    peakUsageTime = "7 AM - 9 AM",
                    changePercentage = 5,
                    barData = listOf(0.1f, 0.3f, 1.0f, 0.8f, 0.2f),
                    barLabels = listOf("12AM", "6AM", "12PM", "6PM", "12AM"),
                    timeframeText = StringResources.getString("today", currentLanguage)
                )
            }
        }
        weeklyText -> {
            if (isElectricity) {
                // Electricity - Weekly
                UsageData(
                    totalConsumption = "840 kWh",
                    averageConsumption = "120 kWh",
                    peakUsageTime = "Weekdays 6 PM - 8 PM",
                    changePercentage = 5,
                    barData = listOf(0.8f, 0.9f, 1.0f, 0.95f, 0.85f, 0.7f, 0.6f),
                    barLabels = listOf("Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun"),
                    timeframeText = StringResources.getString("this_week", currentLanguage)
                )
            } else {
                // Water - Weekly
                UsageData(
                    totalConsumption = "350 gallons",
                    averageConsumption = "50 gallons",
                    peakUsageTime = "Weekends",
                    changePercentage = 3,
                    barData = listOf(0.7f, 0.8f, 0.9f, 0.85f, 0.8f, 1.0f, 0.95f),
                    barLabels = listOf("Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun"),
                    timeframeText = StringResources.getString("this_week", currentLanguage)
                )
            }
        }
        monthlyText -> {
            if (isElectricity) {
                // Electricity - Monthly
                UsageData(
                    totalConsumption = "3,600 kWh",
                    averageConsumption = "900 kWh",
                    peakUsageTime = "First Week",
                    changePercentage = -2,
                    barData = listOf(0.9f, 1.0f, 0.8f, 0.7f),
                    barLabels = listOf("Week1", "Week2", "Week3", "Week4"),
                    timeframeText = StringResources.getString("this_month", currentLanguage)
                )
            } else {
                // Water - Monthly
                UsageData(
                    totalConsumption = "1,500 gallons",
                    averageConsumption = "375 gallons",
                    peakUsageTime = "Third Week",
                    changePercentage = -1,
                    barData = listOf(0.8f, 0.9f, 1.0f, 0.85f),
                    barLabels = listOf("Week1", "Week2", "Week3", "Week4"),
                    timeframeText = StringResources.getString("this_month", currentLanguage)
                )
            }
        }
        else -> {
            // Default to daily
            getUsageDataByTimeframe(isElectricity, dailyText, currentLanguage)
        }
    }
}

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