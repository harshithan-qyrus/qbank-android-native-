package com.qyrus.qbank.android.ui.cards

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Switch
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
fun CardDetailScreen(cardId: String, onBack: () -> Unit) {
    val viewModel = rememberViewModel { app -> CardsViewModel(app.cardRepository) }
    val card = viewModel.card(cardId)
    var frozen by remember(cardId) { mutableStateOf(card?.frozen ?: false) }

    QBankScreenScaffold(title = card?.name ?: "Card", onBack = onBack) { padding ->
        if (card == null) return@QBankScreenScaffold

        Column(
            modifier = Modifier.fillMaxSize().padding(horizontal = 20.dp).padding(top = padding.calculateTopPadding() + 16.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp),
        ) {
            androidx.compose.material3.Card(shape = RoundedCornerShape(20.dp), modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(text = card.network.name, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.SemiBold)
                    Text(text = "•••• •••• •••• ${card.lastFour}", fontSize = 22.sp, fontWeight = FontWeight.Bold)
                    Text(text = "Expires ${card.expiry}", color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f))
                    Text(text = "Available limit ${card.availableLimit.formatted()}", fontWeight = FontWeight.Medium)
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Column {
                    Text(text = "Freeze card", fontWeight = FontWeight.Medium)
                    Text(
                        text = if (frozen) "This card is temporarily frozen" else "Your card is active",
                        fontSize = 13.sp,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
                    )
                }
                Switch(checked = frozen, onCheckedChange = { frozen = it })
            }

            OutlinedButton(onClick = onBack, modifier = Modifier.fillMaxWidth()) { Text("Report a problem") }
            Button(onClick = onBack, modifier = Modifier.fillMaxWidth()) { Text("Back to cards") }
        }
    }
}
