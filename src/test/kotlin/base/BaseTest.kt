package core

import com.microsoft.playwright.*
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.AfterEach
import constants.Paths
import java.nio.file.Files
import java.nio.file.Paths as NioPaths

/**
 * Base class cho tất cả các test cases
 * Không phụ thuộc JUnit, chỉ chứa các hàm và thuộc tính dùng chung cho test
 */
abstract class BaseTest {
    protected lateinit var page: Page
    private var testName: String = ""

    @BeforeEach
    fun baseSetUp() {
        setUp()
    }

    @AfterEach
    fun baseTearDown() {
        tearDown()
    }

    /**
     * Khởi tạo test - gọi thủ công từ file test
     */
    protected fun setUp() {
        println("🚀 Khởi tạo test case...")
        
        // Tạo thư mục screenshots nếu chưa có
        createScreenshotDirectories()
        
        // Load configuration
        ConfigReader.loadConfig()
        
        // Khởi tạo driver với config
        val config = ConfigReader.getAllProperties()
        page = DriverFactory.initializeDriverWithConfig(config)
        
        println("✅ Test case đã sẵn sàng")
    }

    /**
     * Dọn dẹp test - gọi thủ công từ file test
     */
    protected fun tearDown() {
        println("🧹 Dọn dẹp test case...")
        
        try {
            // Chụp screenshot trước khi đóng
            if (testName.isNotEmpty()) {
                takeScreenshot("test-end", testName)
            }
            
            // Đóng driver và giải phóng resources
            DriverFactory.quitDriver()
            
            println("✅ Đã dọn dẹp xong")
        } catch (e: Exception) {
            println("⚠️ Lỗi khi dọn dẹp: ${e.message}")
        }
    }
    
    /**
     * Set test name để sử dụng trong screenshots
     */
    protected fun setTestName(name: String) {
        testName = name
    }
    
    /**
     * Tạo các thư mục screenshots nếu chưa tồn tại
     */
    private fun createScreenshotDirectories() {
        try {
            Files.createDirectories(NioPaths.get(Paths.SCREENSHOTS_TESTS))
            Files.createDirectories(NioPaths.get(Paths.SCREENSHOTS_FAILURES))
            Files.createDirectories(NioPaths.get(Paths.SCREENSHOTS_SUCCESS))
        } catch (e: Exception) {
            println("⚠️ Không thể tạo thư mục screenshots: ${e.message}")
        }
    }
    
    /**
     * Delay giữa các test để tránh rate limiting
     */
    protected fun delayBetweenTests(seconds: Long = 2) {
        try {
            println("⏳ Chờ $seconds giây giữa các test...")
            Thread.sleep(seconds * 1000)
        } catch (e: InterruptedException) {
            println("⚠️ Delay bị gián đoạn: ${e.message}")
        }
    }

    /**
     * Chụp screenshot với category và tên file
     * @param category: "test", "failure", "success"
     * @param fileName: Tên file (không cần extension)
     */
    protected fun takeScreenshot(category: String = "test", fileName: String = "") {
        try {
            val testFileName = if (fileName.isNotEmpty()) fileName else testName
            val screenshotPath = Paths.getScreenshotPathWithTimestamp(category, testFileName)
            
            page.screenshot(Page.ScreenshotOptions()
                .setPath(NioPaths.get(screenshotPath)))
            println("📸 Đã chụp screenshot: $screenshotPath")
        } catch (e: Exception) {
            println("⚠️ Không thể chụp screenshot: ${e.message}")
        }
    }
    
    /**
     * Chụp screenshot khi test fail
     */
    protected fun takeScreenshotOnFailure(testName: String) {
        setTestName(testName)
        takeScreenshot("failure", testName)
    }
    
    /**
     * Chụp screenshot khi test pass
     */
    protected fun takeScreenshotOnSuccess(testName: String) {
        setTestName(testName)
        takeScreenshot("success", testName)
    }

    /**
     * Log message
     */
    protected fun log(message: String) {
        println(message)
    }

    /**
     * Wait for timeout
     */
    protected fun waitForTimeout(timeout: Double) {
        page.waitForTimeout(timeout)
        println("⏱️ Đã chờ: ${timeout}ms")
    }

    /**
     * Get current URL
     */
    protected fun getCurrentUrl(): String {
        return page.url()
    }

    /**
     * Get page title
     */
    protected fun getTitle(): String {
        return page.title()
    }

    /**
     * Type text
     */
    protected fun type(selector: String, text: String) {
        page.fill(selector, text)
        println("⌨️ Đã nhập text: $text")
    }
} 