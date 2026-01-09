package com.devper.app.core.network.config

import io.ktor.util.StringValues

interface NetworkConfig {
    fun getHeaders(): StringValues

    fun getBaseUrl(): String

    fun isDebug(): Boolean
}
