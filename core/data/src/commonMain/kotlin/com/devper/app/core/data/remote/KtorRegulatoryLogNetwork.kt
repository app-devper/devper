package com.devper.app.core.data.remote

import com.devper.app.core.network.di.HttpModule
import com.devper.app.core.network.exception.toBody
import com.devper.shared.regulatory.RegulatorySaleLogListResponse
import io.ktor.client.request.get
import io.ktor.client.request.parameter

class KtorRegulatoryLogNetwork(
    private val httpModule: HttpModule,
) : BaseNetwork {
    private var baseUrl: String = httpModule.baseUrl
    private val client by lazy { httpModule.client }
    override fun updateBaseUrl(baseUrl: String) { this.baseUrl = baseUrl }

    suspend fun listRegulatoryLogs(
        from: String? = null,
        to: String? = null,
        productId: String? = null,
        saleId: String? = null,
        hazardous: Boolean? = null,
        reportable: Boolean? = null,
        page: Int? = null,
        limit: Int? = null,
        format: String? = null, // json|csv (csv not handled specially here)
    ): RegulatorySaleLogListResponse =
        client.get("$baseUrl/api/v1/regulatory-logs") {
            from?.let { parameter("from", it) }
            to?.let { parameter("to", it) }
            productId?.let { parameter("productId", it) }
            saleId?.let { parameter("saleId", it) }
            hazardous?.let { parameter("hazardous", it) }
            reportable?.let { parameter("reportable", it) }
            page?.let { parameter("page", it) }
            limit?.let { parameter("limit", it) }
            format?.let { parameter("format", it) }
        }.toBody()
}

