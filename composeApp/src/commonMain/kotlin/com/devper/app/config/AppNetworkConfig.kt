package com.devper.app.config

import com.devper.app.core.domain.provider.SessionProvider
import com.devper.app.core.network.config.NetworkConfig
import io.ktor.util.StringValues
import isDebug

class AppNetworkConfig(
    private val session: SessionProvider,
) : NetworkConfig {
    override fun getHeaders(): StringValues =
        StringValues.build {
            if (session.getAccessToken() != null) {
                append("Authorization", "Bearer ${session.getAccessToken()}")
            }
        }

    override fun getBaseUrl(): String = "https://um-api-th3taayg7q-as.a.run.app"

    override fun isDebug(): Boolean = isDebug
}
