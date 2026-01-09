package com.devper.shared.promotion

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ExpiryAlertResponse(
    @SerialName("id") val id: String,
    @SerialName("productId") val productId: String,
    @SerialName("productName") val productName: String? = null,
    @SerialName("lotNumber") val lotNumber: String? = null,
    @SerialName("expiryDate") val expiryDate: String? = null,
    @SerialName("daysRemaining") val daysRemaining: Int? = null,
    @SerialName("status") val status: String,
    @SerialName("createdAt") val createdAt: String? = null,
)

@Serializable
data class ExpiryAlertListResponse(
    @SerialName("total") val total: Int,
    @SerialName("alerts") val alerts: List<ExpiryAlertResponse>,
)

@Serializable
data class ResolveExpiryAlertResponse(
    @SerialName("message") val message: String? = null,
)

