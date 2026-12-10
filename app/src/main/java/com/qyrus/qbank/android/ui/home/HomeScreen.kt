package com.qyrus.qbank.android.ui.home

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalanceWallet
import androidx.compose.material.icons.filled.CreditCard
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.LocalOffer
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.SwapHoriz
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.qyrus.qbank.android.ui.common.rememberViewModel

@Composable
fun HomeScreen(
    onOpenAccounts: () -> Unit,
    onOpenTransfer: () -> Unit,
    onOpenBeneficiaries: () -> Unit,
    onOpenCards: () -> Unit,
    onOpenOffers: () -> Unit,
    onOpenNotifications: () -> Unit,
    onSignedOut: () -> Unit,
) {
    val viewModel = rememberViewModel { app ->
        HomeViewModel(app.authRepository, app.accountRepository, app.cardRepository, app.offerRepository)
    }
    val state by viewModel.uiState.collectAsState()

    LaunchedEffect(state.signedOut) {
        if (state.signedOut) onSignedOut()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Column {
                Text(text = "Hello, ${state.user?.name?.split(" ")?.first() ?: "there"}", fontSize = 22.sp, fontWeight = FontWeight.Bold)
                Text(text = "Welcome back to QBank", color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f))
            }
            Row {
                IconButton(onClick = onOpenNotifications) {
                    Icon(Icons.Filled.Notifications, contentDescription = "Notifications")
                }
                TextButton(onClick = viewModel::signOut) { Text("Sign out") }
            }
        }

        Card(
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primary),
            shape = RoundedCornerShape(20.dp),
            modifier = Modifier.fillMaxWidth(),
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Text(text = "TOTAL AVAILABLE BALANCE", color = MaterialTheme.colorScheme.secondary, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                Text(text = state.totalBalance.formatted(), color = MaterialTheme.colorScheme.onPrimary, fontSize = 32.sp, fontWeight = FontWeight.Bold)
                Text(text = "${state.accounts.size} accounts linked", color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.8f), fontSize = 13.sp)
            }
        }

        Row(horizontalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.fillMaxWidth()) {
            QuickAction(Icons.Filled.SwapHoriz, "Transfer", Modifier, onOpenTransfer)
            QuickAction(Icons.Filled.AccountBalanceWallet, "Accounts", Modifier, onOpenAccounts)
            QuickAction(Icons.Filled.Groups, "Beneficiaries", Modifier, onOpenBeneficiaries)
        }

        Text(text = "Explore", fontSize = 16.sp, fontWeight = FontWeight.SemiBold)

        HomeSectionRow(Icons.Filled.AccountBalanceWallet, "Accounts", "${state.accounts.size} linked accounts", onOpenAccounts)
        HomeSectionRow(Icons.Filled.SwapHoriz, "Transfers", "Send money to a saved beneficiary", onOpenTransfer)
        HomeSectionRow(Icons.Filled.Groups, "Beneficiaries", "Manage saved recipients", onOpenBeneficiaries)
        HomeSectionRow(Icons.Filled.CreditCard, "Cards", "${state.cardCount} cards on this account", onOpenCards)
        HomeSectionRow(Icons.Filled.LocalOffer, "Offers", "${state.offerCount} offers available", onOpenOffers)
    }
}

@Composable
private fun QuickAction(icon: ImageVector, label: String, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Card(
        modifier = modifier.clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = androidx.compose.ui.Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(6.dp),
        ) {
            Icon(icon, contentDescription = label, tint = MaterialTheme.colorScheme.primary)
            Text(text = label, fontSize = 12.sp)
        }
    }
}

@Composable
private fun HomeSectionRow(icon: ImageVector, title: String, subtitle: String, onClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().clickable(onClick = onClick),
        shape = RoundedCornerShape(14.dp),
    ) {
        Row(
            modifier = Modifier.padding(16.dp).fillMaxWidth(),
            verticalAlignment = androidx.compose.ui.Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            Box {
                Icon(icon, contentDescription = title, tint = MaterialTheme.colorScheme.primary)
            }
            Column {
                Text(text = title, fontWeight = FontWeight.Medium)
                Text(text = subtitle, fontSize = 13.sp, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f))
            }
        }
    }
}
