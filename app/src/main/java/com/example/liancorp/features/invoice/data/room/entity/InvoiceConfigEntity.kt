package com.example.liancorp.features.invoice.data.room.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "invoice_config",
    foreignKeys = [
        ForeignKey(
            entity = StoreEntity::class,
            parentColumns = ["id"],
            childColumns = ["storeId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("storeId")]
)
data class InvoiceConfigEntity (
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val storeId: Int, //FK
    val keyword: String,
    val regex: String?
)