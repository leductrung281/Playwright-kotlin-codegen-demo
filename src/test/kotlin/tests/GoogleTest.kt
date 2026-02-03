package tests
import org.junit.jupiter.api.*
import core.BaseTest
import pages.GooglePage
import com.microsoft.playwright.Page
import com.microsoft.playwright.options.AriaRole
import java.nio.file.Paths

/**
 * Test cases cho Google functionality
 * Sử dụng GooglePage với framework automation-test-kotlin
 */
class GoogleTest : BaseTest() {
    
    private lateinit var googlePage: GooglePage
    
    @BeforeEach
    fun setUpGoogleTest() {
        googlePage = GooglePage(page)
        println("🚀 Khởi tạo Google Test")
    }
    
    @AfterEach
    fun tearDownGoogleTest() {
        delayBetweenTests(3)
    }
    
    @Test
    fun testGoogleSearch() {
        setTestName("testGoogleSearch")
        println("🧪 Test tìm kiếm Google")
        
        try {
            // Mở trang Google
            googlePage.openGoogle()
            
            // Chờ trang load
            googlePage.waitForGooglePageLoad()
            
            // Chấp nhận cookies
            googlePage.acceptCookiesIfPresent()
            
            // Thực hiện tìm kiếm
            googlePage.search("Playwright Kotlin")
            
            // Kiểm tra có kết quả
            Assertions.assertTrue(googlePage.hasSearchResults(), "Phải có kết quả tìm kiếm")
            
            // Chụp screenshot khi thành công
            takeScreenshotOnSuccess("testGoogleSearch")
            
            println("✅ Test tìm kiếm Google hoàn thành")
        } catch (e: Exception) {
            // Chụp screenshot khi fail
            takeScreenshotOnFailure("testGoogleSearch")
            throw e
        }
    }
    
}
    