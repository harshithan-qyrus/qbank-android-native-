package com.qyrus.qbank.android.data.model

data class TransferDraft(
    val sourceAccountId: String? = null,
    val beneficiaryId: String? = null,
    val amountMinor: Long? = null,
    val note: String = "",
)

data class TransferReceipt(
    val referenceId: String,
    val sourceAccountId: String,
    val beneficiaryId: String,
    val amount: Money,
    val note: String,
    val completedAt: String,
)
