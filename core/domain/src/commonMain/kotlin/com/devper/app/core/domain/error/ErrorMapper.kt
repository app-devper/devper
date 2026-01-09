package com.devper.app.core.domain.error

import com.devper.app.core.domain.exception.AppException
import kotlinx.serialization.json.Json

object ErrorMapper {
    fun toAppError(throwable: Throwable?): AppException =
        when (throwable) {
            is AppException -> throwable

            is com.devper.app.core.domain.exception.HttpException -> {
                try {
                    val res = Json.decodeFromString<Map<String, String>>(throwable.response)
                    AppException(throwable.errorCode, throwable.message, res["error"] ?: "")
                } catch (e: Exception) {
                    AppException(ERROR_CODE_NETWORK, throwable.message, throwable.message)
                }
            }

            is IllegalArgumentException -> {
                AppException(ERROR_CODE_ILLEGAL_ARGUMENT, throwable.message ?: "", throwable.message)
            }

            else -> {
                throwable?.printStackTrace()
                AppException(ERROR_CODE_UNKNOWN, throwable?.message ?: "", throwable?.message)
            }
        }
}
