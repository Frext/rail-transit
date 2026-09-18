package com.furkanusul.railmap.domain.model

import kotlinx.serialization.Serializable

@Serializable
data class Station(
    val id: String,
    val name: String,
    val latitude: Double,
    val longitude: Double,
    val lines: List<String>,
    val isTransferHub: Boolean = false,
    val isAccessible: Boolean = true,
    val district: String = "İstanbul"
)
