package com.devper.app.core.data.remote

import com.devper.app.core.network.di.HttpModule
import com.devper.app.core.network.exception.toBody
import com.devper.shared.product.CreateProductSpecRequest
import com.devper.shared.product.CreatePromotionRequest
import com.devper.shared.product.DeleteProductResponse
import com.devper.shared.product.ProductLabelResponse
import com.devper.shared.product.ProductListResponse
import com.devper.shared.product.ProductSpecResponse
import com.devper.shared.product.PromotionResponse
import com.devper.shared.product.StockAdjustmentRequest
import com.devper.shared.product.UpdateProductLabelRequest
import com.devper.shared.product.UpdateProductRequest
import io.ktor.client.request.delete
import io.ktor.client.request.get
import io.ktor.client.request.parameter
import io.ktor.client.request.patch
import io.ktor.client.request.post
import io.ktor.client.request.put
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType

/**
 * Spec-based Product endpoints extracted from original KtorPosNetwork.
 * Keeps legacy KtorPosNetwork lean (only /api/pos/v1/products) while this handles /api/v1/products spec.
 */
class KtorProductNetwork(
    private val httpModule: HttpModule,
) : BaseNetwork {
    private var baseUrl: String = httpModule.baseUrl
    private val client by lazy { httpModule.client }

    override fun updateBaseUrl(baseUrl: String) { this.baseUrl = baseUrl }

    suspend fun createProduct(request: CreateProductSpecRequest): ProductSpecResponse =
        client.post("$baseUrl/api/v1/products") {
            setBody(request)
            contentType(ContentType.Application.Json)
        }.toBody()

    suspend fun listProducts(
        category: String? = null,
        search: String? = null,
        page: Int? = null,
        limit: Int? = null,
    ): ProductListResponse =
        client.get("$baseUrl/api/v1/products") {
            category?.let { parameter("category", it) }
            search?.let { parameter("search", it) }
            page?.let { parameter("page", it) }
            limit?.let { parameter("limit", it) }
        }.toBody()

    suspend fun getProduct(id: String): ProductSpecResponse =
        client.get("$baseUrl/api/v1/products/$id") {}.toBody()

    suspend fun updateProduct(id: String, request: UpdateProductRequest): ProductSpecResponse =
        client.put("$baseUrl/api/v1/products/$id") {
            setBody(request)
            contentType(ContentType.Application.Json)
        }.toBody()

    suspend fun deleteProduct(id: String): DeleteProductResponse =
        client.delete("$baseUrl/api/v1/products/$id") {}.toBody()

    suspend fun getProductLabel(id: String): ProductLabelResponse =
        client.get("$baseUrl/api/v1/products/$id/label") {}.toBody()

    suspend fun updateProductLabel(id: String, request: UpdateProductLabelRequest): ProductSpecResponse =
        client.put("$baseUrl/api/v1/products/$id/label") {
            setBody(request)
            contentType(ContentType.Application.Json)
        }.toBody()

    suspend fun adjustProductStock(id: String, request: StockAdjustmentRequest): ProductSpecResponse =
        client.patch("$baseUrl/api/v1/products/$id/stock") {
            setBody(request)
            contentType(ContentType.Application.Json)
        }.toBody()

    suspend fun listProductPromotions(id: String): List<PromotionResponse> =
        client.get("$baseUrl/api/v1/products/$id/promotions") {}.toBody()

    suspend fun addProductPromotion(id: String, request: CreatePromotionRequest): ProductSpecResponse =
        client.post("$baseUrl/api/v1/products/$id/promotions") {
            setBody(request)
            contentType(ContentType.Application.Json)
        }.toBody()
}
