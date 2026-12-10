package com.qyrus.qbank.android.data.model

enum class AccountType { SAVINGS, CURRENT, SALARY }

data class Account(
    val id: String,
    val name: String,
    val type: AccountType,
    val maskedNumber: String,
    val availableBalance: Money,
    val ledgerBalance: Money,
    val status: String = "ACTIVE",
)

data class Transaction(
    val id: String,
    val accountId: String,
    val title: String,
    val timestamp: String,
    val amount: Money,
    val direction: TransactionDirection,
    val category: String = "General",
)

enum class TransactionDirection { CREDIT, DEBIT }
