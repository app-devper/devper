package com.devper.shared.user

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class UserSpecResponse(
    @SerialName("id") val id: String,
    @SerialName("username") val username: String,
    @SerialName("fullName") val fullName: String,
    @SerialName("email") val email: String? = null,
    @SerialName("phoneNumber") val phoneNumber: String? = null,
    @SerialName("role") val role: String,
    @SerialName("createdAt") val createdAt: String? = null,
    @SerialName("updatedAt") val updatedAt: String? = null,
)

@Serializable
data class AuthSpecResponse(
    @SerialName("accessToken") val accessToken: String,
    @SerialName("refreshToken") val refreshToken: String? = null,
    @SerialName("expiresIn") val expiresIn: Long? = null,
    @SerialName("user") val user: UserSpecResponse? = null,
)

@Serializable
data class LoginSpecRequest(
    @SerialName("username") val username: String,
    @SerialName("password") val password: String,
)

@Serializable
data class RefreshTokenRequest(
    @SerialName("refreshToken") val refreshToken: String,
)

@Serializable
data class LogoutSpecRequest(
    @SerialName("refreshToken") val refreshToken: String,
)

@Serializable
data class RegisterUserRequest(
    @SerialName("username") val username: String,
    @SerialName("password") val password: String,
    @SerialName("fullName") val fullName: String,
    @SerialName("email") val email: String? = null,
    @SerialName("phoneNumber") val phoneNumber: String? = null,
    @SerialName("role") val role: String,
)

@Serializable
data class UserListResponse(
    @SerialName("total") val total: Int,
    @SerialName("users") val users: List<UserSpecResponse>,
)

@Serializable
data class UpdateUserRequest(
    @SerialName("fullName") val fullName: String? = null,
    @SerialName("email") val email: String? = null,
    @SerialName("role") val role: String? = null,
)

@Serializable
data class DeleteUserResponse(
    @SerialName("message") val message: String? = null,
)

