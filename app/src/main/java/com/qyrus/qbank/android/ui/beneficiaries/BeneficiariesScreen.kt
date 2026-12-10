package com.qyrus.qbank.android.ui.beneficiaries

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
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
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
fun BeneficiariesScreen(onBack: () -> Unit, onAddBeneficiary: () -> Unit) {
    val viewModel = rememberViewModel { app -> BeneficiaryViewModel(app.beneficiaryRepository) }
    val beneficiaries by viewModel.beneficiaries.collectAsState()
    var query by remember { mutableStateOf("") }
    val filteredBeneficiaries = remember(beneficiaries, query) {
        if (query.isBlank()) {
            beneficiaries
        } else {
            beneficiaries.filter {
                it.name.contains(query, ignoreCase = true) || it.nickname.contains(query, ignoreCase = true)
            }
        }
    }

    QBankScreenScaffold(
        title = "Beneficiaries",
        onBack = onBack,
        actions = {
            IconButton(onClick = onAddBeneficiary) {
                Icon(Icons.Filled.Add, contentDescription = "Add beneficiary")
            }
        },
    ) { padding ->
        LazyColumn(
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = padding.calculateTopPadding() + 12.dp, bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            item {
                OutlinedTextField(
                    value = query,
                    onValueChange = { query = it },
                    label = { Text("Search beneficiaries") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                )
            }
            items(filteredBeneficiaries, key = { it.id }) { beneficiary ->
                Card(shape = RoundedCornerShape(14.dp), modifier = Modifier.fillMaxWidth()) {
                    Row(
                        modifier = Modifier.padding(16.dp).fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Column {
                            Text(text = beneficiary.name, fontWeight = FontWeight.Medium)
                            Text(
                                text = "${beneficiary.maskedAccountNumber} · ${beneficiary.ifscCode}",
                                fontSize = 13.sp,
                                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
                            )
                            Text(
                                text = if (beneficiary.verified) "Verified" else "Pending verification",
                                fontSize = 12.sp,
                                color = if (beneficiary.verified) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error,
                            )
                        }
                        IconButton(onClick = { viewModel.removeBeneficiary(beneficiary) }) {
                            Icon(Icons.Filled.Delete, contentDescription = "Remove ${beneficiary.name}")
                        }
                    }
                }
            }
        }
    }
}
