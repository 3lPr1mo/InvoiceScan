package com.example.liancorp.features.invoice.domain.model

data class Store(
    val id: Int,
    val name: String,
    val invoiceConfigs: List<InvoiceConfig>
)
