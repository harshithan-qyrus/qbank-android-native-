package com.qyrus.qbank.android.data.repository

import com.qyrus.qbank.android.data.model.Money
import com.qyrus.qbank.android.data.model.TransferDraft
import com.qyrus.qbank.android.data.model.TransferReceipt
import kotlinx.coroutines.delay
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.UUID

class TransferRepository {

    suspend fun submit(draft: TransferDraft): Result<TransferReceipt> {
        val sourceAccountId = draft.sourceAccountId
        val beneficiaryId = draft.beneficiaryId
        val amountMinor = draft.amountMinor
        if (sourceAccountId == null || beneficiaryId == null || amountMinor == null || amountMinor <= 0) {
            return Result.failure(IllegalArgumentException("Choose a source, a beneficiary, and a positive amount."))
        }
        delay(900)
        val receipt = TransferReceipt(
            referenceId = "TXN${UUID.randomUUID().toString().take(8).uppercase()}",
            sourceAccountId = sourceAccountId,
            beneficiaryId = beneficiaryId,
            amount = Money(amountMinor),
            note = draft.note,
            completedAt = SimpleDateFormat("dd MMM yyyy, hh:mm a", Locale.getDefault()).format(Date()),
        )
        return Result.success(receipt)
    }
}
