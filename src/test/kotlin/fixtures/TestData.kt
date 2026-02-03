package fixtures

/**
 * Test data và fixtures cho các test cases
 */
object TestData {
    // Google test data
    object Google {
        const val BASE_URL = "https://www.google.com"
        const val SEARCH_QUERY = "Playwright Kotlin"
        const val SEARCH_QUERY_2 = "Automation Testing"
    }
    
    // Login test data
    object Login {
        const val VALID_USERNAME = "testuser"
        const val VALID_PASSWORD = "testpassword"
        const val INVALID_USERNAME = "invaliduser"
        const val INVALID_PASSWORD = "invalidpass"
    }
    
    // Timeouts
    object Timeouts {
        const val DEFAULT_TIMEOUT = 30000.0
        const val SHORT_TIMEOUT = 5000.0
        const val LONG_TIMEOUT = 60000.0
    }
}

