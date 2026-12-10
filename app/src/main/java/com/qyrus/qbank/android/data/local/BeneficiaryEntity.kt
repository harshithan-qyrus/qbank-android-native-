package com.qyrus.qbank.android.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.qyrus.qbank.android.data.model.Beneficiary

@Entity(tableName = "beneficiaries")
data class BeneficiaryEntity(
    @PrimaryKey val id: String,
    val name: String,
    val nickname: String,
    val maskedAccountNumber: String,
    val ifscCode: String,
    val verified: Boolean,
)

fun BeneficiaryEntity.toDomain() = Beneficiary(
    id = id,
    name = name,
    nickname = nickname,
    maskedAccountNumber = maskedAccountNumber,
    ifscCode = ifscCode,
    verified = verified,
)

fun Beneficiary.toEntity() = BeneficiaryEntity(
    id = id,
    name = name,
    nickname = nickname,
    maskedAccountNumber = maskedAccountNumber,
    ifscCode = ifscCode,
    verified = verified,
)
