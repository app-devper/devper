package com.devper.shared.attribute

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class AttributeResponse(
    @SerialName("id") val id: String,
    @SerialName("value") val value: String,
    @SerialName("attributeName") val attributeName: String,
    @SerialName("role") val role: String? = null,
    @SerialName("system") val system: String? = null,
    @SerialName("createdAt") val createdAt: String? = null,
    @SerialName("updatedAt") val updatedAt: String? = null,
)

@Serializable
data class AttributeRequest(
    @SerialName("value") val value: String,
    @SerialName("attributeName") val attributeName: String,
    @SerialName("role") val role: String? = null,
    @SerialName("system") val system: String? = null,
)

@Serializable
data class AttributeListResponse(
    @SerialName("total") val total: Int,
    @SerialName("page") val page: Int,
    @SerialName("pageSize") val pageSize: Int,
    @SerialName("items") val items: List<AttributeResponse>,
)

