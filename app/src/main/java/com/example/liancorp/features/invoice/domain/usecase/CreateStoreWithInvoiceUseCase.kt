package com.example.liancorp.features.invoice.domain.usecase

import com.example.liancorp.features.invoice.domain.api.InvoiceConfigRepository
import com.example.liancorp.features.invoice.domain.api.StoreAggregateRepository
import com.example.liancorp.features.invoice.domain.api.StoreRepository
import com.example.liancorp.features.invoice.domain.constants.ExceptionConstants
import com.example.liancorp.features.invoice.domain.constants.GeneralConstants
import com.example.liancorp.features.invoice.domain.model.InvoiceConfig
import com.example.liancorp.features.invoice.domain.params.CreateStoreWithInvoiceConfigParams

class CreateStoreWithInvoiceUseCase (
    private val storeRepository: StoreRepository,
    private val storeAggregateRepository: StoreAggregateRepository
) {
    suspend operator fun invoke(params: CreateStoreWithInvoiceConfigParams) {

        val normalized = params.storeName.trim().uppercase()

        require(params.storeName.isNotBlank()) {
            GeneralConstants.STORE_NAME_MUST_BE_NOT_BLANK
        }

        require(params.keyword.isNotBlank()) {
            GeneralConstants.KEYWORD_MUST_BE_NOT_BLANK
        }

        val exists = storeRepository.existsByName(params.storeName)
        if (exists) {
           throw Exception(ExceptionConstants.STORE_ALREADY_EXISTS)
        }

        storeAggregateRepository.createStoreWithConfig(
            normalized,
            InvoiceConfig(
                storeId = 0,
                keyword = params.keyword,
                regex = params.regex,
            )
        )

    }
}