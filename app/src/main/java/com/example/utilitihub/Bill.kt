package com.example.utilitihub.data

import androidx.compose.ui.graphics.vector.ImageVector

/**
 * Represents a single bill item.
 *
 * @param accountNumber The unique identifier for the account.
 * @param type The category of the bill (e.g., "Electricity", "Water").
 * @param amount The monetary value of the bill as a formatted string.
 * @param icon The vector graphic to display for the bill type.
 * @param isSelected A flag to track if the bill has been selected by the user for an action, like payment.
 */
data class Bill(
    val accountNumber: String,
    val type: String,
    val amount: String,
    val icon: ImageVector,
    val isSelected: Boolean = false
)
