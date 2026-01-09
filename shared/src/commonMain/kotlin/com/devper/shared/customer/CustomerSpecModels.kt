package com.devper.shared.customer

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class CustomerResponse(
    @SerialName("id") val id: String,
    @SerialName("name") val name: String,
    @SerialName("phone") val phone: String,
    @SerialName("email") val email: String? = null,
    @SerialName("address") val address: String? = null,
    @SerialName("dateOfBirth") val dateOfBirth: String? = null,
    @SerialName("membershipLevel") val membershipLevel: String? = null,
    @SerialName("loyaltyPoints") val loyaltyPoints: Int? = null,
    @SerialName("createdAt") val createdAt: String? = null,
    @SerialName("updatedAt") val updatedAt: String? = null,
)

@Serializable
data class CustomerListResponse(
    @SerialName("total") val total: Int,
    @SerialName("page") val page: Int? = null,
    @SerialName("limit") val limit: Int? = null,
    @SerialName("customers") val customers: List<CustomerResponse>,
)

@Serializable
data class CreateCustomerRequest(
    @SerialName("name") val name: String,
    @SerialName("phone") val phone: String,
    @SerialName("email") val email: String? = null,
    @SerialName("address") val address: String? = null,
    @SerialName("dateOfBirth") val dateOfBirth: String? = null,
)

@Serializable
data class UpdateCustomerRequest(
    @SerialName("name") val name: String? = null,
    @SerialName("phone") val phone: String? = null,
    @SerialName("email") val email: String? = null,
    @SerialName("address") val address: String? = null,
    @SerialName("dateOfBirth") val dateOfBirth: String? = null,
    @SerialName("membershipLevel") val membershipLevel: String? = null,
)

@Serializable
data class LoyaltyTransactionResponse(
    @SerialName("id") val id: String,
    @SerialName("customerId") val customerId: String,
    @SerialName("type") val type: String,
    @SerialName("points") val points: Int,
    @SerialName("description") val description: String? = null,
    @SerialName("createdAt") val createdAt: String? = null,
    @SerialName("referenceId") val referenceId: String? = null,
)

@Serializable
data class LoyaltyHistoryResponse(
    @SerialName("total") val total: Int,
    @SerialName("page") val page: Int? = null,
    @SerialName("limit") val limit: Int? = null,
    @SerialName("transactions") val transactions: List<LoyaltyTransactionResponse>,
    @SerialName("pendingReversals") val pendingReversals: Int? = null,
)

@Serializable
data class LoyaltyAccrualRequest(
    @SerialName("points") val points: Int,
    @SerialName("description") val description: String,
    @SerialName("referenceId") val referenceId: String? = null,
)

@Serializable
data class LoyaltyRedemptionRequest(
    @SerialName("points") val points: Int,
    @SerialName("description") val description: String,
    @SerialName("referenceId") val referenceId: String? = null,
)

@Serializable
data class DeleteCustomerResponse(
    @SerialName("message") val message: String? = null,
)
