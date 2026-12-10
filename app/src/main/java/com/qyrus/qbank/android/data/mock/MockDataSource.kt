package com.qyrus.qbank.android.data.mock

import com.qyrus.qbank.android.data.model.Account
import com.qyrus.qbank.android.data.model.AccountType
import com.qyrus.qbank.android.data.model.Card
import com.qyrus.qbank.android.data.model.CardNetwork
import com.qyrus.qbank.android.data.model.Money
import com.qyrus.qbank.android.data.model.Notification
import com.qyrus.qbank.android.data.model.Offer
import com.qyrus.qbank.android.data.model.Transaction
import com.qyrus.qbank.android.data.model.TransactionDirection

data class DemoPersona(val name: String, val email: String, val password: String, val phone: String)

object MockDataSource {

    val demoPersonas = listOf(
        DemoPersona("Asha Rao", "asha@qbank.demo", "qbank123", "9876543210"),
        DemoPersona("Vikram Shah", "vikram@qbank.demo", "qbank123", "9123456780"),
    )

    val accounts = listOf(
        Account(
            id = "acc-savings-01",
            name = "Primary Savings",
            type = AccountType.SAVINGS,
            maskedNumber = "XXXX 4821",
            availableBalance = Money(18_42500),
            ledgerBalance = Money(18_69000),
        ),
        Account(
            id = "acc-current-01",
            name = "Business Current",
            type = AccountType.CURRENT,
            maskedNumber = "XXXX 7790",
            availableBalance = Money(5_63200),
            ledgerBalance = Money(5_63200),
        ),
        Account(
            id = "acc-salary-01",
            name = "Salary Account",
            type = AccountType.SALARY,
            maskedNumber = "XXXX 1134",
            availableBalance = Money(9_02000),
            ledgerBalance = Money(9_02000),
        ),
    )

    val transactions = listOf(
        Transaction("txn-1", "acc-savings-01", "Grocery Mart", "Today, 9:14 AM", Money(142000), TransactionDirection.DEBIT),
        Transaction("txn-2", "acc-savings-01", "Salary credit", "Yesterday", Money(9_00000), TransactionDirection.CREDIT),
        Transaction("txn-3", "acc-savings-01", "Electricity bill", "2 days ago", Money(210000), TransactionDirection.DEBIT),
        Transaction("txn-4", "acc-current-01", "Vendor payout", "3 days ago", Money(1_20000), TransactionDirection.DEBIT),
        Transaction("txn-5", "acc-salary-01", "Monthly salary", "5 days ago", Money(9_02000), TransactionDirection.CREDIT),
    )

    val cards = listOf(
        Card(
            id = "card-01",
            name = "QBank Platinum Debit",
            lastFour = "4821",
            network = CardNetwork.VISA,
            expiry = "08/28",
            status = "ACTIVE",
            frozen = false,
            availableLimit = Money(2_00000),
        ),
        Card(
            id = "card-02",
            name = "QBank Rewards Credit",
            lastFour = "7790",
            network = CardNetwork.MASTERCARD,
            expiry = "11/27",
            status = "ACTIVE",
            frozen = false,
            availableLimit = Money(5_50000),
        ),
    )

    val offers = listOf(
        Offer(
            id = "offer-01",
            title = "10% off on dining",
            merchantName = "TastyBites",
            description = "Get 10% instant savings when you pay with any QBank card at participating restaurants.",
            savings = Money(15000),
            expiresOn = "31 Dec 2026",
        ),
        Offer(
            id = "offer-02",
            title = "Flat ₹500 cashback",
            merchantName = "TravelEase",
            description = "Book flights or hotels and receive flat cashback credited within 7 days.",
            savings = Money(50000),
            expiresOn = "15 Jan 2027",
        ),
        Offer(
            id = "offer-03",
            title = "5% off electronics",
            merchantName = "GadgetHub",
            description = "Save on the latest electronics when you check out using QPay.",
            savings = Money(80000),
            expiresOn = "20 Dec 2026",
        ),
    )

    val notifications = listOf(
        Notification(
            id = "notif-1",
            title = "Salary credited",
            message = "₹9,02,000 was credited to your Salary Account.",
            timestamp = "Today, 9:00 AM",
            read = false,
        ),
        Notification(
            id = "notif-2",
            title = "New offer available",
            message = "Flat ₹500 cashback on your next TravelEase booking.",
            timestamp = "Yesterday",
            read = false,
        ),
        Notification(
            id = "notif-3",
            title = "Card payment due",
            message = "Your QBank Rewards Credit bill is due in 3 days.",
            timestamp = "2 days ago",
            read = true,
        ),
    )
}
