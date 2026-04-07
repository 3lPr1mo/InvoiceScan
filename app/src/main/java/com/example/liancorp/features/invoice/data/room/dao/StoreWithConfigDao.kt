package com.example.liancorp.features.invoice.data.room.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Transaction
import com.example.liancorp.features.invoice.data.room.entity.InvoiceConfigEntity
import com.example.liancorp.features.invoice.data.room.entity.StoreEntity

@Dao
interface StoreWithConfigDao {
    @Transaction
    suspend fun createStoreWithConfig(
        store: StoreEntity,
        config: InvoiceConfigEntity
    ) {
        val storeId = insertStore(store)
        insertConfig(config.copy(storeId = storeId.toInt()))
    }

    @Insert
    suspend fun insertStore(store: StoreEntity) : Long

    @Insert
    suspend fun insertConfig(config: InvoiceConfigEntity)
}