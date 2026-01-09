package com.devper.app.core.data.repositories

import com.devper.app.core.data.remote.KtorUserNetwork
import com.devper.app.core.domain.model.user.User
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

@OptIn(ExperimentalCoroutinesApi::class)
class UserRepositoryImplTest {

    private lateinit var mockHttpModule: MockHttpModule
    private lateinit var userNetwork: KtorUserNetwork
    private lateinit var userRepository: UserRepositoryImpl

    @BeforeTest
    fun setup() {
        val mockNetworkConfig = MockNetworkConfig()
        mockHttpModule = MockHttpModule(mockNetworkConfig)

        // Setup default mock responses
        setupMockResponses()

        userNetwork = KtorUserNetwork(httpModule = mockHttpModule)
        userRepository = UserRepositoryImpl(userNetwork)
    }

    @AfterTest
    fun tearDown() {
        mockHttpModule.clearMockResponses()
    }

    private fun setupMockResponses() {
        mockHttpModule.addMockResponse(
            url = "/api/um/v1/user/info",
            content = """{
                "id": "mock-user-id",
                "firstName": "Mock",
                "lastName": "User",
                "username": "mockuser",
                "status": "ACTIVE",
                "role": "USER",
                "phone": "+1234567890",
                "email": "mock@example.com",
                "createdBy": "system",
                "createdDate": "2024-01-01T00:00:00Z",
                "updatedBy": "system",
                "updatedDate": "2024-01-01T00:00:00Z"
            }""",
            status = HttpStatusCode.OK
        )
    }

    // =================================
    // GET USER INFO TESTS
    // =================================

    @Test
    fun `should successfully get user info`() = runTest {
        // When
        val result = userRepository.getUserInfo()

        // Then
        val expectedUser = User(
            id = "mock-user-id",
            firstName = "Mock",
            lastName = "User",
            username = "mockuser",
            status = "ACTIVE",
            role = "USER",
            phone = "+1234567890",
            email = "mock@example.com",
            createdBy = "system",
            createdDate = "2024-01-01T00:00:00Z",
            updatedBy = "system",
            updatedDate = "2024-01-01T00:00:00Z"
        )
        assertEquals(expectedUser, result)
    }

    @Test
    fun `should handle network error when getting user info`() = runTest {
        // Given
        mockHttpModule.clearMockResponses()
        mockHttpModule.addMockResponse(
            url = "/api/um/v1/user/info",
            content = """{"error": "User not found"}""",
            status = HttpStatusCode.NotFound
        )

        // When/Then
        assertFailsWith<Exception> {
            userRepository.getUserInfo()
        }
    }

    @Test
    fun `should handle unauthorized error when getting user info`() = runTest {
        // Given
        mockHttpModule.clearMockResponses()
        mockHttpModule.addMockResponse(
            url = "/api/um/v1/user/info",
            content = """{"error": "Invalid token"}""",
            status = HttpStatusCode.Unauthorized
        )

        // When/Then
        assertFailsWith<Exception> {
            userRepository.getUserInfo()
        }
    }

    @Test
    fun `should handle server error when getting user info`() = runTest {
        // Given
        mockHttpModule.clearMockResponses()
        mockHttpModule.addMockResponse(
            url = "/api/um/v1/user/info",
            content = """{"error": "Internal server error"}""",
            status = HttpStatusCode.InternalServerError
        )

        // When/Then
        assertFailsWith<Exception> {
            userRepository.getUserInfo()
        }
    }

    @Test
    fun `should handle forbidden error when getting user info`() = runTest {
        // Given
        mockHttpModule.clearMockResponses()
        mockHttpModule.addMockResponse(
            url = "/api/um/v1/user/info",
            content = """{"error": "Access denied"}""",
            status = HttpStatusCode.Forbidden
        )

        // When/Then
        assertFailsWith<Exception> {
            userRepository.getUserInfo()
        }
    }

    @Test
    fun `should handle service unavailable error when getting user info`() = runTest {
        // Given
        mockHttpModule.clearMockResponses()
        mockHttpModule.addMockResponse(
            url = "/api/um/v1/user/info",
            content = """{"error": "Service temporarily unavailable"}""",
            status = HttpStatusCode.ServiceUnavailable
        )

        // When/Then
        assertFailsWith<Exception> {
            userRepository.getUserInfo()
        }
    }

    // =================================
    // DATA MAPPING TESTS
    // =================================

    @Test
    fun `should correctly map user response with all fields`() = runTest {
        // Given
        mockHttpModule.clearMockResponses()
        mockHttpModule.addMockResponse(
            url = "/api/um/v1/user/info",
            content = """{
                "id": "test-user-123",
                "firstName": "John",
                "lastName": "Doe",
                "username": "johndoe",
                "status": "ACTIVE",
                "role": "ADMIN",
                "phone": "+1-555-123-4567",
                "email": "john.doe@company.com",
                "createdBy": "admin",
                "createdDate": "2023-01-15T10:30:00Z",
                "updatedBy": "admin",
                "updatedDate": "2024-01-15T15:45:30Z"
            }""",
            status = HttpStatusCode.OK
        )

        // When
        val result = userRepository.getUserInfo()

        // Then
        assertEquals("test-user-123", result.id)
        assertEquals("John", result.firstName)
        assertEquals("Doe", result.lastName)
        assertEquals("johndoe", result.username)
        assertEquals("ACTIVE", result.status)
        assertEquals("ADMIN", result.role)
        assertEquals("+1-555-123-4567", result.phone)
        assertEquals("john.doe@company.com", result.email)
        assertEquals("admin", result.createdBy)
        assertEquals("2023-01-15T10:30:00Z", result.createdDate)
        assertEquals("admin", result.updatedBy)
        assertEquals("2024-01-15T15:45:30Z", result.updatedDate)
    }

    @Test
    fun `should handle user response with inactive status`() = runTest {
        // Given
        mockHttpModule.clearMockResponses()
        mockHttpModule.addMockResponse(
            url = "/api/um/v1/user/info",
            content = """{
                "id": "inactive-user",
                "firstName": "Inactive",
                "lastName": "User",
                "username": "inactiveuser",
                "status": "INACTIVE",
                "role": "USER",
                "phone": "",
                "email": "inactive@company.com",
                "createdBy": "system",
                "createdDate": "2023-01-01T00:00:00Z",
                "updatedBy": "system",
                "updatedDate": "2023-01-01T00:00:00Z"
            }""",
            status = HttpStatusCode.OK
        )

        // When
        val result = userRepository.getUserInfo()

        // Then
        assertEquals("INACTIVE", result.status)
        assertEquals("", result.phone) // Empty phone should be handled
    }

    @Test
    fun `should handle user response with different roles`() = runTest {
        // Given
        val roles = listOf("USER", "ADMIN", "MANAGER", "VIEWER")

        roles.forEach { role ->
            mockHttpModule.clearMockResponses()
            mockHttpModule.addMockResponse(
                url = "/api/um/v1/user/info",
                content = """{
                    "id": "role-test-user",
                    "firstName": "Role",
                    "lastName": "Test",
                    "username": "roletest",
                    "status": "ACTIVE",
                    "role": "$role",
                    "phone": "+1234567890",
                    "email": "role.test@company.com",
                    "createdBy": "system",
                    "createdDate": "2024-05-01T00:00:00Z",
                    "updatedBy": "system",
                    "updatedDate": "2024-05-01T00:00:00Z"
                }""",
                status = HttpStatusCode.OK
            )

            // When
            val result = userRepository.getUserInfo()

            // Then
            assertEquals(role, result.role)
        }
    }

    @Test
    fun `should handle minimal user response`() = runTest {
        // Given
        mockHttpModule.clearMockResponses()
        mockHttpModule.addMockResponse(
            url = "/api/um/v1/user/info",
            content = """{
                "id": "minimal-user",
                "firstName": "Min",
                "lastName": "IMal",
                "username": "minimal",
                "status": "ACTIVE",
                "role": "USER",
                "phone": "",
                "email": null,
                "createdBy": "system",
                "createdDate": null,
                "updatedBy": "system",
                "updatedDate": null
            }""",
            status = HttpStatusCode.OK
        )

        // When
        val result = userRepository.getUserInfo()

        // Then
        assertEquals("minimal-user", result.id)
        assertEquals("Min", result.firstName)
        assertEquals("IMal", result.lastName)
        assertEquals("minimal", result.username)
        assertEquals("USER", result.role)
    }

    // =================================
    // STRESS / REPETITIVE CALL TESTS
    // =================================

    @Test
    fun `should handle multiple consecutive user info calls`() = runTest {
        repeat(5) {
            val user = userRepository.getUserInfo()
            assertEquals("mock-user-id", user.id)
        }
    }

    @Test
    fun `should handle rapid failure scenarios`() = runTest {
        // Given failing response
        mockHttpModule.clearMockResponses()
        mockHttpModule.addMockResponse(
            url = "/api/um/v1/user/info",
            content = """{"error": "Throttled"}""",
            status = HttpStatusCode.TooManyRequests
        )

        repeat(3) {
            assertFailsWith<Exception> { userRepository.getUserInfo() }
        }
    }
}
