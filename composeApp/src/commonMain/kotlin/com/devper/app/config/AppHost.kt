package com.devper.app.config

import com.devper.app.core.data.remote.BaseNetwork
import com.devper.app.core.domain.provider.HostProvider

class AppHost(
    private val networks: List<BaseNetwork>,
) : HostProvider {
    override fun updateHost(host: String) {
        networks.forEach { it.updateBaseUrl(host) }
    }
}
