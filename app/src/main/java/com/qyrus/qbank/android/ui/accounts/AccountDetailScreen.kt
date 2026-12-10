package com.qyrus.qbank.android.ui.accounts

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.qyrus.qbank.android.data.model.TransactionDirection
import com.qyrus.qbank.android.ui.common.QBankScreenScaffold
import com.qyrus.qbank.android.ui.common.rememberViewModel

@Composable
fun AccountDetailScreen(accountId: String, onBack: () -> Unit) {
    val viewModel = rememberViewModel { app -> AccountsViewModel(app.accountRepository) }
    val account = viewModel.account(accountId)
    val transactions = viewModel.transactions(accountId)

    QBankScreenScaffold(title = account?.name ?: "Account", onBack = onBack) { padding ->
        LazyColumn(
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = padding.calculateTopPadding() + 12.dp, bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            if (account != null) {
                item {
                    Card(
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primary),
                        shape = RoundedCornerShape(20.dp),
                    ) {
                        Column(modifier = Modifier.padding(20.dp)) {
                            Text(text = "AVAILABLE BALANCE", color = MaterialTheme.colorScheme.secondary, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                            Text(text = account.availableBalance.formatted(), color = MaterialTheme.colorScheme.onPrimary, fontSize = 28.sp, fontWeight = FontWeight.Bold)
                            Text(text = "Ledger balance ${account.ledgerBalance.formatted()}", color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.8f), fontSize = 13.sp)
                            Text(text = "${account.type.name} · ${account.maskedNumber}", color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.8f), fontSize = 13.sp)
                        }
                    }
                }
                item { Text(text = "Recent transactions", fontWeight = FontWeight.SemiBold, fontSize = 16.sp) }
            }

            items(transactions) { transaction ->
                Card(shape = RoundedCornerShape(14.dp)) {
                    Row(
                        modifier = Modifier.padding(16.dp).fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Column {
                            Text(text = transaction.title, fontWeight = FontWeight.Medium)
                            Text(text = transaction.timestamp, fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f))
                        }
                        val isCredit = transaction.direction == TransactionDirection.CREDIT
                        Text(
                            text = "${if (isCredit) "+" else "-"}${transaction.amount.formatted()}",
                            color = if (isCredit) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error,
                            fontWeight = FontWeight.SemiBold,
                        )
                    }
                }
            }
        }
    }
}
