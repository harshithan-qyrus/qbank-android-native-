package com.qyrus.qbank.android.ui.auth

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.qyrus.qbank.android.ui.common.rememberViewModel

@Composable
fun AuthScreen(onAuthenticated: () -> Unit) {
    val viewModel = rememberViewModel { app -> AuthViewModel(app.authRepository) }
    val state by viewModel.uiState.collectAsState()

    LaunchedEffect(state.loggedIn) {
        if (state.loggedIn) onAuthenticated()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        Text(
            text = "QBank",
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary,
        )
        Text(
            text = when (state.mode) {
                AuthMode.LOGIN -> "Sign in to continue"
                AuthMode.OTP_PHONE -> "Sign in with OTP"
                AuthMode.OTP_VERIFY -> "Verify your OTP"
                AuthMode.REGISTER -> "Create your account"
            },
            fontSize = 18.sp,
        )

        state.error?.let {
            Text(text = it, color = MaterialTheme.colorScheme.error)
        }

        when (state.mode) {
            AuthMode.LOGIN -> LoginFields(state, viewModel)
            AuthMode.OTP_PHONE -> OtpPhoneFields(state, viewModel)
            AuthMode.OTP_VERIFY -> OtpVerifyFields(state, viewModel)
            AuthMode.REGISTER -> RegisterFields(state, viewModel)
        }

        if (state.busy) {
            CircularProgressIndicator(modifier = Modifier.align(Alignment.CenterHorizontally))
        }

        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
            when (state.mode) {
                AuthMode.LOGIN -> {
                    TextButton(onClick = { viewModel.switchMode(AuthMode.OTP_PHONE) }) { Text("Sign in with OTP instead") }
                    TextButton(onClick = { viewModel.switchMode(AuthMode.REGISTER) }) { Text("New here? Create an account") }
                }
                AuthMode.OTP_PHONE, AuthMode.OTP_VERIFY -> {
                    TextButton(onClick = { viewModel.switchMode(AuthMode.LOGIN) }) { Text("Use password instead") }
                }
                AuthMode.REGISTER -> {
                    TextButton(onClick = { viewModel.switchMode(AuthMode.LOGIN) }) { Text("Already have an account? Sign in") }
                }
            }
        }

        Text(
            text = "Demo login: ${com.qyrus.qbank.android.data.mock.MockDataSource.demoPersonas.first().email} / qbank123",
            fontSize = 12.sp,
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
        )
    }
}

@Composable
private fun LoginFields(state: AuthUiState, viewModel: AuthViewModel) {
    OutlinedTextField(
        value = state.email,
        onValueChange = viewModel::updateEmail,
        label = { Text("Email") },
        singleLine = true,
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
        modifier = Modifier.fillMaxWidth(),
    )
    OutlinedTextField(
        value = state.password,
        onValueChange = viewModel::updatePassword,
        label = { Text("Password") },
        singleLine = true,
        visualTransformation = PasswordVisualTransformation(),
        modifier = Modifier.fillMaxWidth(),
    )
    Button(
        onClick = viewModel::login,
        enabled = !state.busy && state.email.isNotBlank() && state.password.isNotBlank(),
        modifier = Modifier.fillMaxWidth(),
    ) { Text("Sign In") }
}

@Composable
private fun OtpPhoneFields(state: AuthUiState, viewModel: AuthViewModel) {
    OutlinedTextField(
        value = state.phone,
        onValueChange = viewModel::updatePhone,
        label = { Text("Mobile number") },
        singleLine = true,
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
        modifier = Modifier.fillMaxWidth(),
    )
    Button(
        onClick = viewModel::requestOtp,
        enabled = !state.busy && state.phone.length >= 10,
        modifier = Modifier.fillMaxWidth(),
    ) { Text("Send OTP") }
}

@Composable
private fun OtpVerifyFields(state: AuthUiState, viewModel: AuthViewModel) {
    Text(
        text = "We sent a demo code to ${state.phone}. Any 6-digit code works except 111111 or 222222.",
        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f),
    )
    OutlinedTextField(
        value = state.otp,
        onValueChange = viewModel::updateOtp,
        label = { Text("One-time password") },
        singleLine = true,
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword),
        modifier = Modifier.fillMaxWidth(),
    )
    Button(
        onClick = viewModel::verifyOtp,
        enabled = !state.busy && state.otp.length == 6,
        modifier = Modifier.fillMaxWidth(),
    ) { Text("Verify and Continue") }
}

@Composable
private fun RegisterFields(state: AuthUiState, viewModel: AuthViewModel) {
    OutlinedTextField(
        value = state.name,
        onValueChange = viewModel::updateName,
        label = { Text("Full name") },
        singleLine = true,
        modifier = Modifier.fillMaxWidth(),
    )
    OutlinedTextField(
        value = state.email,
        onValueChange = viewModel::updateEmail,
        label = { Text("Email") },
        singleLine = true,
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
        modifier = Modifier.fillMaxWidth(),
    )
    OutlinedTextField(
        value = state.phone,
        onValueChange = viewModel::updatePhone,
        label = { Text("Mobile number") },
        singleLine = true,
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
        modifier = Modifier.fillMaxWidth(),
    )
    OutlinedTextField(
        value = state.password,
        onValueChange = viewModel::updatePassword,
        label = { Text("Password") },
        singleLine = true,
        visualTransformation = PasswordVisualTransformation(),
        modifier = Modifier.fillMaxWidth(),
    )
    Button(
        onClick = viewModel::register,
        enabled = !state.busy && state.name.isNotBlank() && state.email.isNotBlank() && state.phone.isNotBlank() && state.password.length >= 4,
        modifier = Modifier.fillMaxWidth(),
    ) { Text("Create Account") }
}
