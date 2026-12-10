package com.qyrus.qbank.android.data.repository

import com.qyrus.qbank.android.data.local.BeneficiaryDao
import com.qyrus.qbank.android.data.local.toDomain
import com.qyrus.qbank.android.data.local.toEntity
import com.qyrus.qbank.android.data.model.Beneficiary
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.util.UUID

class BeneficiaryRepository(private val dao: BeneficiaryDao) {

    val beneficiaries: Flow<List<Beneficiary>> = dao.observeAll().map { list -> list.map { it.toDomain() } }

    suspend fun seedIfEmpty() {
        if (dao.count() > 0) return
        val seeds = listOf(
            Beneficiary("ben-1", "Ritika Malhotra", "Ritika", "XXXX 2290", "QBIN0001122", true),
            Beneficiary("ben-2", "Owen D'Souza", "Owen", "XXXX 5541", "QBIN0004477", true),
            Beneficiary("ben-3", "Farah Khan", "Farah", "XXXX 8812", "QBIN0009981", false),
        )
        seeds.forEach { dao.insert(it.toEntity()) }
    }

    suspend fun addBeneficiary(name: String, nickname: String, accountNumber: String, ifscCode: String) {
        val beneficiary = Beneficiary(
            id = "ben-${UUID.randomUUID()}",
            name = name,
            nickname = nickname.ifBlank { name.split(" ").first() },
            maskedAccountNumber = "XXXX ${accountNumber.takeLast(4)}",
            ifscCode = ifscCode,
            verified = false,
        )
        dao.insert(beneficiary.toEntity())
    }

    suspend fun removeBeneficiary(beneficiary: Beneficiary) {
        dao.delete(beneficiary.toEntity())
    }
}
