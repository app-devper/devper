package com.devper.app.core.data.repositories

import com.devper.app.core.data.mapper.toHttpException
import com.devper.app.core.data.mapper.toProductsFromSpec
import com.devper.app.core.data.mapper.toProductFromSpec
import com.devper.app.core.data.remote.KtorProductNetwork
import com.devper.app.core.domain.model.product.Product
import com.devper.app.core.domain.repositories.ProductRepository
import com.devper.app.core.network.exception.NetworkException

class ProductRepositoryImpl(
    private val productNetwork: KtorProductNetwork,
) : ProductRepository {
    private var products: List<Product> = emptyList()

    override suspend fun getProducts(): List<Product> =
        try {
            val specProducts = productNetwork.listProducts().products.toProductsFromSpec()
            products = specProducts
            products
        } catch (e: NetworkException) {
            throw e.toHttpException()
        }

    override suspend fun getLocalProducts(): List<Product> = products.ifEmpty { getProducts() }

    override suspend fun getProductById(productId: String): Product {
        products.firstOrNull { it.id == productId }?.let { return it }
        return try {
            val specProduct = productNetwork.getProduct(productId).toProductFromSpec()
            products = products + specProduct
            specProduct
        } catch (e: NetworkException) {
            throw e.toHttpException()
        }
    }
}
