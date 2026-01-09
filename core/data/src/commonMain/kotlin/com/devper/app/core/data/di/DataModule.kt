package com.devper.app.core.data.di

import com.devper.app.core.data.remote.KtorAttributeNetwork
import com.devper.app.core.data.remote.KtorCustomerNetwork
import com.devper.app.core.data.remote.KtorPromotionNetwork
import com.devper.app.core.data.remote.KtorPurchaseOrderNetwork
import com.devper.app.core.data.remote.KtorInventoryNetwork
import com.devper.app.core.data.remote.KtorSupplierNetwork
import com.devper.app.core.data.remote.KtorHealthNetwork
import com.devper.app.core.data.remote.KtorRegulatoryLogNetwork
import com.devper.app.core.data.remote.KtorSalesBillingNetwork
import com.devper.app.core.data.remote.KtorUserNetwork
import com.devper.app.core.data.remote.KtorProductNetwork
import com.devper.app.core.data.remote.BaseNetwork
import com.devper.app.core.data.repositories.LoginRepositoryImpl
import com.devper.app.core.data.repositories.ProductRepositoryImpl
import com.devper.app.core.data.repositories.UserRepositoryImpl
import com.devper.app.core.data.storage.AppSession
import com.devper.app.core.domain.provider.SessionProvider
import com.devper.app.core.domain.repositories.LoginRepository
import com.devper.app.core.domain.repositories.ProductRepository
import com.devper.app.core.domain.repositories.UserRepository
import com.russhwolf.settings.Settings
import org.koin.core.module.dsl.bind
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module

val dataModule =
    module {
        // Repositories
        singleOf(::LoginRepositoryImpl) { bind<LoginRepository>() }
        singleOf(::ProductRepositoryImpl) { bind<ProductRepository>() }
        singleOf(::UserRepositoryImpl) { bind<UserRepository>() }

        // Session Provider
        singleOf(::AppSession) { bind<SessionProvider>() }

        // Settings
        singleOf(::Settings)

        // Spec-based networks (each also bound as BaseNetwork for host updates)
        singleOf(::KtorAttributeNetwork) { bind<BaseNetwork>() }
        singleOf(::KtorCustomerNetwork) { bind<BaseNetwork>() }
        singleOf(::KtorPromotionNetwork) { bind<BaseNetwork>() }
        singleOf(::KtorPurchaseOrderNetwork) { bind<BaseNetwork>() }
        singleOf(::KtorInventoryNetwork) { bind<BaseNetwork>() }
        singleOf(::KtorSupplierNetwork) { bind<BaseNetwork>() }
        singleOf(::KtorHealthNetwork) { bind<BaseNetwork>() }
        singleOf(::KtorRegulatoryLogNetwork) { bind<BaseNetwork>() }
        singleOf(::KtorSalesBillingNetwork) { bind<BaseNetwork>() }
        singleOf(::KtorUserNetwork) { bind<BaseNetwork>() }
        singleOf(::KtorProductNetwork) { bind<BaseNetwork>() }
    }
