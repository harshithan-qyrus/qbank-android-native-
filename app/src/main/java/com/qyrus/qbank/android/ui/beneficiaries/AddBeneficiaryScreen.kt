package com.qyrus.qbank.android.ui.beneficiaries

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.qyrus.qbank.android.ui.common.QBankScreenScaffold
import com.qyrus.qbank.android.ui.common.rememberViewModel

@Composable
fun AddBeneficiaryScreen(onBack: () -> Unit, onSaved: () -> Unit) {
    val viewModel = rememberViewModel { app -> BeneficiaryViewModel(app.beneficiaryRepository) }

    var name by remember { mutableStateOf("") }
    var nickname by remember { mutableStateOf("") }
    var accountNumber by remember { mutableStateOf("") }
    var ifscCode by remember { mutableStateOf("") }

    QBankScreenScaffold(title = "Add beneficiary", onBack = onBack) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 20.dp)
                .padding(top = padding.calculateTopPadding() + 16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Full name") }, singleLine = true, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = nickname, onValueChange = { nickname = it }, label = { Text("Nickname (optional)") }, singleLine = true, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = accountNumber, onValueChange = { accountNumber = it }, label = { Text("Account number") }, singleLine = true, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = ifscCode, onValueChange = { ifscCode = it }, label = { Text("IFSC code") }, singleLine = true, modifier = Modifier.fillMaxWidth())

            Button(
                onClick = {
                    viewModel.addBeneficiary(name, nickname, accountNumber, ifscCode)
                    onSaved()
                },
                enabled = name.isNotBlank() && accountNumber.length >= 4 && ifscCode.isNotBlank(),
                modifier = Modifier.fillMaxWidth(),
            ) { Text("Save beneficiary") }
        }
    }
}
