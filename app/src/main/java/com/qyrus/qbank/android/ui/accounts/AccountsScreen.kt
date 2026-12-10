package com.qyrus.qbank.android.ui.accounts

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.SwapVert
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.qyrus.qbank.android.ui.common.QBankScreenScaffold
import com.qyrus.qbank.android.ui.common.rememberViewModel

@Composable
fun AccountsScreen(onBack: () -> Unit, onOpenAccount: (String) -> Unit) {
    val viewModel = rememberViewModel { app -> AccountsViewModel(app.accountRepository) }
    var sortDescending by remember { mutableStateOf(true) }
    val sortedAccounts = remember(viewModel.accounts, sortDescending) {
        if (sortDescending) {
            viewModel.accounts.sortedByDescending { it.availableBalance.minorUnits }
        } else {
            viewModel.accounts.sortedBy { it.availableBalance.minorUnits }
        }
    }

    QBankScreenScaffold(
        title = "Accounts",
        onBack = onBack,
        actions = {
            IconButton(onClick = { sortDescending = !sortDescending }) {
                Icon(Icons.Filled.SwapVert, contentDescription = "Sort by balance")
            }
        },
    ) { padding ->
        LazyColumn(
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = padding.calculateTopPadding() + 12.dp, bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            items(sortedAccounts) { account ->
                Card(
                    modifier = Modifier.fillMaxWidth().clickable { onOpenAccount(account.id) },
                    shape = RoundedCornerShape(16.dp),
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp).fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Column {
                            Text(text = account.name, fontWeight = FontWeight.Medium)
                            Text(
                                text = "${account.type.name} · ${account.maskedNumber}",
                                fontSize = 13.sp,
                                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
                            )
                        }
                        Text(text = account.availableBalance.formatted(), fontWeight = FontWeight.SemiBold, fontSize = 16.sp)
                    }
                }
            }
        }
    }
}
