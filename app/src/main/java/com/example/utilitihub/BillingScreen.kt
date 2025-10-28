package com.example.utilitihub

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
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
import java.text.SimpleDateFormat
import java.util.*

// Bill data class
data class Bill(
    val accountNumber: String,
    val type: String,
    val amount: String,
    val icon: ImageVector,
    val isSelected: Boolean = false
)

// Bill History data class
data class BillHistory(
    val id: String,
    val accountNumber: String,
    val type: String,
    val amount: String,
    val date: Date,
    val status: String, // "Paid", "Pending", "Failed"
    val paymentMethod: String,
    val icon: ImageVector
)

// Generate dummy bill history data
private fun generateBillHistory(): List<BillHistory> {
    val dateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
    return listOf(
        BillHistory(
            id = "1",
            accountNumber = "ACC-1234567890",
            type = "Electricity",
            amount = "MYR 120.50",
            date = dateFormat.parse("2024-01-15")!!,
            status = "Paid",
            paymentMethod = "Credit Card",
            icon = Icons.Default.ElectricBolt
        ),
        BillHistory(
            id = "2",
            accountNumber = "ACC-0987654321",
            type = "Water",
            amount = "MYR 45.75",
            date = dateFormat.parse("2024-01-14")!!,
            status = "Paid",
            paymentMethod = "Online Banking",
            icon = Icons.Default.WaterDrop
        ),
        BillHistory(
            id = "3",
            accountNumber = "ACC-555-456-789",
            type = "Internet",
            amount = "MYR 159.00",
            date = dateFormat.parse("2024-01-10")!!,
            status = "Paid",
            paymentMethod = "Digital Wallet",
            icon = Icons.Default.Wifi
        ),
        BillHistory(
            id = "4",
            accountNumber = "ACC-1122334455",
            type = "Natural Gas",
            amount = "MYR 88.20",
            date = dateFormat.parse("2024-01-08")!!,
            status = "Paid",
            paymentMethod = "Credit Card",
            icon = Icons.Default.LocalFireDepartment
        ),
        BillHistory(
            id = "5",
            accountNumber = "ACC-1234567890",
            type = "Electricity",
            amount = "MYR 115.30",
            date = dateFormat.parse("2023-12-15")!!,
            status = "Paid",
            paymentMethod = "Online Banking",
            icon = Icons.Default.ElectricBolt
        ),
        BillHistory(
            id = "6",
            accountNumber = "ACC-0987654321",
            type = "Water",
            amount = "MYR 42.50",
            date = dateFormat.parse("2023-12-14")!!,
            status = "Paid",
            paymentMethod = "Credit Card",
            icon = Icons.Default.WaterDrop
        ),
        BillHistory(
            id = "7",
            accountNumber = "ACC-555-456-789",
            type = "Internet",
            amount = "MYR 159.00",
            date = dateFormat.parse("2023-12-10")!!,
            status = "Paid",
            paymentMethod = "Digital Wallet",
            icon = Icons.Default.Wifi
        ),
        BillHistory(
            id = "8",
            accountNumber = "ACC-1122334455",
            type = "Natural Gas",
            amount = "MYR 92.80",
            date = dateFormat.parse("2023-12-08")!!,
            status = "Failed",
            paymentMethod = "Credit Card",
            icon = Icons.Default.LocalFireDepartment
        ),
        BillHistory(
            id = "9",
            accountNumber = "ACC-1234567890",
            type = "Electricity",
            amount = "MYR 135.75",
            date = dateFormat.parse("2023-11-15")!!,
            status = "Paid",
            paymentMethod = "Online Banking",
            icon = Icons.Default.ElectricBolt
        ),
        BillHistory(
            id = "10",
            accountNumber = "ACC-0987654321",
            type = "Water",
            amount = "MYR 48.90",
            date = dateFormat.parse("2023-11-14")!!,
            status = "Paid",
            paymentMethod = "Credit Card",
            icon = Icons.Default.WaterDrop
        )
    ).sortedByDescending { it.date }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BillingScreen(
    onNavigateBack: () -> Unit,
    onNavigateToDashboard: () -> Unit,
    onNavigateToUsage: () -> Unit,
    onNavigateToNotifications: () -> Unit,
    onNavigateToSupport: () -> Unit,
    onNavigateToPaymentMethod: (List<Bill>) -> Unit
) {
    val context = LocalContext.current
    var currentLanguage by remember { mutableStateOf(LanguageManager.getLanguage(context)) }
    var selectedTabIndex by remember { mutableIntStateOf(0) }

    // State for selected bills
    var bills by remember {
        mutableStateOf(
            listOf(
                Bill("ACC-1234567890", "Electricity", "MYR 120.50", Icons.Default.ElectricBolt),
                Bill("ACC-0987654321", "Water", "MYR 45.75", Icons.Default.WaterDrop),
                Bill("ACC-555-456-789", "Internet", "MYR 159.00", Icons.Default.Wifi),
                Bill("ACC-1122334455", "Natural Gas", "MYR 88.20", Icons.Default.LocalFireDepartment)
            )
        )
    }

    // Bill history data
    val billHistory = remember { generateBillHistory() }

    // Refresh UI when language changes
    LaunchedEffect(currentLanguage) {
        currentLanguage = LanguageManager.getLanguage(context)
    }

    Scaffold(
        topBar = {
            BillingTopBar(
                onNavigateBack = onNavigateBack,
                currentLanguage = currentLanguage,
                selectedTabIndex = selectedTabIndex,
                onTabSelected = { selectedTabIndex = it }
            )
        },
        bottomBar = {
            AppBottomNavigationBar(
                currentRoute = "billing",
                onNavigateToDashboard = onNavigateToDashboard,
                onNavigateToBilling = { /* Already here */ },
                onNavigateToUsage = onNavigateToUsage,
                onNavigateToNotifications = onNavigateToNotifications,
                onNavigateToSupport = onNavigateToSupport,
                currentLanguage = currentLanguage
            )
        },
        floatingActionButton = {
            if (selectedTabIndex == 0) { // Only show FAB for Current tab
                val selectedBills = bills.filter { it.isSelected }
                if (selectedBills.isNotEmpty()) {
                    ExtendedFloatingActionButton(
                        onClick = { onNavigateToPaymentMethod(selectedBills) },
                        icon = { Icon(Icons.Default.Payment, "Pay Selected Bills") },
                        text = {
                            Text(
                                "Pay ${selectedBills.size} Bill${if (selectedBills.size > 1) "s" else ""}"
                            )
                        },
                        modifier = Modifier.padding(16.dp)
                    )
                }
            }
        }
    ) { paddingValues ->
        when (selectedTabIndex) {
            0 -> CurrentBillsTab(
                bills = bills,
                onBillsUpdated = { updatedBills -> bills = updatedBills }
            )
            1 -> BillHistoryTab(
                billHistory = billHistory
            )
        }
    }
}

@Composable
fun CurrentBillsTab(
    bills: List<Bill>,
    onBillsUpdated: (List<Bill>) -> Unit
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text(
                text = "Select bills to pay:",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.padding(bottom = 8.dp)
            )
        }

        items(bills) { bill ->
            BillSelectionCard(
                bill = bill,
                onBillSelected = { selected ->
                    val updatedBills = bills.map {
                        if (it.accountNumber == bill.accountNumber) {
                            it.copy(isSelected = selected)
                        } else {
                            it
                        }
                    }
                    onBillsUpdated(updatedBills)
                }
            )
        }

        item {
            val selectedCount = bills.count { it.isSelected }
            val totalAmount = bills
                .filter { it.isSelected }
                .sumOf { it.amount.removePrefix("MYR ").toDouble() }

            if (selectedCount > 0) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = primaryColor.copy(alpha = 0.1f))
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(
                                "$selectedCount bill${if (selectedCount > 1) "s" else ""} selected",
                                style = MaterialTheme.typography.bodyMedium,
                                fontWeight = FontWeight.SemiBold
                            )
                            Text(
                                "Total: MYR ${"%.2f".format(totalAmount)}",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = primaryColor
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun BillHistoryTab(
    billHistory: List<BillHistory>
) {
    val dateFormat = remember { SimpleDateFormat("MMM dd, yyyy", Locale.getDefault()) }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        item {
            Text(
                text = "Payment History",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 16.dp)
            )
        }

        if (billHistory.isEmpty()) {
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "No payment history found",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        } else {
            items(billHistory) { history ->
                BillHistoryCard(
                    billHistory = history,
                    dateFormat = dateFormat
                )
            }
        }
    }
}

@Composable
fun BillHistoryCard(
    billHistory: BillHistory,
    dateFormat: SimpleDateFormat
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            // Header row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    // Fixed: Added .clip() before .background()
                    Box(
                        modifier = Modifier
                            .clip(CircleShape)
                            .background(primaryColor.copy(alpha = 0.1f))
                            .padding(8.dp)
                    ) {
                        Icon(
                            imageVector = billHistory.icon,
                            contentDescription = billHistory.type,
                            tint = primaryColor
                        )
                    }
                    Spacer(Modifier.width(12.dp))
                    Column {
                        Text(
                            text = billHistory.type,
                            style = MaterialTheme.typography.bodyLarge,
                            fontWeight = FontWeight.SemiBold
                        )
                        Text(
                            text = billHistory.accountNumber,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
                Text(
                    text = billHistory.amount,
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(Modifier.height(12.dp))

            // Details row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = dateFormat.format(billHistory.date),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        text = billHistory.paymentMethod,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                // Status chip
                val statusColor = when (billHistory.status) {
                    "Paid" -> Color(0xFF22c55e)
                    "Pending" -> Color(0xFFeab308)
                    "Failed" -> Color(0xFFef4444)
                    else -> MaterialTheme.colorScheme.onSurfaceVariant
                }
                val statusBackground = statusColor.copy(alpha = 0.1f)

                // Fixed: Added .clip() before .background()
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(16.dp))
                        .background(statusBackground)
                        .padding(horizontal = 12.dp, vertical = 6.dp)
                ) {
                    Text(
                        text = billHistory.status,
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Medium,
                        color = statusColor
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BillingTopBar(
    onNavigateBack: () -> Unit,
    currentLanguage: String,
    selectedTabIndex: Int,
    onTabSelected: (Int) -> Unit
) {
    val tabs = listOf(
        StringResources.getString("current", currentLanguage),
        StringResources.getString("history", currentLanguage)
    )

    TopAppBar(
        title = {
            Text(
                StringResources.getString("billing", currentLanguage),
                fontWeight = FontWeight.Bold
            )
        },
        navigationIcon = {
            IconButton(onClick = onNavigateBack) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
            }
        },
        actions = {
            TabRow(
                selectedTabIndex = selectedTabIndex,
                modifier = Modifier.width(200.dp),
                containerColor = Color.Transparent,
                divider = {}
            ) {
                tabs.forEachIndexed { index, title ->
                    Tab(
                        selected = selectedTabIndex == index,
                        onClick = { onTabSelected(index) },
                        text = {
                            Text(
                                title,
                                fontWeight = FontWeight.Bold,
                                fontSize = 14.sp,
                                maxLines = 1
                            )
                        }
                    )
                }
            }
        }
    )
}

@Composable
fun BillSelectionCard(
    bill: Bill,
    onBillSelected: (Boolean) -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                RadioButton(
                    selected = bill.isSelected,
                    onClick = { onBillSelected(!bill.isSelected) }
                )
                Spacer(Modifier.width(8.dp))
                // Fixed: Added .clip() before .background()
                Box(
                    modifier = Modifier
                        .clip(CircleShape)
                        .background(primaryColor.copy(alpha = 0.1f))
                        .padding(8.dp)
                ) {
                    Icon(
                        imageVector = bill.icon,
                        contentDescription = bill.type,
                        tint = primaryColor
                    )
                }
                Spacer(Modifier.width(16.dp))
                Column {
                    Text(text = bill.accountNumber, fontWeight = FontWeight.Bold)
                    Text(
                        text = bill.type,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            Text(text = bill.amount, fontWeight = FontWeight.Bold)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun BillingScreenPreview() {
    UtilitihubTheme {
        BillingScreen(
            onNavigateBack = {},
            onNavigateToDashboard = {},
            onNavigateToUsage = {},
            onNavigateToNotifications = {},
            onNavigateToSupport = {},
            onNavigateToPaymentMethod = {}
        )
    }
}

@Preview(showBackground = true)
@Composable
fun BillHistoryCardPreview() {
    UtilitihubTheme {
        val dateFormat = SimpleDateFormat("MMM dd, yyyy", Locale.getDefault())
        val history = BillHistory(
            id = "1",
            accountNumber = "ACC-1234567890",
            type = "Electricity",
            amount = "MYR 120.50",
            date = Date(),
            status = "Paid",
            paymentMethod = "Credit Card",
            icon = Icons.Default.ElectricBolt
        )
        BillHistoryCard(
            billHistory = history,
            dateFormat = dateFormat
        )
    }
}