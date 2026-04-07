package com.example.liancorp.features.invoice.data.room.entity

import androidx.room.Embedded
import androidx.room.Relation

data class StoreWithInvoiceConfig(
    @Embedded val store: StoreEntity,

    @Relation(
        parentColumn = "id",
        entityColumn = "storeId",
    )
    val invoiceConfigs: List<InvoiceConfigEntity>
)
