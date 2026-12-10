package com.qyrus.qbank.android.ui.insights

import androidx.lifecycle.ViewModel
import com.qyrus.qbank.android.data.model.Money
import com.qyrus.qbank.android.data.model.TransactionDirection
import com.qyrus.qbank.android.data.repository.AccountRepository

data class CategorySpend(val category: String, val total: Money)

class InsightsViewModel(private val repository: AccountRepository) : ViewModel() {

    val categorySpend: List<CategorySpend> = repository.getAllTransactions()
        .filter { it.direction == TransactionDirection.DEBIT }
        .groupBy { it.category }
        .map { (category, transactions) -> CategorySpend(category, Money(transactions.sumOf { it.amount.minorUnits })) }
        .sortedByDescending { it.total.minorUnits }
}
