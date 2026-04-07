package com.example.liancorp.features.invoice.domain.model

data class InvoiceConfig (
    val storeId: Int,
    val keyword: String,
    val regex: String?
)