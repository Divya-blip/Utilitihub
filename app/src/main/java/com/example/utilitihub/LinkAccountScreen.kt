package com.example.utilitihub

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.utilitihub.ui.theme.UtilitihubTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LinkAccountScreen(
    onNavigateBack: () -> Unit,
    onLinkAccountSuccess: () -> Unit
) {
    var accountNumber by remember { mutableStateOf("") }
    var accountHolderName by remember { mutableStateOf("") }

    // --- NEW: State for the DropdownMenu ---
    val accountTypes = listOf("Electricity", "Water", "Internet")
    var selectedAccountType by remember { mutableStateOf(accountTypes[0]) } // Default to Electricity
    var isDropdownExpanded by remember { mutableStateOf(false) }

    // State for validation errors
    var accountNumberError by remember { mutableStateOf<String?>(null) }
    var accountHolderNameError by remember { mutableStateOf<String?>(null) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Link New Account",
                        modifier = Modifier.fillMaxWidth(),
                        textAlign = TextAlign.Center
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    // Spacer to balance the title
                    Spacer(modifier = Modifier.width(48.dp))
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text("Enter Your Account Details", style = MaterialTheme.typography.titleLarge)
            Spacer(modifier = Modifier.height(32.dp))

            // --- NEW: Dropdown Menu for Account Type ---
            Box {
                OutlinedTextField(
                    value = selectedAccountType,
                    onValueChange = { /* This field is not directly editable */ },
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text("Account Type") },
                    trailingIcon = {
                        Icon(
                            Icons.Default.ArrowDropDown,
                            contentDescription = "Open account type selection",
                            Modifier.clickable { isDropdownExpanded = true }
                        )
                    },
                    readOnly = true // Make the field not editable
                )

                DropdownMenu(
                    expanded = isDropdownExpanded,
                    onDismissRequest = { isDropdownExpanded = false },
                    modifier = Modifier.fillMaxWidth(0.85f) // Match the text field width
                ) {
                    accountTypes.forEach { type ->
                        DropdownMenuItem(
                            text = { Text(type) },
                            onClick = {
                                selectedAccountType = type
                                isDropdownExpanded = false
                            }
                        )
                    }
                }
            }
            Spacer(modifier = Modifier.height(16.dp))

            // Account Number TextField
            OutlinedTextField(
                value = accountNumber,
                onValueChange = {
                    accountNumber = it
                    accountNumberError = null // Clear error on change
                },
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Account Number") },
                isError = accountNumberError != null,
                supportingText = {
                    if (accountNumberError != null) {
                        Text(accountNumberError!!)
                    }
                },
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Number,
                    imeAction = ImeAction.Next
                ),
                singleLine = true
            )
            Spacer(modifier = Modifier.height(16.dp))

            // Account Holder Name TextField
            OutlinedTextField(
                value = accountHolderName,
                onValueChange = {
                    accountHolderName = it
                    accountHolderNameError = null // Clear error on change
                },
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Account Holder Name") },
                isError = accountHolderNameError != null,
                supportingText = {
                    if (accountHolderNameError != null) {
                        Text(accountHolderNameError!!)
                    }
                },
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Text,
                    imeAction = ImeAction.Done
                ),
                singleLine = true
            )
            Spacer(modifier = Modifier.height(32.dp))

            Button(
                onClick = {
                    var isValid = true
                    if (accountNumber.isBlank()) {
                        accountNumberError = "Account number cannot be empty"
                        isValid = false
                    }
                    if (accountHolderName.isBlank()) {
                        accountHolderNameError = "Name cannot be empty"

                        isValid = false
                    }
                    if (isValid) {
                        // TODO: Add logic to save the linked account
                        onLinkAccountSuccess()
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
            ) {
                Text("Link Account")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun LinkAccountScreenPreview() {
    UtilitihubTheme {
        LinkAccountScreen(onNavigateBack = {}, onLinkAccountSuccess = {})
    }
}
