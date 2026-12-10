package com.qyrus.qbank.android.ui.cards

import androidx.lifecycle.ViewModel
import com.qyrus.qbank.android.data.model.Card
import com.qyrus.qbank.android.data.repository.CardRepository

class CardsViewModel(private val repository: CardRepository) : ViewModel() {
    val cards: List<Card> = repository.getCards()
    fun card(id: String): Card? = repository.getCard(id)
}
