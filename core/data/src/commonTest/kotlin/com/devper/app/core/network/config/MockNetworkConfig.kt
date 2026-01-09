package com.devper.app.core.network.config

import io.ktor.util.StringValues

class MockNetworkConfig : NetworkConfig {

    override fun getHeaders(): StringValues = StringValues.Empty

    override fun getBaseUrl(): String = "https://mock.api.com"

    override fun isDebug(): Boolean = true
}
