package com.devper.app.core.data.remote

import com.devper.app.core.network.di.HttpModule
import com.devper.app.core.network.exception.toBody
import com.devper.shared.supplier.*
import io.ktor.client.request.delete
import io.ktor.client.request.get
import io.ktor.client.request.parameter
import io.ktor.client.request.post
import io.ktor.client.request.put
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType

class KtorSupplierNetwork(
    private val httpModule: HttpModule,
) : BaseNetwork {
    private var baseUrl: String = httpModule.baseUrl
    private val client by lazy { httpModule.client }

    override fun updateBaseUrl(baseUrl: String) { this.baseUrl = baseUrl }

    suspend fun createSupplier(request: CreateSupplierRequest): SupplierResponse =
        client.post("$baseUrl/api/v1/suppliers") {
            setBody(request)
            contentType(ContentType.Application.Json)
        }.toBody()

    suspend fun listSuppliers(
        search: String? = null,
        page: Int? = null,
        limit: Int? = null,
    ): SupplierListResponse =
        client.get("$baseUrl/api/v1/suppliers") {
            search?.let { parameter("search", it) }
            page?.let { parameter("page", it) }
            limit?.let { parameter("limit", it) }
        }.toBody()

    suspend fun getSupplier(id: String): SupplierResponse =
        client.get("$baseUrl/api/v1/suppliers/$id") {}.toBody()

    suspend fun updateSupplier(id: String, request: UpdateSupplierRequest): SupplierResponse =
        client.put("$baseUrl/api/v1/suppliers/$id") {
            setBody(request)
            contentType(ContentType.Application.Json)
        }.toBody()

    suspend fun deleteSupplier(id: String): SupplierMessageResponse =
        client.delete("$baseUrl/api/v1/suppliers/$id") {}.toBody()
}

