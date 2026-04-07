package com.example.liancorp.features.invoice.data.room.mapper

import com.example.liancorp.features.invoice.data.room.entity.InvoiceConfigEntity
import com.example.liancorp.features.invoice.domain.model.InvoiceConfig

fun InvoiceConfigEntity.toDomain(): InvoiceConfig {
    return InvoiceConfig(
        storeId = this.storeId,
        keyword = this.keyword,
        regex = this.regex,
    );
}

fun InvoiceConfig.toEntity(): InvoiceConfigEntity {
    return InvoiceConfigEntity(
        storeId = this.storeId,
        keyword = this.keyword,
        regex = this.regex
    )
}