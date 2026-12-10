package com.qyrus.qbank.android.data.model

data class Beneficiary(
    val id: String,
    val name: String,
    val nickname: String,
    val maskedAccountNumber: String,
    val ifscCode: String,
    val verified: Boolean,
)
