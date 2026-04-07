package com.example.liancorp.features.invoice.domain.model

import java.math.BigInteger

data class Invoice (
    val storeName: String,
    val items: List<Item>,
    val subtotal: BigInteger,
    val tax: Int,
    val total: BigInteger
)

data class Item(
    val name: String,
    val quantity: Int,
    val price: BigInteger,
)