package com.example.liancorp.features.invoice.domain.api

import com.example.liancorp.features.invoice.domain.model.InvoiceConfig

interface StoreAggregateRepository {
    suspend fun createStoreWithConfig(
        storeName: String,
        config: InvoiceConfig
    )
}