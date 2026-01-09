package com.devper.app.core.data.remote

import com.devper.app.core.network.di.HttpModule
import com.devper.app.core.network.exception.toBody
import com.devper.shared.product.PromotionResponse
import com.devper.shared.promotion.CreatePromotionSpecRequest
import com.devper.shared.promotion.ExpiryAlertListResponse
import com.devper.shared.promotion.PromotionListResponse
import com.devper.shared.promotion.ResolveExpiryAlertResponse
import com.devper.shared.promotion.UpdatePromotionRequest
import io.ktor.client.request.delete
import io.ktor.client.request.get
import io.ktor.client.request.parameter
import io.ktor.client.request.patch
import io.ktor.client.request.post
import io.ktor.client.request.put
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType

class KtorPromotionNetwork(
    private val httpModule: HttpModule,
) : BaseNetwork {
    private var baseUrl: String = httpModule.baseUrl
    private val client by lazy { httpModule.client }

    override fun updateBaseUrl(baseUrl: String) { this.baseUrl = baseUrl }

    suspend fun createPromotion(request: CreatePromotionSpecRequest): PromotionResponse =
        client.post("$baseUrl/api/v1/promotions") {
            setBody(request)
            contentType(ContentType.Application.Json)
        }.toBody()

    suspend fun listPromotions(isActive: Boolean? = null, type: String? = null): PromotionListResponse =
        client.get("$baseUrl/api/v1/promotions") {
            isActive?.let { parameter("isActive", it) }
            type?.let { parameter("type", it) }
        }.toBody()

    suspend fun getPromotion(id: String): PromotionResponse =
        client.get("$baseUrl/api/v1/promotions/$id") {}.toBody()

    suspend fun updatePromotion(id: String, request: UpdatePromotionRequest): PromotionResponse =
        client.put("$baseUrl/api/v1/promotions/$id") {
            setBody(request)
            contentType(ContentType.Application.Json)
        }.toBody()

    suspend fun deletePromotion(id: String) {
        client.delete("$baseUrl/api/v1/promotions/$id") {}
    }

    suspend fun listExpiryAlerts(status: String? = null, daysThreshold: Int? = null): ExpiryAlertListResponse =
        client.get("$baseUrl/api/v1/expiry-alerts") {
            status?.let { parameter("status", it) }
            daysThreshold?.let { parameter("daysThreshold", it) }
        }.toBody()

    suspend fun resolveExpiryAlert(id: String): ResolveExpiryAlertResponse =
        client.patch("$baseUrl/api/v1/expiry-alerts/$id/resolve") { }.toBody()
}
