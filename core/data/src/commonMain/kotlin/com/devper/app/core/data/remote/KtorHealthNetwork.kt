package com.devper.app.core.data.remote

import com.devper.app.core.network.di.HttpModule
import com.devper.app.core.network.exception.toBody
import com.devper.shared.health.HealthStatusResponse
import io.ktor.client.request.get

class KtorHealthNetwork(
    private val httpModule: HttpModule,
) : BaseNetwork {
    private var baseUrl: String = httpModule.baseUrl
    private val client by lazy { httpModule.client }
    override fun updateBaseUrl(baseUrl: String) { this.baseUrl = baseUrl }
    suspend fun health(): HealthStatusResponse = client.get("$baseUrl/health") {}.toBody()
}

