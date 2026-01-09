package com.devper.app.core.data.remote

import com.devper.app.core.network.di.HttpModule
import com.devper.app.core.network.exception.toBody
import com.devper.shared.inventory.*
import io.ktor.client.request.get
import io.ktor.client.request.parameter
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType

class KtorInventoryNetwork(
    private val httpModule: HttpModule,
) : BaseNetwork {
    private var baseUrl: String = httpModule.baseUrl
    private val client by lazy { httpModule.client }

    override fun updateBaseUrl(baseUrl: String) { this.baseUrl = baseUrl }

    suspend fun recordStockMovement(request: RecordStockMovementRequest): StockMovementResponse =
        client.post("$baseUrl/api/v1/inventory/stock-movements") {
            setBody(request)
            contentType(ContentType.Application.Json)
        }.toBody()

    suspend fun listStockMovements(
        productId: String? = null,
        type: String? = null,
        referenceId: String? = null,
        startDate: String? = null,
        endDate: String? = null,
        page: Int? = null,
        limit: Int? = null,
    ): StockMovementListResponse =
        client.get("$baseUrl/api/v1/inventory/stock-movements") {
            productId?.let { parameter("productId", it) }
            type?.let { parameter("type", it) }
            referenceId?.let { parameter("referenceId", it) }
            startDate?.let { parameter("startDate", it) }
            endDate?.let { parameter("endDate", it) }
            page?.let { parameter("page", it) }
            limit?.let { parameter("limit", it) }
        }.toBody()

    suspend fun getStockLevels(belowReorder: Boolean? = null): StockLevelListResponse =
        client.get("$baseUrl/api/v1/inventory/stock-levels") {
            belowReorder?.let { parameter("belowReorder", it) }
        }.toBody()

    suspend fun getSalesReport(
        startDate: String? = null,
        endDate: String? = null,
        groupBy: String? = null,
    ): List<SalesReportItemResponse> =
        client.get("$baseUrl/api/v1/reports/sales") {
            startDate?.let { parameter("startDate", it) }
            endDate?.let { parameter("endDate", it) }
            groupBy?.let { parameter("groupBy", it) }
        }.toBody()

    suspend fun getProfitReport(
        startDate: String? = null,
        endDate: String? = null,
        groupBy: String? = null,
    ): List<ProfitReportItemResponse> =
        client.get("$baseUrl/api/v1/reports/profit") {
            startDate?.let { parameter("startDate", it) }
            endDate?.let { parameter("endDate", it) }
            groupBy?.let { parameter("groupBy", it) }
        }.toBody()
}

