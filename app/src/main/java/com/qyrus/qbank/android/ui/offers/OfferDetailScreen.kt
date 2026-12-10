package com.qyrus.qbank.android.ui.offers

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.qyrus.qbank.android.ui.common.QBankScreenScaffold
import com.qyrus.qbank.android.ui.common.rememberViewModel

@Composable
fun OfferDetailScreen(offerId: String, onBack: () -> Unit) {
    val viewModel = rememberViewModel { app -> OffersViewModel(app.offerRepository) }
    val offer = viewModel.offer(offerId)
    var redeemed by remember(offerId) { mutableStateOf(false) }

    QBankScreenScaffold(title = offer?.title ?: "Offer", onBack = onBack) { padding ->
        if (offer == null) return@QBankScreenScaffold

        Column(
            modifier = Modifier.fillMaxSize().padding(horizontal = 20.dp).padding(top = padding.calculateTopPadding() + 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Text(text = offer.merchantName, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.SemiBold)
            Text(text = offer.title, fontSize = 22.sp, fontWeight = FontWeight.Bold)
            Text(text = offer.description, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.75f))
            Text(text = "You save ${offer.savings.formatted()}", fontWeight = FontWeight.Medium)
            Text(text = "Expires on ${offer.expiresOn}", color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f), fontSize = 13.sp)
            if (redeemed) {
                Text(
                    text = "Redeemed ✓ — this offer is now applied to your account.",
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Medium,
                )
            }
            Button(
                onClick = { redeemed = true },
                enabled = !redeemed,
                modifier = Modifier.fillMaxWidth().padding(top = 12.dp),
            ) { Text(if (redeemed) "Redeemed" else "Redeem this offer") }
        }
    }
}
