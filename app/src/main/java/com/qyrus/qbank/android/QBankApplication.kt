package com.qyrus.qbank.android

import android.app.Application
import com.qyrus.qbank.android.data.local.QBankDatabase
import com.qyrus.qbank.android.data.prefs.SessionPreferences
import com.qyrus.qbank.android.data.repository.AccountRepository
import com.qyrus.qbank.android.data.repository.AuthRepository
import com.qyrus.qbank.android.data.repository.BeneficiaryRepository
import com.qyrus.qbank.android.data.repository.CardRepository
import com.qyrus.qbank.android.data.repository.NotificationRepository
import com.qyrus.qbank.android.data.repository.OfferRepository
import com.qyrus.qbank.android.data.repository.TransferRepository

class QBankApplication : Application() {

    val sessionPreferences by lazy { SessionPreferences(this) }
    val authRepository by lazy { AuthRepository(sessionPreferences) }
    val accountRepository by lazy { AccountRepository() }
    val cardRepository by lazy { CardRepository() }
    val offerRepository by lazy { OfferRepository() }
    val notificationRepository by lazy { NotificationRepository() }
    val transferRepository by lazy { TransferRepository() }
    val beneficiaryRepository by lazy { BeneficiaryRepository(QBankDatabase.getInstance(this).beneficiaryDao()) }
}
