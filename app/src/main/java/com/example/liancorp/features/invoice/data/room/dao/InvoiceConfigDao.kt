package com.example.liancorp.features.invoice.data.room.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import com.example.liancorp.features.invoice.data.room.entity.InvoiceConfigEntity

@Dao
interface InvoiceConfigDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(config: InvoiceConfigEntity)
}