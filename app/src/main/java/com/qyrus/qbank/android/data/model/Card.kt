package com.qyrus.qbank.android.data.model

enum class CardNetwork { VISA, MASTERCARD, RUPAY }

data class Card(
    val id: String,
    val name: String,
    val lastFour: String,
    val network: CardNetwork,
    val expiry: String,
    val status: String,
    val frozen: Boolean,
    val availableLimit: Money,
)
