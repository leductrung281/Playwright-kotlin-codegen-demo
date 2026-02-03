import com.microsoft.playwright.*

/**
 * Factory class để tạo và quản lý Playwright driver
 * Hỗ trợ nhiều browser types và configurations
 */
object DriverFactory {
    
    private var playwright: Playwright? = null
    private var browser: Browser? = null
    private var context: BrowserContext? = null
    private var page: Page? = null
    
    /**
     * Khởi tạo Playwright với browser mặc định (Chromium)
     */
    fun initializeDriver(): Page {
        return initializeDriver("chromium")
    }
    
    /**
     * Khởi tạo Playwright với browser type cụ thể
     */
    fun initializeDriver(browserType: String): Page {
        return initializeDriver(browserType, BrowserType.LaunchOptions())
    }
    
    /**
     * Khởi tạo Playwright với browser type và options tùy chỉnh
     */
    fun initializeDriver(browserType: String, options: BrowserType.LaunchOptions): Page {
        // Tạo Playwright instance
        playwright = Playwright.create()
        
        // Cấu hình options mặc định nếu chưa có
        val launchOptions = options.apply {
            if (headless == null) setHeadless(false)
            if (slowMo == null) setSlowMo(1000.0)
        }
        
        // Launch browser
        browser = when (browserType.lowercase()) {
            "firefox" -> playwright!!.firefox().launch(launchOptions)
            "webkit" -> playwright!!.webkit().launch(launchOptions)
            else -> playwright!!.chromium().launch(launchOptions)
        }
        
        // Tạo context và page
        context = browser!!.newContext()
        page = context!!.newPage()
        
        println("🚀 Đã khởi tạo driver với browser: $browserType")
        return page!!
    }
    
    /**
     * Lấy page hiện tại
     */
    fun getPage(): Page? {
        return page
    }
    
    /**
     * Lấy browser hiện tại
     */
    fun getBrowser(): Browser? {
        return browser
    }
    
    /**
     * Lấy context hiện tại
     */
    fun getContext(): BrowserContext? {
        return context
    }
    
    /**
     * Đóng driver và giải phóng resources
     */
    fun quitDriver() {
        try {
            page?.close()
            context?.close()
            browser?.close()
            playwright?.close()
            
            page = null
            context = null
            browser = null
            playwright = null
            
            println("🧹 Đã đóng driver và giải phóng resources")
        } catch (e: Exception) {
            println("⚠️ Lỗi khi đóng driver: ${e.message}")
        }
    }
    
    /**
     * Kiểm tra driver đã được khởi tạo chưa
     */
    fun isDriverInitialized(): Boolean {
        return page != null && browser != null && playwright != null
    }
    
    /**
     * Tạo driver với configuration từ file
     */
    fun initializeDriverWithConfig(config: Map<String, String>): Page {
        val browserType = config["browser"] ?: "chromium"
        
        val options = BrowserType.LaunchOptions().apply {
            setHeadless(config["headless"]?.toBoolean() ?: false)
            setSlowMo(config["slowMo"]?.toDouble() ?: 1000.0)
        }
        
        return initializeDriver(browserType, options)
    }
} 