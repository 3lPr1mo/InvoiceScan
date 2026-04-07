package com.example.liancorp.features.invoice.data.room.repository

import com.example.liancorp.features.invoice.data.room.dao.StoreWithConfigDao
import com.example.liancorp.features.invoice.data.room.entity.StoreEntity
import com.example.liancorp.features.invoice.data.room.mapper.toEntity
import com.example.liancorp.features.invoice.domain.api.StoreAggregateRepository
import com.example.liancorp.features.invoice.domain.model.InvoiceConfig

class StoreAggregateRepositoryImp (
    private val dao: StoreWithConfigDao
) : StoreAggregateRepository {

    override suspend fun createStoreWithConfig(storeName: String, config: InvoiceConfig) {
        dao.createStoreWithConfig(
            StoreEntity(name = storeName),
            config.toEntity()
        )
    }

}