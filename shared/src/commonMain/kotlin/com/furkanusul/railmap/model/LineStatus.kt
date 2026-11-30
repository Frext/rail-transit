package com.furkanusul.railmap.model

import kotlinx.serialization.Serializable

@Serializable
public enum class ServiceState {
    ACTIVE,
    INACTIVE
}

@Serializable
data class LineStatus(
    val lineCode: String,
    val state: ServiceState,
    val statusMessage: String,
    val operatingHoursDescription: String
)
