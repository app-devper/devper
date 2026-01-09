package com.devper.app.core.data.repositories

import com.devper.app.core.data.remote.KtorProductNetwork
import com.devper.app.core.network.config.MockNetworkConfig
import com.devper.app.core.network.di.MockHttpModule
import io.ktor.http.HttpStatusCode
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runTest
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

@OptIn(ExperimentalCoroutinesApi::class)
class ProductRepositoryImplSpecTest {

    private lateinit var mockHttpModule: MockHttpModule
    private lateinit var productNetwork: KtorProductNetwork
    private lateinit var repository: ProductRepositoryImpl

    @BeforeTest
    fun setup() {
        val mockNetworkConfig = MockNetworkConfig()
        mockHttpModule = MockHttpModule(mockNetworkConfig)
        productNetwork = KtorProductNetwork(mockHttpModule)
    }

    @AfterTest
    fun tearDown() { mockHttpModule.clearMockResponses() }

    @Test
    fun `should load products from spec endpoint`() = runTest {
        mockHttpModule.addMockResponse(
            url = "/api/v1/products",
            content = """{
                "total": 2,
                "products": [
                  {"id":"sp1","name":"Spec Product 1","price": 10.5,"stock":5,"category":"CatA","createdAt":"2025-01-01T00:00:00Z"},
                  {"id":"sp2","name":"Spec Product 2","price": 99.99,"stock":0,"category":"CatB","createdAt":"2025-01-02T00:00:00Z"}
                ]
            }""",
            status = HttpStatusCode.OK
        )
        repository = ProductRepositoryImpl(productNetwork)

        val products = repository.getProducts()

        assertEquals(2, products.size)
        assertEquals("sp1", products[0].id)
        assertEquals("Spec Product 1", products[0].name)
        assertTrue(products[0].units.isNotEmpty())
        assertTrue(products[0].prices.isNotEmpty())
        assertTrue(products[0].stocks.isNotEmpty())
    }
}
