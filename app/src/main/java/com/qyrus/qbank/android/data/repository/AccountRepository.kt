package com.qyrus.qbank.android.data.repository

import com.qyrus.qbank.android.data.mock.MockDataSource
import com.qyrus.qbank.android.data.model.Account
import com.qyrus.qbank.android.data.model.Transaction

class AccountRepository {
    fun getAccounts(): List<Account> = MockDataSource.accounts

    fun getAccount(id: String): Account? = MockDataSource.accounts.find { it.id == id }

    fun getTransactions(accountId: String): List<Transaction> =
        MockDataSource.transactions.filter { it.accountId == accountId }

    fun getAllTransactions(): List<Transaction> = MockDataSource.transactions
}
