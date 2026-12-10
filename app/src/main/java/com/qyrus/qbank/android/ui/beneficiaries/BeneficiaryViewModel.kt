package com.qyrus.qbank.android.ui.beneficiaries

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.qyrus.qbank.android.data.model.Beneficiary
import com.qyrus.qbank.android.data.repository.BeneficiaryRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class BeneficiaryViewModel(private val repository: BeneficiaryRepository) : ViewModel() {

    private val _beneficiaries = MutableStateFlow<List<Beneficiary>>(emptyList())
    val beneficiaries: StateFlow<List<Beneficiary>> = _beneficiaries.asStateFlow()

    init {
        viewModelScope.launch {
            repository.seedIfEmpty()
            repository.beneficiaries.collect { _beneficiaries.value = it }
        }
    }

    fun addBeneficiary(name: String, nickname: String, accountNumber: String, ifscCode: String) {
        viewModelScope.launch {
            repository.addBeneficiary(name, nickname, accountNumber, ifscCode)
        }
    }

    fun removeBeneficiary(beneficiary: Beneficiary) {
        viewModelScope.launch {
            repository.removeBeneficiary(beneficiary)
        }
    }
}
