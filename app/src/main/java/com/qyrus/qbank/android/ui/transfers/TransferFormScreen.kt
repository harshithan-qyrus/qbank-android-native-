package com.qyrus.qbank.android.ui.transfers

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModelStoreOwner
import com.qyrus.qbank.android.ui.common.QBankScreenScaffold
import com.qyrus.qbank.android.ui.common.rememberViewModel

@Composable
fun TransferFormScreen(storeOwner: ViewModelStoreOwner, onBack: () -> Unit, onReview: () -> Unit) {
    val viewModel = rememberViewModel(storeOwner) { app ->
        TransferViewModel(app.accountRepository, app.beneficiaryRepository, app.transferRepository)
    }
    val state by viewModel.uiState.collectAsState()

    QBankScreenScaffold(title = "New transfer", onBack = onBack) { padding ->
        LazyColumn(
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = padding.calculateTopPadding() + 12.dp, bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            item { Text(text = "1 · From account", fontWeight = FontWeight.SemiBold) }
            items(state.accounts) { account ->
                val selected = account.id == state.draft.sourceAccountId
                SelectionCard(
                    title = account.name,
                    subtitle = "${account.maskedNumber} · ${account.availableBalance.formatted()}",
                    selected = selected,
                    onClick = { viewModel.selectAccount(account.id) },
                )
            }

            item { Text(text = "2 · To beneficiary", fontWeight = FontWeight.SemiBold) }
            items(state.beneficiaries) { beneficiary ->
                val selected = beneficiary.id == state.draft.beneficiaryId
                SelectionCard(
                    title = beneficiary.name,
                    subtitle = beneficiary.maskedAccountNumber,
                    selected = selected,
                    onClick = { viewModel.selectBeneficiary(beneficiary.id) },
                )
            }

            item {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text(text = "3 · Amount and note", fontWeight = FontWeight.SemiBold)
                    OutlinedTextField(
                        value = state.draft.amountMinor?.let { (it / 100).toString() } ?: "",
                        onValueChange = viewModel::updateAmount,
                        label = { Text("Amount (₹)") },
                        singleLine = true,
                        isError = state.amountExceedsLimit,
                        supportingText = if (state.amountExceedsLimit) {
                            { Text("Transfers are limited to ₹${MAX_TRANSFER_AMOUNT_MINOR / 100} per transaction.") }
                        } else {
                            null
                        },
                        modifier = Modifier.fillMaxWidth(),
                    )
                    OutlinedTextField(
                        value = state.draft.note,
                        onValueChange = viewModel::updateNote,
                        label = { Text("Note (optional)") },
                        modifier = Modifier.fillMaxWidth(),
                    )
                    Button(
                        onClick = onReview,
                        enabled = state.canReview,
                        modifier = Modifier.fillMaxWidth(),
                    ) { Text("Review transfer") }
                }
            }
        }
    }
}

@Composable
private fun SelectionCard(title: String, subtitle: String, selected: Boolean, onClick: () -> Unit) {
    Card(
        onClick = onClick,
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (selected) MaterialTheme.colorScheme.primary.copy(alpha = 0.12f) else MaterialTheme.colorScheme.surface,
        ),
        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = title, fontWeight = FontWeight.Medium)
            Text(text = subtitle, fontSize = 13.sp, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f))
        }
    }
}
