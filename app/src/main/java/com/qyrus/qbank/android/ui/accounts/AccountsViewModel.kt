package com.qyrus.qbank.android.ui.accounts

import androidx.lifecycle.ViewModel
import com.qyrus.qbank.android.data.model.Account
import com.qyrus.qbank.android.data.model.Transaction
import com.qyrus.qbank.android.data.repository.AccountRepository

class AccountsViewModel(private val repository: AccountRepository) : ViewModel() {

    val accounts: List<Account> = repository.getAccounts()

    fun account(id: String): Account? = repository.getAccount(id)

    fun transactions(accountId: String): List<Transaction> = repository.getTransactions(accountId)
}
