package com.qyrus.qbank.android.ui.transfers

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModelStoreOwner
import com.qyrus.qbank.android.ui.common.QBankScreenScaffold
import com.qyrus.qbank.android.ui.common.rememberViewModel

@Composable
fun TransferReviewScreen(storeOwner: ViewModelStoreOwner, onBack: () -> Unit, onSuccess: () -> Unit) {
    val viewModel = rememberViewModel(storeOwner) { app ->
        TransferViewModel(app.accountRepository, app.beneficiaryRepository, app.transferRepository)
    }
    val state by viewModel.uiState.collectAsState()

    LaunchedEffect(state.receipt) {
        if (state.receipt != null) onSuccess()
    }

    QBankScreenScaffold(title = "Review transfer", onBack = onBack) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(horizontal = 20.dp).padding(top = padding.calculateTopPadding() + 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            Card(shape = RoundedCornerShape(16.dp), modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    ReviewRow("From", state.selectedAccount?.name ?: "")
                    ReviewRow("To", state.selectedBeneficiary?.name ?: "")
                    ReviewRow("Account", state.selectedBeneficiary?.maskedAccountNumber ?: "")
                    ReviewRow("Amount", state.draft.amountMinor?.let { com.qyrus.qbank.android.data.model.Money(it).formatted() } ?: "")
                    if (state.draft.note.isNotBlank()) ReviewRow("Note", state.draft.note)
                }
            }

            state.error?.let { Text(text = it, color = MaterialTheme.colorScheme.error) }

            Button(
                onClick = viewModel::submit,
                enabled = !state.submitting,
                modifier = Modifier.fillMaxWidth(),
            ) {
                if (state.submitting) {
                    CircularProgressIndicator(modifier = Modifier.padding(end = 8.dp))
                }
                Text("Confirm and send")
            }
        }
    }
}

@Composable
private fun ReviewRow(label: String, value: String) {
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
        Text(text = label, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f))
        Text(text = value, fontWeight = FontWeight.Medium)
    }
}
