package com.devper.shared.inventory

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class StockMovementResponse(
    @SerialName("id") val id: String,
    @SerialName("productId") val productId: String,
    @SerialName("productName") val productName: String? = null,
    @SerialName("type") val type: String,
    @SerialName("quantity") val quantity: Int,
    @SerialName("unitCost") val unitCost: Double? = null,
    @SerialName("totalCost") val totalCost: Double? = null,
    @SerialName("referenceId") val referenceId: String? = null,
    @SerialName("createdAt") val createdAt: String? = null,
)

@Serializable
data class StockMovementListResponse(
    @SerialName("total") val total: Int,
    @SerialName("movements") val movements: List<StockMovementResponse>,
)

@Serializable
data class RecordStockMovementRequest(
    @SerialName("productId") val productId: String,
    @SerialName("type") val type: String,
    @SerialName("quantity") val quantity: Int,
    @SerialName("unitCost") val unitCost: Double? = null,
    @SerialName("referenceId") val referenceId: String? = null,
)

@Serializable
data class StockLevelResponse(
    @SerialName("productId") val productId: String,
    @SerialName("productName") val productName: String? = null,
    @SerialName("currentStock") val currentStock: Int? = null,
    @SerialName("reorderLevel") val reorderLevel: Int? = null,
    @SerialName("unit") val unit: String? = null,
)

@Serializable
data class StockLevelListResponse(
    @SerialName("products") val products: List<StockLevelResponse>,
)

@Serializable
data class SalesReportItemResponse(
    @SerialName("date") val date: String,
    @SerialName("totalSales") val totalSales: Double? = null,
    @SerialName("totalTransactions") val totalTransactions: Int? = null,
    @SerialName("totalItemsSold") val totalItemsSold: Int? = null,
    @SerialName("totalDiscount") val totalDiscount: Double? = null,
    @SerialName("totalTax") val totalTax: Double? = null,
    @SerialName("netRevenue") val netRevenue: Double? = null,
)

@Serializable
data class ProfitReportItemResponse(
    @SerialName("date") val date: String,
    @SerialName("totalRevenue") val totalRevenue: Double? = null,
    @SerialName("totalCost") val totalCost: Double? = null,
    @SerialName("grossProfit") val grossProfit: Double? = null,
    @SerialName("marginPercent") val marginPercent: Double? = null,
)

