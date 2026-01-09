package com.devper.app.core.data.remote

import com.devper.app.core.network.di.HttpModule
import com.devper.app.core.network.exception.toBody
import com.devper.shared.user.*
import com.devper.shared.login.LoginRequest
import com.devper.shared.login.LoginResponse
import com.devper.shared.login.SystemResponse
import com.devper.shared.user.UserResponse // legacy user response
import io.ktor.client.request.delete
import io.ktor.client.request.get
import io.ktor.client.request.parameter
import io.ktor.client.request.post
import io.ktor.client.request.put
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType

class KtorUserNetwork(
    private val httpModule: HttpModule,
) : BaseNetwork {
    private var baseUrl: String = httpModule.baseUrl
    private val client by lazy { httpModule.client }

    override fun updateBaseUrl(baseUrl: String) { this.baseUrl = baseUrl }

    // New spec auth endpoints
    suspend fun login(request: LoginSpecRequest): AuthSpecResponse =
        client.post("$baseUrl/auth/login") {
            setBody(request)
            contentType(ContentType.Application.Json)
        }.toBody()

    suspend fun refresh(request: RefreshTokenRequest): AuthSpecResponse =
        client.post("$baseUrl/auth/refresh") {
            setBody(request)
            contentType(ContentType.Application.Json)
        }.toBody()

    suspend fun logout(request: LogoutSpecRequest): DeleteUserResponse =
        client.post("$baseUrl/auth/logout") {
            setBody(request)
            contentType(ContentType.Application.Json)
        }.toBody()

    // Users (spec)
    suspend fun registerUser(request: RegisterUserRequest): UserSpecResponse =
        client.post("$baseUrl/api/v1/users/register") {
            setBody(request)
            contentType(ContentType.Application.Json)
        }.toBody()

    suspend fun me(): UserSpecResponse = client.get("$baseUrl/api/v1/users/me") {}.toBody()

    suspend fun listUsers(
        role: String? = null,
        page: Int? = null,
        limit: Int? = null,
    ): UserListResponse =
        client.get("$baseUrl/api/v1/users") {
            role?.let { parameter("role", it) }
            page?.let { parameter("page", it) }
            limit?.let { parameter("limit", it) }
        }.toBody()

    suspend fun updateUser(id: String, request: UpdateUserRequest): UserSpecResponse =
        client.put("$baseUrl/api/v1/users/$id") {
            setBody(request)
            contentType(ContentType.Application.Json)
        }.toBody()

    suspend fun deleteUser(id: String): DeleteUserResponse =
        client.delete("$baseUrl/api/v1/users/$id") {}.toBody()

    // -------------------------------------------------------------
    // Legacy UM endpoints (for backward compatibility during refactor)
    // -------------------------------------------------------------

    // Legacy login (UM)
    suspend fun login(request: LoginRequest): LoginResponse =
        client.post("$baseUrl/api/um/v1/auth/login") {
            setBody(request.body)
            contentType(ContentType.Application.Json)
        }.toBody()

    suspend fun keepAlive(): LoginResponse =
        client.get("$baseUrl/api/um/v1/auth/keep-alive") {}.toBody()

    suspend fun getSystem(): SystemResponse =
        client.get("$baseUrl/api/um/v1/auth/system") {}.toBody()

    // Legacy logout (UM)
    suspend fun logout(): Unit =
        client.post("$baseUrl/api/um/v1/auth/logout") {
            contentType(ContentType.Application.Json)
        }.toBody()

    suspend fun getUserInfo(): UserResponse =
        client.get("$baseUrl/api/um/v1/user/info") {}.toBody()
}
