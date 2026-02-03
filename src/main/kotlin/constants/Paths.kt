package constants

import java.nio.file.Paths

/**
 * Constants cho các đường dẫn trong project
 */
object Paths {
    // Screenshots
    const val SCREENSHOTS_BASE = "screenshots"
    const val SCREENSHOTS_TESTS = "$SCREENSHOTS_BASE/tests"
    const val SCREENSHOTS_FAILURES = "$SCREENSHOTS_BASE/failures"
    const val SCREENSHOTS_SUCCESS = "$SCREENSHOTS_BASE/success"
    
    // Reports
    const val REPORTS_BASE = "reports"
    
    // Resources
    const val RESOURCES_BASE = "src/main/resources"
    const val TEST_RESOURCES_BASE = "src/test/resources"
    
    // Config files
    const val CONFIG_FILE = "$RESOURCES_BASE/config.properties"
    const val LOG4J_CONFIG = "$RESOURCES_BASE/log4j.properties"
    
    /**
     * Lấy đường dẫn screenshot cho test
     */
    fun getScreenshotPath(category: String, fileName: String): String {
        return when (category.lowercase()) {
            "failure", "fail" -> Paths.get(SCREENSHOTS_FAILURES, fileName).toString()
            "success", "pass" -> Paths.get(SCREENSHOTS_SUCCESS, fileName).toString()
            else -> Paths.get(SCREENSHOTS_TESTS, fileName).toString()
        }
    }
    
    /**
     * Lấy đường dẫn screenshot với timestamp
     */
    fun getScreenshotPathWithTimestamp(category: String, testName: String): String {
        val timestamp = System.currentTimeMillis()
        val fileName = "${testName}-${timestamp}.png"
        return getScreenshotPath(category, fileName)
    }
}

