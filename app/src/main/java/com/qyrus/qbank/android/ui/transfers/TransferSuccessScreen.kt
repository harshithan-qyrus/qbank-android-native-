package com.qyrus.qbank.android.ui.transfers

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModelStoreOwner
import com.qyrus.qbank.android.ui.common.rememberViewModel

@Composable
fun TransferSuccessScreen(storeOwner: ViewModelStoreOwner, onDone: () -> Unit) {
    val viewModel = rememberViewModel(storeOwner) { app ->
        TransferViewModel(app.accountRepository, app.beneficiaryRepository, app.transferRepository)
    }
    val state by viewModel.uiState.collectAsState()
    val receipt = state.receipt

    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        Icon(
            imageVector = Icons.Filled.CheckCircle,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(bottom = 16.dp),
        )
        Text(text = "Transfer successful", fontSize = 22.sp, fontWeight = FontWeight.Bold)
        if (receipt != null) {
            Text(
                text = "${receipt.amount.formatted()} sent · Ref ${receipt.referenceId}",
                modifier = Modifier.padding(top = 8.dp),
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f),
            )
            Text(
                text = receipt.completedAt,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f),
            )
        }
        Button(
            onClick = {
                viewModel.resetDraft()
                onDone()
            },
            modifier = Modifier.fillMaxWidth().padding(top = 24.dp),
        ) { Text("Done") }
    }
}
