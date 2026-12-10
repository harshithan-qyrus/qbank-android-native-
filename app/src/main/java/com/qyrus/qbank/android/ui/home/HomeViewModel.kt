package com.qyrus.qbank.android.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.qyrus.qbank.android.data.model.Account
import com.qyrus.qbank.android.data.model.Money
import com.qyrus.qbank.android.data.model.User
import com.qyrus.qbank.android.data.repository.AccountRepository
import com.qyrus.qbank.android.data.repository.AuthRepository
import com.qyrus.qbank.android.data.repository.CardRepository
import com.qyrus.qbank.android.data.repository.OfferRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

data class HomeUiState(
    val user: User? = null,
    val totalBalance: Money = Money(0),
    val accounts: List<Account> = emptyList(),
    val cardCount: Int = 0,
    val offerCount: Int = 0,
    val signedOut: Boolean = false,
)

class HomeViewModel(
    private val authRepository: AuthRepository,
    accountRepository: AccountRepository,
    cardRepository: CardRepository,
    offerRepository: OfferRepository,
) : ViewModel() {

    private val accounts = accountRepository.getAccounts()
    private val cardCount = cardRepository.getCards().size
    private val offerCount = offerRepository.getOffers().size

    private val _uiState = MutableStateFlow(
        HomeUiState(
            totalBalance = Money(accounts.sumOf { it.availableBalance.minorUnits }),
            accounts = accounts,
            cardCount = cardCount,
            offerCount = offerCount,
        ),
    )
    val uiState: StateFlow<HomeUiState> = _uiState

    init {
        viewModelScope.launch {
            authRepository.currentUser.collect { user ->
                _uiState.value = _uiState.value.copy(user = user)
            }
        }
    }

    fun signOut() {
        viewModelScope.launch {
            authRepository.signOut()
            _uiState.value = _uiState.value.copy(signedOut = true)
        }
    }
}
