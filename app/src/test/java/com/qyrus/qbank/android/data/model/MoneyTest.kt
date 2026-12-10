package com.qyrus.qbank.android.data.model

import org.junit.Assert.assertEquals
import org.junit.Test

class MoneyTest {

    @Test
    fun `formats rupees without decimals`() {
        assertEquals("₹1,842,500", Money(184_250_000).formatted())
    }

    @Test
    fun `formats zero balance`() {
        assertEquals("₹0", Money(0).formatted())
    }

    @Test
    fun `unknown currency falls back to its code`() {
        assertEquals("XYZ100", Money(10_000, "XYZ").formatted())
    }
}
