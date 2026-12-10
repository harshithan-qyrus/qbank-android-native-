package com.qyrus.qbank.android.ui.profile

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.qyrus.qbank.android.ui.common.QBankScreenScaffold
import com.qyrus.qbank.android.ui.common.rememberViewModel

@Composable
fun ProfileScreen(onBack: () -> Unit, onSignedOut: () -> Unit) {
    val viewModel = rememberViewModel { app -> ProfileViewModel(app.authRepository) }
    val state by viewModel.uiState.collectAsState()

    LaunchedEffect(state.signedOut) {
        if (state.signedOut) onSignedOut()
    }

    QBankScreenScaffold(title = "Profile", onBack = onBack) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 20.dp)
                .padding(top = padding.calculateTopPadding() + 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            Card(shape = RoundedCornerShape(16.dp), modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    ProfileRow(label = "Name", value = state.user?.name ?: "—")
                    ProfileRow(label = "Email", value = state.user?.email ?: "—")
                    ProfileRow(label = "Mobile number", value = state.user?.phone ?: "—")
                }
            }

            Button(
                onClick = viewModel::signOut,
                modifier = Modifier.fillMaxWidth(),
            ) { Text("Sign out") }
        }
    }
}

@Composable
private fun ProfileRow(label: String, value: String) {
    Column {
        Text(text = label.uppercase(), fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f))
        Text(text = value, fontWeight = FontWeight.Medium, fontSize = 16.sp)
    }
}
