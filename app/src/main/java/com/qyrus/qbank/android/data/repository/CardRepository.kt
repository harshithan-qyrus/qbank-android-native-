package com.qyrus.qbank.android.data.repository

import com.qyrus.qbank.android.data.mock.MockDataSource
import com.qyrus.qbank.android.data.model.Card

class CardRepository {
    fun getCards(): List<Card> = MockDataSource.cards

    fun getCard(id: String): Card? = MockDataSource.cards.find { it.id == id }
}
