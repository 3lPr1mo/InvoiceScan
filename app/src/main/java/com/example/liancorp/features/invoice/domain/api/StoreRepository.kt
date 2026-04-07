package com.example.liancorp.features.invoice.domain.api

interface StoreRepository {
    suspend fun createStore(name: String): Long
    suspend fun existsByName(name: String): Boolean
}