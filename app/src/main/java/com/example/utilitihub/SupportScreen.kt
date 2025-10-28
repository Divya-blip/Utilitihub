package com.example.utilitihub

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.ConfirmationNumber
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.utilitihub.ui.theme.UtilitihubTheme
import com.example.utilitihub.ui.theme.primaryColor

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SupportScreen(
    onNavigateBack: () -> Unit,
    onNavigateToDashboard: () -> Unit,
    onNavigateToBilling: () -> Unit,
    onNavigateToUsage: () -> Unit,
    onNavigateToNotifications: () -> Unit
) {
    val context = LocalContext.current
    var currentLanguage by remember { mutableStateOf(LanguageManager.getLanguage(context)) }

    // Refresh UI when language changes
    LaunchedEffect(currentLanguage) {
        currentLanguage = LanguageManager.getLanguage(context)
    }

    Scaffold(
        topBar = { SupportTopBar(onNavigateBack, currentLanguage) },
        bottomBar = {
            AppBottomNavigationBar(
                currentRoute = "support",
                onNavigateToDashboard = onNavigateToDashboard,
                onNavigateToBilling = onNavigateToBilling,
                onNavigateToUsage = onNavigateToUsage,
                onNavigateToNotifications = onNavigateToNotifications,
                onNavigateToSupport = { /* Already here */ },
                currentLanguage = currentLanguage
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(rememberScrollState())
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(32.dp)
        ) {
            ContactUsSection(currentLanguage)
            HelpSection(currentLanguage)
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SupportTopBar(onBackClick: () -> Unit, currentLanguage: String) {
    TopAppBar(
        title = {
            Text(
                StringResources.getString("support", currentLanguage),
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth(),
                fontWeight = FontWeight.Bold
            )
        },
        navigationIcon = {
            IconButton(onClick = onBackClick) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Back"
                )
            }
        },
        actions = { Spacer(Modifier.width(48.dp)) }
    )
}

@Composable
fun ContactUsSection(currentLanguage: String) {
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Text(
            StringResources.getString("contact_us", currentLanguage),
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold
        )
        SupportItem(
            title = StringResources.getString("submit_ticket", currentLanguage),
            subtitle = StringResources.getString("submit_ticket", currentLanguage) + " for assistance",
            icon = Icons.Outlined.ConfirmationNumber
        )
        SupportItem(
            title = StringResources.getString("submit_feedback", currentLanguage),
            subtitle = StringResources.getString("submit_feedback", currentLanguage) + " and suggestions",
            icon = Icons.Default.ThumbUp
        )
    }
}

@Composable
fun HelpSection(currentLanguage: String) {
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Text(
            StringResources.getString("help", currentLanguage),
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold
        )
        SupportItem(
            title = StringResources.getString("faq", currentLanguage),
            subtitle = "Find answers to common questions",
            icon = Icons.Default.Help
        )
    }
}

@Composable
fun SupportItem(title: String, subtitle: String, icon: ImageVector) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        onClick = {}
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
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
                    imageVector = icon,
                    contentDescription = title,
                    tint = primaryColor,
                    modifier = Modifier.size(28.dp)
                )
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(title, fontWeight = FontWeight.SemiBold)
                Text(subtitle, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            Icon(
                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                contentDescription = "Go to $title",
                tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SupportScreenPreview() {
    UtilitihubTheme {
        SupportScreen({}, {}, {}, {}, {})
    }
}