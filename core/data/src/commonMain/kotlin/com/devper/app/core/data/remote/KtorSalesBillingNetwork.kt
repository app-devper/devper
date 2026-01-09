package com.devper.app.core.data.remote

import com.devper.app.core.network.di.HttpModule
import com.devper.app.core.network.exception.toBody
import com.devper.shared.sales.*
import io.ktor.client.request.delete
import io.ktor.client.request.get
import io.ktor.client.request.parameter
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType

class KtorSalesBillingNetwork(
    private val httpModule: HttpModule,
) : BaseNetwork {
    private var baseUrl: String = httpModule.baseUrl
    private val client by lazy { httpModule.client }

    override fun updateBaseUrl(baseUrl: String) { this.baseUrl = baseUrl }

    // Sales
    suspend fun createSale(request: CreateSaleRequest): SaleTransactionResponse =
        client.post("$baseUrl/api/v1/sales") {
            setBody(request)
            contentType(ContentType.Application.Json)
        }.toBody()

    suspend fun createClientPricedSale(request: CreateClientPricedSaleRequest): SaleTransactionResponse =
        client.post("$baseUrl/api/v1/sales/client-pricing") {
            setBody(request)
            contentType(ContentType.Application.Json)
        }.toBody()

    suspend fun listSales(
        date: String? = null,
        dateTo: String? = null,
        cashierId: String? = null,
        paymentMethod: String? = null,
        status: String? = null,
        page: Int? = null,
        limit: Int? = null,
    ): SaleListResponse =
        client.get("$baseUrl/api/v1/sales/client-pricing") { // spec shows list on client-pricing GET
            date?.let { parameter("date", it) }
            dateTo?.let { parameter("dateTo", it) }
            cashierId?.let { parameter("cashierId", it) }
            paymentMethod?.let { parameter("paymentMethod", it) }
            status?.let { parameter("status", it) }
            page?.let { parameter("page", it) }
            limit?.let { parameter("limit", it) }
        }.toBody()

    suspend fun getSale(id: String): SaleTransactionResponse =
        client.get("$baseUrl/api/v1/sales/$id") {}.toBody()

    suspend fun cancelSale(id: String): MessageSimpleResponse =
        client.delete("$baseUrl/api/v1/sales/$id") {}.toBody()

    suspend fun refundSale(id: String, request: RefundSaleRequest): RefundResponse =
        client.post("$baseUrl/api/v1/sales/$id/refund") {
            setBody(request)
            contentType(ContentType.Application.Json)
        }.toBody()

    // Invoices
    suspend fun generateInvoice(request: GenerateInvoiceRequest): InvoiceResponse =
        client.post("$baseUrl/api/v1/invoices") {
            setBody(request)
            contentType(ContentType.Application.Json)
        }.toBody()

    suspend fun listInvoices(
        date: String? = null,
        dateTo: String? = null,
        paymentStatus: String? = null,
        page: Int? = null,
        limit: Int? = null,
    ): InvoiceListResponse =
        client.get("$baseUrl/api/v1/invoices") {
            date?.let { parameter("date", it) }
            dateTo?.let { parameter("dateTo", it) }
            paymentStatus?.let { parameter("paymentStatus", it) }
            page?.let { parameter("page", it) }
            limit?.let { parameter("limit", it) }
        }.toBody()

    suspend fun getInvoice(id: String): InvoiceResponse =
        client.get("$baseUrl/api/v1/invoices/$id") {}.toBody()

    suspend fun refundInvoice(id: String, request: RefundInvoiceRequest): RefundResponse =
        client.post("$baseUrl/api/v1/invoices/$id/refund") {
            setBody(request)
            contentType(ContentType.Application.Json)
        }.toBody()
}

