package com.example.utilitihub

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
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
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.utilitihub.data.Bill
import com.example.utilitihub.ui.theme.UtilitihubTheme
import com.example.utilitihub.ui.theme.primaryColor

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PaymentMethodScreen(
    selectedBills: List<Bill>,
    onNavigateBack: () -> Unit,
    onPaymentComplete: () -> Unit
) {
    val billsToPay = selectedBills
    val totalAmount = billsToPay.sumOf { it.amount.removePrefix("MYR ").toDoubleOrNull() ?: 0.0 }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Complete Payment", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back")
                    }
                }
            )
        },
        bottomBar = {
            PaymentSummaryBottomBar(
                totalAmount = totalAmount,
                onConfirmPaymentClick = {
                    // On success, navigate away.
                    onPaymentComplete()
                }
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            item {
                BillSummarySection(billsToPay)
            }
            item {
                // This section is now updated to use RadioButtons
                PaymentSelectionSection()
            }
        }
    }
}

@Composable
fun BillSummarySection(bills: List<Bill>) {
    Column {
        Text(
            "You are paying for:",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(12.dp))
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer)
        ) {
            Column(modifier = Modifier.padding(vertical = 8.dp)) {
                bills.forEachIndexed { index, bill ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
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
                            Text(bill.type, fontWeight = FontWeight.SemiBold)
                        }
                        Text(bill.amount, fontWeight = FontWeight.SemiBold)
                    }
                    if (index < bills.size - 1) {
                        HorizontalDivider(modifier = Modifier.padding(horizontal = 16.dp))
                    }
                }
            }
        }
    }
}

// --- MODIFIED: This composable is updated to use RadioButtons ---
@Composable
fun PaymentSelectionSection() {
    val paymentOptions = listOf("Credit Card", "Digital Wallet", "Online Banking")
    var selectedMethod by remember { mutableStateOf(paymentOptions[0]) }

    val icons = mapOf(
        "Credit Card" to Icons.Default.CreditCard,
        "Digital Wallet" to Icons.Default.AccountBalanceWallet,
        "Online Banking" to Icons.Default.AccountBalance
    )

    Column {
        Text(
            "Choose a payment method:",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(12.dp))
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp)
        ) {
            Column {
                paymentOptions.forEachIndexed { index, title ->
                    PaymentMethodItem(
                        icon = icons[title] ?: Icons.Default.Error,
                        title = title,
                        isSelected = selectedMethod == title,
                        onClick = { selectedMethod = title }
                    )
                    if (index < paymentOptions.size - 1) {
                        HorizontalDivider(modifier = Modifier.padding(start = 56.dp)) // Indent divider
                    }
                }
            }
        }
    }
}

// --- MODIFIED: This composable is updated to use RadioButtons ---
@Composable
fun PaymentMethodItem(
    icon: ImageVector,
    title: String,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick) // Make the whole row clickable
            .padding(horizontal = 16.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(imageVector = icon, contentDescription = title, modifier = Modifier.size(24.dp))
        Spacer(modifier = Modifier.width(16.dp))
        Text(
            text = title,
            modifier = Modifier.weight(1f),
            style = MaterialTheme.typography.bodyLarge,
            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
        )
        RadioButton(
            selected = isSelected,
            onClick = onClick
        )
    }
}


@Composable
fun PaymentSummaryBottomBar(
    totalAmount: Double,
    onConfirmPaymentClick: () -> Unit
) {
    Surface(shadowElevation = 8.dp) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.surface)
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text("Total Amount", style = MaterialTheme.typography.bodyMedium)
                Text(
                    "MYR ${"%.2f".format(totalAmount)}",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = primaryColor
                )
            }
            Button(
                onClick = onConfirmPaymentClick,
                modifier = Modifier.height(50.dp)
            ) {
                Text("Confirm Payment")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PaymentMethodScreenPreview() {
    val previewBills = listOf(
        Bill("ACC-1234567890", "Electricity", "MYR 120.50", Icons.Default.ElectricBolt, true),
        Bill("ACC-0987654321", "Water", "MYR 45.75", Icons.Default.WaterDrop, true)
    )
    UtilitihubTheme {
        PaymentMethodScreen(
            selectedBills = previewBills,
            onNavigateBack = {},
            onPaymentComplete = {}
        )
    }
}
