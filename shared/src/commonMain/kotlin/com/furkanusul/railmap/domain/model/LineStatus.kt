package com.furkanusul.railmap.domain.model

import kotlinx.serialization.Serializable

@Serializable
public enum class ServiceState {
    ACTIVE,
    CLOSED
}

@Serializable
data class LineStatus(
    val lineCode: String,
    val state: ServiceState,
    val frequencyMinutes: Int,
    val statusMessage: String,
    val operatingHoursDescription: String
)
