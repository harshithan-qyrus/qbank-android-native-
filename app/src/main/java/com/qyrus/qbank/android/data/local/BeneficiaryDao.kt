package com.qyrus.qbank.android.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface BeneficiaryDao {
    @Query("SELECT * FROM beneficiaries ORDER BY name ASC")
    fun observeAll(): Flow<List<BeneficiaryEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(beneficiary: BeneficiaryEntity)

    @Delete
    suspend fun delete(beneficiary: BeneficiaryEntity)

    @Query("DELETE FROM beneficiaries WHERE id = :id")
    suspend fun deleteById(id: String)

    @Query("SELECT COUNT(*) FROM beneficiaries")
    suspend fun count(): Int
}
