import java.io.FileInputStream
import java.util.Properties

/**
 * Utility class để đọc configuration từ file properties
 */
object ConfigReader {
    
    private val properties = Properties()
    private var isLoaded = false
    
    /**
     * Load configuration từ file properties
     */
    fun loadConfig(configFile: String = "config.properties") {
        try {
            val inputStream = FileInputStream("resources/$configFile")
            properties.load(inputStream)
            inputStream.close()
            isLoaded = true
            println("📋 Đã load configuration từ: $configFile")
        } catch (e: Exception) {
            println("⚠️ Không thể load config file: ${e.message}")
            loadDefaultConfig()
        }
    }
    
    /**
     * Load default configuration
     */
    private fun loadDefaultConfig() {
        properties.setProperty("browser", "chromium")
        properties.setProperty("headless", "false")
        properties.setProperty("slowMo", "1000")
        properties.setProperty("baseUrl", "https://www.google.com")
        properties.setProperty("timeout", "30")
        properties.setProperty("screenshotPath", "screenshots")
        isLoaded = true
        println("📋 Đã load default configuration")
    }
    
    /**
     * Lấy giá trị từ config
     */
    fun getProperty(key: String): String? {
        if (!isLoaded) {
            loadConfig()
        }
        return properties.getProperty(key)
    }
    
    /**
     * Lấy giá trị từ config với default value
     */
    fun getProperty(key: String, defaultValue: String): String {
        if (!isLoaded) {
            loadConfig()
        }
        return properties.getProperty(key, defaultValue)
    }
    
    /**
     * Lấy tất cả properties dưới dạng Map
     */
    fun getAllProperties(): Map<String, String> {
        if (!isLoaded) {
            loadConfig()
        }
        return properties.stringPropertyNames().associateWith { properties.getProperty(it) }
    }
    
    /**
     * Lấy browser type từ config
     */
    fun getBrowserType(): String {
        return getProperty("browser", "chromium")
    }
    
    /**
     * Lấy headless mode từ config
     */
    fun isHeadless(): Boolean {
        return getProperty("headless", "false").toBoolean()
    }
    
    /**
     * Lấy slowMo từ config
     */
    fun getSlowMo(): Double {
        return getProperty("slowMo", "1000").toDouble()
    }
    
    /**
     * Lấy base URL từ config
     */
    fun getBaseUrl(): String {
        return getProperty("baseUrl", "https://www.google.com")
    }
    
    /**
     * Lấy timeout từ config
     */
    fun getTimeout(): Int {
        return getProperty("timeout", "30").toInt()
    }
    
    /**
     * Lấy screenshot path từ config
     */
    fun getScreenshotPath(): String {
        return getProperty("screenshotPath", "screenshots")
    }
    
    /**
     * Set property
     */
    fun setProperty(key: String, value: String) {
        properties.setProperty(key, value)
    }
    
    /**
     * Reload config
     */
    fun reloadConfig() {
        isLoaded = false
        loadConfig()
    }
} 