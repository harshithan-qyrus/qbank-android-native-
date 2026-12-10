package com.qyrus.qbank.android.ui.offers

import androidx.lifecycle.ViewModel
import com.qyrus.qbank.android.data.model.Offer
import com.qyrus.qbank.android.data.repository.OfferRepository

class OffersViewModel(private val repository: OfferRepository) : ViewModel() {
    val offers: List<Offer> = repository.getOffers()
    fun offer(id: String): Offer? = repository.getOffer(id)
}
