package com.qyrus.qbank.android.data.model

import java.text.NumberFormat
import java.util.Locale

data class Money(val minorUnits: Long, val currency: String = "INR") {
    fun formatted(): String {
        val whole = minorUnits / 100
        val symbol = when (currency) {
            "INR" -> "₹"
            "USD" -> "$"
            else -> currency
        }
        val formatter = NumberFormat.getNumberInstance(Locale.US).apply { maximumFractionDigits = 0 }
        return "$symbol${formatter.format(whole)}"
    }
}
