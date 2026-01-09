package com.devper.shared.product

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

// Models generated from products.yml spec (separate from existing ProductResponse to avoid breaking current mapping)
@Serializable
data class ProductSpecResponse(
    @SerialName("id") val id: String,
    @SerialName("name") val name: String,
    @SerialName("sku") val sku: String? = null,
    @SerialName("barcode") val barcode: String? = null,
    @SerialName("category") val category: String? = null,
    @SerialName("manufacturer") val manufacturer: String? = null,
    @SerialName("lotNumber") val lotNumber: String? = null,
    @SerialName("expiryDate") val expiryDate: String? = null,
    @SerialName("price") val price: Double? = null,
    @SerialName("stock") val stock: Int? = null,
    @SerialName("unit") val unit: String? = null,
    @SerialName("label") val label: ProductLabelResponse? = null,
    @SerialName("promotions") val promotions: List<PromotionResponse>? = null,
    @SerialName("createdAt") val createdAt: String? = null,
    @SerialName("updatedAt") val updatedAt: String? = null,
)

@Serializable
data class ProductLabelResponse(
    @SerialName("title") val title: String? = null,
    @SerialName("instructions") val instructions: String? = null,
    @SerialName("warnings") val warnings: String? = null,
    @SerialName("storage") val storage: String? = null,
)

@Serializable
data class PromotionResponse(
    @SerialName("id") val id: String,
    @SerialName("name") val name: String,
    @SerialName("description") val description: String? = null,
    @SerialName("type") val type: String,
    @SerialName("discountPercent") val discountPercent: Double? = null,
    @SerialName("buyQuantity") val buyQuantity: Int? = null,
    @SerialName("getQuantity") val getQuantity: Int? = null,
    @SerialName("applicableProducts") val applicableProducts: List<String>? = null,
    @SerialName("startDate") val startDate: String? = null,
    @SerialName("endDate") val endDate: String? = null,
    @SerialName("isActive") val isActive: Boolean? = null,
    @SerialName("createdAt") val createdAt: String? = null,
    @SerialName("updatedAt") val updatedAt: String? = null,
)

@Serializable
data class StockAdjustmentRequest(
    @SerialName("quantity") val quantity: Int,
    @SerialName("type") val type: String, // INCREASE, DECREASE, SET
)

@Serializable
data class CreatePromotionRequest(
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
data class CreateProductSpecRequest(
    @SerialName("name") val name: String,
    @SerialName("sku") val sku: String? = null,
    @SerialName("barcode") val barcode: String? = null,
    @SerialName("category") val category: String? = null,
    @SerialName("manufacturer") val manufacturer: String? = null,
    @SerialName("lotNumber") val lotNumber: String? = null,
    @SerialName("expiryDate") val expiryDate: String? = null,
    @SerialName("price") val price: Double? = null,
    @SerialName("stock") val stock: Int? = null,
    @SerialName("unit") val unit: String? = null,
)

@Serializable
data class UpdateProductRequest(
    @SerialName("name") val name: String? = null,
    @SerialName("sku") val sku: String? = null,
    @SerialName("barcode") val barcode: String? = null,
    @SerialName("category") val category: String? = null,
    @SerialName("manufacturer") val manufacturer: String? = null,
    @SerialName("lotNumber") val lotNumber: String? = null,
    @SerialName("expiryDate") val expiryDate: String? = null,
    @SerialName("price") val price: Double? = null,
    @SerialName("stock") val stock: Int? = null,
    @SerialName("unit") val unit: String? = null,
)

@Serializable
data class UpdateProductLabelRequest(
    @SerialName("title") val title: String? = null,
    @SerialName("instructions") val instructions: String? = null,
    @SerialName("warnings") val warnings: String? = null,
    @SerialName("storage") val storage: String? = null,
)

@Serializable
data class ProductListResponse(
    @SerialName("total") val total: Int,
    @SerialName("products") val products: List<ProductSpecResponse>,
)

@Serializable
data class DeleteProductResponse(
    @SerialName("message") val message: String? = null,
)
