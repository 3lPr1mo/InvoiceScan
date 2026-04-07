package com.example.liancorp.features.invoice.data.room.repository

import com.example.liancorp.features.invoice.data.room.dao.InvoiceConfigDao
import com.example.liancorp.features.invoice.data.room.mapper.toEntity
import com.example.liancorp.features.invoice.domain.api.InvoiceConfigRepository
import com.example.liancorp.features.invoice.domain.model.InvoiceConfig

class InvoiceConfigRepositoryImp(
    private val dao: InvoiceConfigDao
) : InvoiceConfigRepository {

    override suspend fun createConfig(config: InvoiceConfig) {
        dao.insert(config.toEntity())
    }

}