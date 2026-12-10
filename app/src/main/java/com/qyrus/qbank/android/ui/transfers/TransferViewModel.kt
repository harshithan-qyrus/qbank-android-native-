package com.qyrus.qbank.android.ui.transfers

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.qyrus.qbank.android.data.model.Account
import com.qyrus.qbank.android.data.model.Beneficiary
import com.qyrus.qbank.android.data.model.TransferDraft
import com.qyrus.qbank.android.data.model.TransferReceipt
import com.qyrus.qbank.android.data.repository.AccountRepository
import com.qyrus.qbank.android.data.repository.BeneficiaryRepository
import com.qyrus.qbank.android.data.repository.TransferRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class TransferUiState(
    val accounts: List<Account> = emptyList(),
    val beneficiaries: List<Beneficiary> = emptyList(),
    val draft: TransferDraft = TransferDraft(),
    val submitting: Boolean = false,
    val error: String? = null,
    val receipt: TransferReceipt? = null,
) {
    val selectedAccount: Account? get() = accounts.find { it.id == draft.sourceAccountId }
    val selectedBeneficiary: Beneficiary? get() = beneficiaries.find { it.id == draft.beneficiaryId }
    val amountExceedsLimit: Boolean get() = (draft.amountMinor ?: 0) > MAX_TRANSFER_AMOUNT_MINOR
    val canReview: Boolean
        get() = draft.sourceAccountId != null &&
            draft.beneficiaryId != null &&
            (draft.amountMinor ?: 0) > 0 &&
            !amountExceedsLimit
}

const val MAX_TRANSFER_AMOUNT_MINOR = 500_000_00L

class TransferViewModel(
    accountRepository: AccountRepository,
    beneficiaryRepository: BeneficiaryRepository,
    private val transferRepository: TransferRepository,
) : ViewModel() {

    private val _uiState = MutableStateFlow(TransferUiState(accounts = accountRepository.getAccounts()))
    val uiState: StateFlow<TransferUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            beneficiaryRepository.seedIfEmpty()
            beneficiaryRepository.beneficiaries.collect { list ->
                _uiState.value = _uiState.value.copy(beneficiaries = list)
            }
        }
    }

    fun selectAccount(accountId: String) {
        _uiState.value = _uiState.value.copy(draft = _uiState.value.draft.copy(sourceAccountId = accountId))
    }

    fun selectBeneficiary(beneficiaryId: String) {
        _uiState.value = _uiState.value.copy(draft = _uiState.value.draft.copy(beneficiaryId = beneficiaryId))
    }

    fun updateAmount(rupees: String) {
        val minor = rupees.filter { it.isDigit() }.toLongOrNull()?.times(100)
        _uiState.value = _uiState.value.copy(draft = _uiState.value.draft.copy(amountMinor = minor))
    }

    fun updateNote(note: String) {
        _uiState.value = _uiState.value.copy(draft = _uiState.value.draft.copy(note = note))
    }

    fun submit() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(submitting = true, error = null)
            transferRepository.submit(_uiState.value.draft)
                .onSuccess { receipt -> _uiState.value = _uiState.value.copy(receipt = receipt, submitting = false) }
                .onFailure { throwable -> _uiState.value = _uiState.value.copy(error = throwable.message, submitting = false) }
        }
    }

    fun resetDraft() {
        _uiState.value = _uiState.value.copy(draft = TransferDraft(), receipt = null, error = null)
    }
}
