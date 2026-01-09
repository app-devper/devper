package com.devper.shared.regulatory

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class RegulatorySaleLogResponse(
    @SerialName("id") val id: String,
    @SerialName("saleId") val saleId: String,
    @SerialName("productId") val productId: String,
    @SerialName("quantity") val quantity: Int,
    @SerialName("hazardous") val hazardous: Boolean? = null,
    @SerialName("reportable") val reportable: Boolean? = null,
    @SerialName("createdAt") val createdAt: String? = null,
)

@Serializable
data class RegulatorySaleLogListResponse(
    @SerialName("total") val total: Int,
    @SerialName("logs") val logs: List<RegulatorySaleLogResponse>,
)

