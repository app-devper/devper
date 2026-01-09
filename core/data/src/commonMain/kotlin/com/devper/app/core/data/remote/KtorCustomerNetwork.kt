package com.devper.app.core.data.remote

import com.devper.app.core.network.di.HttpModule
import com.devper.app.core.network.exception.toBody
import com.devper.shared.customer.*
import io.ktor.client.request.delete
import io.ktor.client.request.get
import io.ktor.client.request.parameter
import io.ktor.client.request.post
import io.ktor.client.request.put
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType

class KtorCustomerNetwork(
    private val httpModule: HttpModule,
) : BaseNetwork {
    private var baseUrl: String = httpModule.baseUrl
    private val client by lazy { httpModule.client }

    override fun updateBaseUrl(baseUrl: String) { this.baseUrl = baseUrl }

    suspend fun createCustomer(request: CreateCustomerRequest): CustomerResponse =
        client.post("$baseUrl/api/v1/customers") {
            setBody(request)
            contentType(ContentType.Application.Json)
        }.toBody()

    suspend fun listCustomers(
        search: String? = null,
        membershipLevel: String? = null,
        page: Int? = null,
        limit: Int? = null,
    ): CustomerListResponse =
        client.get("$baseUrl/api/v1/customers") {
            search?.let { parameter("search", it) }
            membershipLevel?.let { parameter("membershipLevel", it) }
            page?.let { parameter("page", it) }
            limit?.let { parameter("limit", it) }
        }.toBody()

    suspend fun getCustomer(id: String): CustomerResponse =
        client.get("$baseUrl/api/v1/customers/$id") {}.toBody()

    suspend fun updateCustomer(id: String, request: UpdateCustomerRequest): CustomerResponse =
        client.put("$baseUrl/api/v1/customers/$id") {
            setBody(request)
            contentType(ContentType.Application.Json)
        }.toBody()

    suspend fun deleteCustomer(id: String): DeleteCustomerResponse =
        client.delete("$baseUrl/api/v1/customers/$id") {}.toBody()

    suspend fun getLoyaltyHistory(
        id: String,
        page: Int? = null,
        limit: Int? = null,
    ): LoyaltyHistoryResponse =
        client.get("$baseUrl/api/v1/customers/$id/loyalty") {
            page?.let { parameter("page", it) }
            limit?.let { parameter("limit", it) }
        }.toBody()

    suspend fun accrueLoyalty(id: String, request: LoyaltyAccrualRequest) {
        client.post("$baseUrl/api/v1/customers/$id/loyalty/accrual") {
            setBody(request)
            contentType(ContentType.Application.Json)
        }
    }

    suspend fun redeemLoyalty(id: String, request: LoyaltyRedemptionRequest) {
        client.post("$baseUrl/api/v1/customers/$id/loyalty/redemption") {
            setBody(request)
            contentType(ContentType.Application.Json)
        }
    }
}
