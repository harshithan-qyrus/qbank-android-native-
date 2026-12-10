package com.qyrus.qbank.android.data.model

data class Offer(
    val id: String,
    val title: String,
    val merchantName: String,
    val description: String,
    val savings: Money,
    val expiresOn: String,
)
