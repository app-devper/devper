package com.devper.shared.promotion

import com.devper.shared.product.PromotionResponse
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class CreatePromotionSpecRequest(
    @SerialName("name") val name: String,
    @SerialName("description") val description: String? = null,
    @SerialName("type") val type: String,
    @SerialName("discountPercent") val discountPercent: Double? = null,
    @SerialName("buyQuantity") val buyQuantity: Int? = null,
    @SerialName("getQuantity") val getQuantity: Int? = null,
    @SerialName("applicableProducts") val applicableProducts: List<String>? = null,
    @SerialName("startDate") val startDate: String,
    @SerialName("endDate") val endDate: String,
)

@Serializable
data class UpdatePromotionRequest(
    @SerialName("name") val name: String? = null,
    @SerialName("description") val description: String? = null,
    @SerialName("type") val type: String? = null,
    @SerialName("discountPercent") val discountPercent: Double? = null,
    @SerialName("buyQuantity") val buyQuantity: Int? = null,
    @SerialName("getQuantity") val getQuantity: Int? = null,
    @SerialName("applicableProducts") val applicableProducts: List<String>? = null,
    @SerialName("startDate") val startDate: String? = null,
    @SerialName("endDate") val endDate: String? = null,
)

@Serializable
data class PromotionListResponse(
    @SerialName("total") val total: Int,
    @SerialName("promotions") val promotions: List<PromotionResponse>,
)

