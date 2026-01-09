package com.devper.app.core.data.repositories

import com.devper.app.core.data.remote.KtorProductNetwork
import com.devper.app.core.domain.exception.AppException
import com.devper.app.core.domain.error.ERROR_CODE_PRODUCT_NOT_FOUND
import com.devper.app.core.network.config.MockNetworkConfig
import com.devper.app.core.network.di.MockHttpModule
import io.ktor.http.HttpStatusCode
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runTest
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertTrue

@OptIn(ExperimentalCoroutinesApi::class)
class ProductRepositoryImplTest {

    private lateinit var mockHttpModule: MockHttpModule
    private lateinit var productNetwork: KtorProductNetwork
    private lateinit var productRepository: ProductRepositoryImpl

    @BeforeTest
    fun setup() {
        val mockNetworkConfig = MockNetworkConfig()
        mockHttpModule = MockHttpModule(mockNetworkConfig)
        setupMockResponses()
        productNetwork = KtorProductNetwork(httpModule = mockHttpModule)
        productRepository = ProductRepositoryImpl(productNetwork)
    }

    @AfterTest
    fun tearDown() { mockHttpModule.clearMockResponses() }

    private fun setupMockResponses() {
        mockHttpModule.addMockResponse(
            url = "/api/v1/products",
            content = """{
                "total": 2,
                "products": [
                  {"id": "product-1", "name": "Spec Product 1", "category":"Electronics", "price": 10.5, "stock": 5, "createdAt":"2024-01-01T00:00:00Z"},
                  {"id": "product-2", "name": "Spec Product 2", "category":"Books", "price": 99.99, "stock": 0, "createdAt":"2024-01-02T00:00:00Z"}
                ]
            }""",
            status = HttpStatusCode.OK
        )
    }

    @Test
    fun `should successfully get products from spec network`() = runTest {
        val result = productRepository.getProducts()
        assertEquals(2, result.size)
        assertEquals("product-1", result[0].id)
        assertEquals("Spec Product 1", result[0].name)
        assertEquals("Electronics", result[0].category)
        // synthetic mapping adds one unit/price/stock
        assertTrue(result[0].units.isNotEmpty())
        assertTrue(result[0].prices.isNotEmpty())
        assertTrue(result[0].stocks.isNotEmpty())
    }

    @Test
    fun `should handle not found error when getting products`() = runTest {
        mockHttpModule.clearMockResponses()
        mockHttpModule.addMockResponse(
            url = "/api/v1/products",
            content = """{"error": "Products not found"}""",
            status = HttpStatusCode.NotFound
        )
        assertFailsWith<Exception> { productRepository.getProducts() }
    }

    @Test
    fun `should handle server error when getting products`() = runTest {
        mockHttpModule.clearMockResponses()
        mockHttpModule.addMockResponse(
            url = "/api/v1/products",
            content = """{"error": "Internal server error"}""",
            status = HttpStatusCode.InternalServerError
        )
        assertFailsWith<Exception> { productRepository.getProducts() }
    }

    @Test
    fun `should handle unauthorized error when getting products`() = runTest {
        mockHttpModule.clearMockResponses()
        mockHttpModule.addMockResponse(
            url = "/api/v1/products",
            content = """{"error": "Unauthorized"}""",
            status = HttpStatusCode.Unauthorized
        )
        assertFailsWith<Exception> { productRepository.getProducts() }
    }

    @Test
    fun `should handle empty products list`() = runTest {
        mockHttpModule.clearMockResponses()
        mockHttpModule.addMockResponse(
            url = "/api/v1/products",
            content = """{"total":0,"products":[]}""",
            status = HttpStatusCode.OK
        )
        val result = productRepository.getProducts()
        assertTrue(result.isEmpty())
    }

    @Test
    fun `should cache products in memory after network call`() = runTest {
        val first = productRepository.getProducts()
        mockHttpModule.clearMockResponses() // ensure second call doesn't hit network
        val second = productRepository.getLocalProducts()
        assertEquals(first.size, second.size)
        assertEquals(first[0].id, second[0].id)
    }

    @Test
    fun `should fetch single product when not cached`() = runTest {
        mockHttpModule.clearMockResponses()
        // list endpoint returns empty first so repository triggers network inside getProductById second branch
        mockHttpModule.addMockResponse(
            url = "/api/v1/products",
            content = """{"total":0,"products":[]}""",
            status = HttpStatusCode.OK
        )
        mockHttpModule.addMockResponse(
            url = "/api/v1/products/single-123",
            content = """{"id":"single-123","name":"Single Product","category":"One","price":5.0,"stock":3,"createdAt":"2024-02-02T00:00:00Z"}""",
            status = HttpStatusCode.OK
        )
        val prod = productRepository.getProductById("single-123")
        assertEquals("single-123", prod.id)
        assertEquals("Single Product", prod.name)
    }

    @Test
    fun `should throw AppException when product not found`() = runTest {
        mockHttpModule.clearMockResponses()
        mockHttpModule.addMockResponse(
            url = "/api/v1/products",
            content = """{"total":0,"products":[]}""",
            status = HttpStatusCode.OK
        )
        val ex = assertFailsWith<AppException> { productRepository.getProductById("missing-999") }
        assertEquals(ERROR_CODE_PRODUCT_NOT_FOUND, ex.resultCode)
    }
}
