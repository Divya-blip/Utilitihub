package com.example.utilitihub

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.utilitihub.ui.theme.UtilitihubTheme
import com.example.utilitihub.ui.theme.primaryColor

// (Bill data class and currentBills list are unchanged)
data class Bill(
    val accountNumber: String,
    val type: String,
    val amount: String,
    val icon: ImageVector
)

private val currentBills = listOf(
    Bill("Account 1234567890", "Electricity", "MYR 120.50", Icons.Default.ElectricBolt),
    Bill("Account 0987654321", "Water", "MYR 45.75", Icons.Default.WaterDrop),
    Bill("Account 555-456-789", "Internet", "MYR 159.00", Icons.Default.Wifi),
    Bill("Account 1122334455", "Natural Gas", "MYR 88.20", Icons.Default.LocalFireDepartment)
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BillingScreen(
    onNavigateBack: () -> Unit,
    onNavigateToDashboard: () -> Unit,
    onNavigateToUsage: () -> Unit,
    onNavigateToNotifications: () -> Unit,
    onNavigateToSupport: () -> Unit
) {
    Scaffold(
        topBar = { BillingTopBar(onNavigateBack) },
        // --- UPDATED: Use the new reusable bottom navigation bar ---
        bottomBar = {
            AppBottomNavigationBar(
                currentRoute = "billing",
                onNavigateToDashboard = onNavigateToDashboard,
                onNavigateToBilling = { /* Already here */ },
                onNavigateToUsage = onNavigateToUsage,
                onNavigateToNotifications = onNavigateToNotifications,
                onNavigateToSupport = onNavigateToSupport
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(currentBills) { bill ->
                BillSummaryCard(bill = bill)
            }

            item {
                Text(
                    text = "Payment Methods",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(top = 16.dp, bottom = 8.dp)
                )
            }
            item {
                PaymentMethods()
            }
        }
    }
}

// (BillingTopBar, BillSummaryCard, etc. composables remain the same)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BillingTopBar(onBackClick: () -> Unit) {
    var selectedTabIndex by remember { mutableIntStateOf(0) }
    val tabs = listOf("Current", "History")

    TopAppBar(
        title = { Text("Billing", fontWeight = FontWeight.Bold) },
        navigationIcon = {
            IconButton(onClick = onBackClick) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
            }
        },
        actions = {
            TabRow(
                selectedTabIndex = selectedTabIndex,
                modifier = Modifier.width(150.dp),
                containerColor = Color.Transparent,
                divider = {}
            ) {
                tabs.forEachIndexed { index, title ->
                    Tab(
                        selected = selectedTabIndex == index,
                        onClick = { selectedTabIndex = index },
                        text = { Text(title, fontWeight = FontWeight.Bold, fontSize = 14.sp) }
                    )
                }
            }
        }
    )
}

@Composable
fun BillSummaryCard(bill: Bill) {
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
                Icon(
                    imageVector = bill.icon,
                    contentDescription = bill.type,
                    tint = primaryColor,
                    modifier = Modifier
                        .background(primaryColor.copy(alpha = 0.1f), CircleShape)
                        .padding(8.dp)
                )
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

@Composable
fun PaymentMethods() {
    Card(shape = RoundedCornerShape(12.dp)) {
        Column {
            PaymentMethodItem(icon = Icons.Default.CreditCard, title = "Credit Card")
            HorizontalDivider()
            PaymentMethodItem(icon = Icons.Default.AccountBalanceWallet, title = "Digital Wallet")
            HorizontalDivider()
            PaymentMethodItem(icon = Icons.Default.AccountBalance, title = "Online Banking")
        }
    }
}

@Composable
fun PaymentMethodItem(icon: ImageVector, title: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                imageVector = icon,
                contentDescription = title,
                tint = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.width(16.dp))
            Text(text = title)
        }
        Icon(
            Icons.AutoMirrored.Filled.KeyboardArrowRight,
            contentDescription = "Details",
            tint = Color.Gray
        )
    }
}

// --- DELETED: The old BillingBottomNav is no longer needed ---

@Preview(showBackground = true)
@Composable
fun BillingScreenPreview() {
    UtilitihubTheme {
        BillingScreen(
            onNavigateBack = {},
            onNavigateToDashboard = {},
            onNavigateToUsage = {},
            onNavigateToNotifications = {},
            onNavigateToSupport = {}
        )
    }
}
