package com.example.liancorp.features.invoice.domain.api

import com.example.liancorp.features.invoice.domain.model.InvoiceConfig

interface InvoiceConfigRepository {
    suspend fun createConfig(config: InvoiceConfig)
}