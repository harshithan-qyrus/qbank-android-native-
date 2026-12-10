package com.qyrus.qbank.android.data.model

data class Notification(
    val id: String,
    val title: String,
    val message: String,
    val timestamp: String,
    val read: Boolean = false,
)
