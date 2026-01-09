package com.devper.app.core.data.remote

import com.devper.app.core.network.di.HttpModule
import com.devper.app.core.network.exception.toBody
import com.devper.shared.purchase.CreatePurchaseOrderRequest
import com.devper.shared.purchase.MessageResponse
import com.devper.shared.purchase.PurchaseOrderListResponse
import com.devper.shared.purchase.PurchaseOrderResponse
import com.devper.shared.purchase.UpdatePurchaseOrderItemsRequest
import com.devper.shared.purchase.UpdatePurchaseOrderStatusRequest
import io.ktor.client.request.delete
import io.ktor.client.request.get
import io.ktor.client.request.parameter
import io.ktor.client.request.patch
import io.ktor.client.request.post
import io.ktor.client.request.put
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType

class KtorPurchaseOrderNetwork(
    private val httpModule: HttpModule,
) : BaseNetwork {
    private var baseUrl: String = httpModule.baseUrl
    private val client by lazy { httpModule.client }

    override fun updateBaseUrl(baseUrl: String) { this.baseUrl = baseUrl }

    suspend fun createPurchaseOrder(request: CreatePurchaseOrderRequest): PurchaseOrderResponse =
        client.post("$baseUrl/api/v1/purchase-orders") {
            setBody(request)
            contentType(ContentType.Application.Json)
        }.toBody()

    suspend fun listPurchaseOrders(
        supplierId: String? = null,
        status: String? = null,
    ): PurchaseOrderListResponse =
        client.get("$baseUrl/api/v1/purchase-orders") {
            supplierId?.let { parameter("supplierId", it) }
            status?.let { parameter("status", it) }
        }.toBody()

    suspend fun getPurchaseOrder(id: String): PurchaseOrderResponse =
        client.get("$baseUrl/api/v1/purchase-orders/$id") {}.toBody()

    suspend fun updatePurchaseOrderItems(id: String, request: UpdatePurchaseOrderItemsRequest): PurchaseOrderResponse =
        client.put("$baseUrl/api/v1/purchase-orders/$id") {
            setBody(request)
            contentType(ContentType.Application.Json)
        }.toBody()

    suspend fun deletePurchaseOrder(id: String): MessageResponse =
        client.delete("$baseUrl/api/v1/purchase-orders/$id") {}.toBody()

    suspend fun updatePurchaseOrderStatus(id: String, request: UpdatePurchaseOrderStatusRequest): PurchaseOrderResponse =
        client.patch("$baseUrl/api/v1/purchase-orders/$id/status") {
            setBody(request)
            contentType(ContentType.Application.Json)
        }.toBody()
}

