package com.qyrus.qbank.android.data.repository

import com.qyrus.qbank.android.data.mock.MockDataSource
import com.qyrus.qbank.android.data.model.Offer

class OfferRepository {
    fun getOffers(): List<Offer> = MockDataSource.offers

    fun getOffer(id: String): Offer? = MockDataSource.offers.find { it.id == id }
}
