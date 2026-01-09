package com.devper.shared.purchase

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class PurchaseOrderItemResponse(
    @SerialName("productId") val productId: String,
    @SerialName("productName") val productName: String? = null,
    @SerialName("quantity") val quantity: Int,
    @SerialName("unitCost") val unitCost: Double? = null,
    @SerialName("totalCost") val totalCost: Double? = null,
)

@Serializable
data class PurchaseOrderResponse(
    @SerialName("id") val id: String,
    @SerialName("supplierId") val supplierId: String? = null,
    @SerialName("supplierName") val supplierName: String? = null,
    @SerialName("status") val status: String,
    @SerialName("items") val items: List<PurchaseOrderItemResponse> = emptyList(),
    @SerialName("totalAmount") val totalAmount: Double? = null,
    @SerialName("approvedBy") val approvedBy: String? = null,
    @SerialName("approvedAt") val approvedAt: String? = null,
    @SerialName("receivedBy") val receivedBy: String? = null,
    @SerialName("receivedAt") val receivedAt: String? = null,
    @SerialName("createdAt") val createdAt: String? = null,
    @SerialName("updatedAt") val updatedAt: String? = null,
)

@Serializable
data class CreatePurchaseOrderRequest(
    @SerialName("supplierId") val supplierId: String,
    @SerialName("items") val items: List<PurchaseOrderItemCreateRequest>,
)

@Serializable
data class PurchaseOrderItemCreateRequest(
    @SerialName("productId") val productId: String,
    @SerialName("quantity") val quantity: Int,
    @SerialName("unitCost") val unitCost: Double,
)

@Serializable
data class UpdatePurchaseOrderItemsRequest(
    @SerialName("items") val items: List<PurchaseOrderItemCreateRequest>,
)

@Serializable
data class PurchaseOrderListResponse(
    @SerialName("total") val total: Int,
    @SerialName("purchaseOrders") val purchaseOrders: List<PurchaseOrderResponse>,
)

@Serializable
data class UpdatePurchaseOrderStatusRequest(
    @SerialName("status") val status: String,
)

@Serializable
data class MessageResponse(
    @SerialName("message") val message: String? = null,
)

