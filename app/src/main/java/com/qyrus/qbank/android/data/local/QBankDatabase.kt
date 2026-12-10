package com.qyrus.qbank.android.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [BeneficiaryEntity::class], version = 1, exportSchema = false)
abstract class QBankDatabase : RoomDatabase() {
    abstract fun beneficiaryDao(): BeneficiaryDao

    companion object {
        @Volatile private var instance: QBankDatabase? = null

        fun getInstance(context: Context): QBankDatabase =
            instance ?: synchronized(this) {
                instance ?: Room.databaseBuilder(context, QBankDatabase::class.java, "qbank.db")
                    .build()
                    .also { instance = it }
            }
    }
}
