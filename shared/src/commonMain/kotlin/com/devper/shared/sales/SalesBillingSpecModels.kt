package com.devper.shared.sales

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

// Core monetary type reused via primitive Double but wrapped in models
@Serializable
data class SaleItemRequest(
    @SerialName("productId") val productId: String,
    @SerialName("quantity") val quantity: Int,
)

@Serializable
data class SaleItemResponse(
    @SerialName("productId") val productId: String,
    @SerialName("productName") val productName: String,
    @SerialName("quantity") val quantity: Int,
    @SerialName("unitPrice") val unitPrice: Double,
    @SerialName("discountAmount") val discountAmount: Double? = null,
    @SerialName("promotionsApplied") val promotionsApplied: List<String>? = null,
    @SerialName("lineTotal") val lineTotal: Double,
)

@Serializable
data class PaymentRequest(
    @SerialName("method") val method: String,
    @SerialName("amountPaid") val amountPaid: Double,
)

@Serializable
data class PaymentResponse(
    @SerialName("method") val method: String,
    @SerialName("amountPaid") val amountPaid: Double,
    @SerialName("changeDue") val changeDue: Double? = null,
)

@Serializable
data class CreateSaleRequest(
    @SerialName("items") val items: List<SaleItemRequest>,
    @SerialName("payment") val payment: PaymentRequest,
    @SerialName("customerId") val customerId: String? = null,
)

@Serializable
data class CreateClientPricedSaleRequest(
    @SerialName("items") val items: List<SaleItemResponse>,
    @SerialName("subtotal") val subtotal: Double,
    @SerialName("discountTotal") val discountTotal: Double,
    @SerialName("taxRate") val taxRate: Double,
    @SerialName("taxAmount") val taxAmount: Double,
    @SerialName("grandTotal") val grandTotal: Double,
    @SerialName("payment") val payment: PaymentResponse,
    @SerialName("customerId") val customerId: String? = null,
)

@Serializable
data class SaleTransactionResponse(
    @SerialName("id") val id: String,
    @SerialName("pricingMode") val pricingMode: String? = null,
    @SerialName("status") val status: String,
    @SerialName("items") val items: List<SaleItemResponse>,
    @SerialName("subtotal") val subtotal: Double,
    @SerialName("discountTotal") val discountTotal: Double,
    @SerialName("taxRate") val taxRate: Double? = null,
    @SerialName("taxAmount") val taxAmount: Double,
    @SerialName("grandTotal") val grandTotal: Double,
    @SerialName("promotionsApplied") val promotionsApplied: List<String>? = null,
    @SerialName("payment") val payment: PaymentResponse,
    @SerialName("customerId") val customerId: String? = null,
    @SerialName("cashierId") val cashierId: String? = null,
    @SerialName("cashierName") val cashierName: String? = null,
    @SerialName("createdAt") val createdAt: String? = null,
)

@Serializable
data class RefundResponse(
    @SerialName("id") val id: String,
    @SerialName("saleId") val saleId: String? = null,
    @SerialName("amount") val amount: Double,
    @SerialName("reason") val reason: String? = null,
    @SerialName("createdAt") val createdAt: String? = null,
    @SerialName("loyaltyPointsReversed") val loyaltyPointsReversed: Int? = null,
    @SerialName("loyaltyReversalTransactionId") val loyaltyReversalTransactionId: String? = null,
)

@Serializable
data class RefundSaleRequest(
    @SerialName("amount") val amount: Double? = null,
    @SerialName("reason") val reason: String? = null,
)

@Serializable
data class InvoiceResponse(
    @SerialName("id") val id: String,
    @SerialName("saleId") val saleId: String,
    @SerialName("invoiceNumber") val invoiceNumber: String? = null,
    @SerialName("customerName") val customerName: String? = null,
    @SerialName("customerPhone") val customerPhone: String? = null,
    @SerialName("items") val items: List<SaleItemResponse>? = null,
    @SerialName("totalAmount") val totalAmount: Double? = null,
    @SerialName("paymentStatus") val paymentStatus: String? = null,
    @SerialName("createdAt") val createdAt: String? = null,
    @SerialName("refundedAt") val refundedAt: String? = null,
    @SerialName("refundId") val refundId: String? = null,
    @SerialName("refundAmount") val refundAmount: Double? = null,
)

@Serializable
data class GenerateInvoiceRequest(
    @SerialName("saleId") val saleId: String,
    @SerialName("customerName") val customerName: String? = null,
    @SerialName("customerPhone") val customerPhone: String? = null,
)

@Serializable
data class RefundInvoiceRequest(
    @SerialName("amount") val amount: Double? = null,
    @SerialName("reason") val reason: String? = null,
)

@Serializable
data class SaleListResponse(
    @SerialName("total") val total: Int,
    @SerialName("sales") val sales: List<SaleTransactionResponse>,
)

@Serializable
data class InvoiceListResponse(
    @SerialName("total") val total: Int,
    @SerialName("invoices") val invoices: List<InvoiceResponse>,
)

@Serializable
data class MessageSimpleResponse(
    @SerialName("message") val message: String? = null,
)

