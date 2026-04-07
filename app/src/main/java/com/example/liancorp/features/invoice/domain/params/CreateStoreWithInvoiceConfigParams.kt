package com.example.liancorp.features.invoice.domain.params

data class CreateStoreWithInvoiceConfigParams(
    val storeName: String,
    val keyword: String,
    val regex: String?
)