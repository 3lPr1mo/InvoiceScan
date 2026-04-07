package com.example.liancorp.features.invoice.data.room.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "store")
data class StoreEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val name: String,
)
