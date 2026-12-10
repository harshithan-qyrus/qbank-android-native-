package com.qyrus.qbank.android.ui.navigation

object Routes {
    const val SPLASH = "splash"
    const val ONBOARDING = "onboarding"
    const val AUTH = "auth"
    const val HOME = "home"

    const val ACCOUNTS = "accounts"
    const val ACCOUNT_DETAIL = "accounts/{accountId}"
    fun accountDetail(accountId: String) = "accounts/$accountId"

    const val TRANSFER_FORM = "transfer/form"
    const val TRANSFER_REVIEW = "transfer/review"
    const val TRANSFER_SUCCESS = "transfer/success"

    const val BENEFICIARIES = "beneficiaries"
    const val BENEFICIARY_ADD = "beneficiaries/add"

    const val CARDS = "cards"
    const val CARD_DETAIL = "cards/{cardId}"
    fun cardDetail(cardId: String) = "cards/$cardId"

    const val OFFERS = "offers"
    const val OFFER_DETAIL = "offers/{offerId}"
    fun offerDetail(offerId: String) = "offers/$offerId"

    const val NOTIFICATIONS = "notifications"
}
