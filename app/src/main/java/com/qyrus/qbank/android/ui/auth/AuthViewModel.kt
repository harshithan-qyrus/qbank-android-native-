package com.qyrus.qbank.android.ui.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.qyrus.qbank.android.data.repository.AuthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

enum class AuthMode { LOGIN, OTP_PHONE, OTP_VERIFY, REGISTER }

data class AuthUiState(
    val mode: AuthMode = AuthMode.LOGIN,
    val email: String = "",
    val password: String = "",
    val phone: String = "",
    val otp: String = "",
    val name: String = "",
    val busy: Boolean = false,
    val error: String? = null,
    val loggedIn: Boolean = false,
)

class AuthViewModel(private val repository: AuthRepository) : ViewModel() {

    private val _uiState = MutableStateFlow(AuthUiState())
    val uiState: StateFlow<AuthUiState> = _uiState

    fun switchMode(mode: AuthMode) {
        _uiState.value = _uiState.value.copy(mode = mode, error = null)
    }

    fun updateEmail(value: String) { _uiState.value = _uiState.value.copy(email = value) }
    fun updatePassword(value: String) { _uiState.value = _uiState.value.copy(password = value) }
    fun updatePhone(value: String) { _uiState.value = _uiState.value.copy(phone = value) }
    fun updateOtp(value: String) { _uiState.value = _uiState.value.copy(otp = value) }
    fun updateName(value: String) { _uiState.value = _uiState.value.copy(name = value) }

    fun login() {
        val state = _uiState.value
        runWithBusy {
            repository.loginWithPassword(state.email, state.password)
                .onSuccess { _uiState.value = _uiState.value.copy(loggedIn = true) }
                .onFailure { setError(it) }
        }
    }

    fun requestOtp() {
        val state = _uiState.value
        runWithBusy {
            repository.requestOtp(state.phone)
                .onSuccess { _uiState.value = _uiState.value.copy(mode = AuthMode.OTP_VERIFY) }
                .onFailure { setError(it) }
        }
    }

    fun verifyOtp() {
        val state = _uiState.value
        runWithBusy {
            repository.verifyOtp(state.phone, state.otp)
                .onSuccess { _uiState.value = _uiState.value.copy(loggedIn = true) }
                .onFailure { setError(it) }
        }
    }

    fun register() {
        val state = _uiState.value
        runWithBusy {
            repository.register(state.name, state.email, state.phone, state.password)
                .onSuccess { _uiState.value = _uiState.value.copy(loggedIn = true) }
                .onFailure { setError(it) }
        }
    }

    private fun setError(throwable: Throwable) {
        _uiState.value = _uiState.value.copy(error = throwable.message ?: "Something went wrong.")
    }

    private fun runWithBusy(block: suspend () -> Unit) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(busy = true, error = null)
            block()
            _uiState.value = _uiState.value.copy(busy = false)
        }
    }
}
