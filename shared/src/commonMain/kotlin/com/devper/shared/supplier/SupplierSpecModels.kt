package com.devper.shared.supplier

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class SupplierResponse(
    @SerialName("id") val id: String,
    @SerialName("name") val name: String,
    @SerialName("contactPerson") val contactPerson: String? = null,
    @SerialName("phone") val phone: String? = null,
    @SerialName("email") val email: String? = null,
    @SerialName("address") val address: String? = null,
    @SerialName("createdAt") val createdAt: String? = null,
    @SerialName("updatedAt") val updatedAt: String? = null,
)

@Serializable
data class SupplierListResponse(
    @SerialName("total") val total: Int,
    @SerialName("suppliers") val suppliers: List<SupplierResponse>,
)

@Serializable
data class CreateSupplierRequest(
    @SerialName("name") val name: String,
    @SerialName("contactPerson") val contactPerson: String? = null,
    @SerialName("phone") val phone: String,
    @SerialName("email") val email: String? = null,
    @SerialName("address") val address: String? = null,
)

@Serializable
data class UpdateSupplierRequest(
    @SerialName("name") val name: String? = null,
    @SerialName("contactPerson") val contactPerson: String? = null,
    @SerialName("phone") val phone: String? = null,
    @SerialName("email") val email: String? = null,
    @SerialName("address") val address: String? = null,
)

@Serializable
data class SupplierMessageResponse(
    @SerialName("message") val message: String? = null,
)

