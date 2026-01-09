package com.devper.shared.health

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class HealthStatusResponse(
    @SerialName("status") val status: String,
)

