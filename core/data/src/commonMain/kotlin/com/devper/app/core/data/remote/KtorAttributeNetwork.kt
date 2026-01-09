package com.devper.app.core.data.remote

import com.devper.app.core.network.di.HttpModule
import com.devper.app.core.network.exception.toBody
import com.devper.shared.attribute.AttributeListResponse
import com.devper.shared.attribute.AttributeRequest
import com.devper.shared.attribute.AttributeResponse
import io.ktor.client.request.delete
import io.ktor.client.request.get
import io.ktor.client.request.parameter
import io.ktor.client.request.post
import io.ktor.client.request.put
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType

class KtorAttributeNetwork(
    private val httpModule: HttpModule,
) : BaseNetwork {
    private var baseUrl: String = httpModule.baseUrl
    private val client by lazy { httpModule.client }

    override fun updateBaseUrl(baseUrl: String) { this.baseUrl = baseUrl }

    suspend fun listAttributes(
        page: Int? = null,
        pageSize: Int? = null,
        attributeName: String? = null,
        system: String? = null,
        role: String? = null,
    ): AttributeListResponse =
        client.get("$baseUrl/api/v1/attributes") {
            page?.let { parameter("page", it) }
            pageSize?.let { parameter("pageSize", it) }
            attributeName?.let { parameter("attributeName", it) }
            system?.let { parameter("system", it) }
            role?.let { parameter("role", it) }
        }.toBody()

    suspend fun createAttribute(request: AttributeRequest): AttributeResponse =
        client.post("$baseUrl/api/v1/attributes") {
            setBody(request)
            contentType(ContentType.Application.Json)
        }.toBody()

    suspend fun getAttribute(id: String): AttributeResponse =
        client.get("$baseUrl/api/v1/attributes/$id") {}.toBody()

    suspend fun updateAttribute(id: String, request: AttributeRequest): AttributeResponse =
        client.put("$baseUrl/api/v1/attributes/$id") {
            setBody(request)
            contentType(ContentType.Application.Json)
        }.toBody()

    suspend fun deleteAttribute(id: String) {
        client.delete("$baseUrl/api/v1/attributes/$id") {}
    }
}
