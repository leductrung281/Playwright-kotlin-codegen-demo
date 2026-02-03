package pages
import com.microsoft.playwright.Page
import com.microsoft.playwright.options.AriaRole
import java.nio.file.Paths

/**
 * Google Page Object theo mô hình POM
 * Không còn kế thừa BasePage, chỉ chứa các actions đặc thù cho Google
 */
class GooglePage(val page: Page) {
    companion object {
        private const val BASE_URL = "https://www.google.com"
    }

    // Selectors
    private val searchBoxSelector = "textarea[name='q']"
    private val searchButtonSelector = "input[name='btnK']"
    private val acceptCookiesButton = "button:has-text('Accept all')"
    private val searchResultsSelector = "#search .g"
    private val googleAppsButtonSelector = "#gbwa"
    private val googleAccountButtonSelector = "#gb_70"
    private val searchSuggestionsSelector = ".UUbT9"
    private val searchHistorySelector = ".sbct"

    fun openGoogle() {
        page.navigate(BASE_URL)
        println("Đã mở trang Google")
    }

    fun acceptCookiesIfPresent() {
        try {
            if (page.locator(acceptCookiesButton).count() > 0) {
                page.click(acceptCookiesButton)
                println("Đã chấp nhận cookies")
            } else {
                println("Không có popup cookies")
            }
        } catch (e: Exception) {
            println("Không có popup cookies")
        }
    }

    fun search(keyword: String) {
        println("Tìm kiếm: $keyword")
        page.click(searchBoxSelector)
        page.fill(searchBoxSelector, keyword)
        page.keyboard().press("Enter")
        println("Đã thực hiện tìm kiếm")
    }

    fun searchWithButton(keyword: String) {
        println("🔍 Tìm kiếm với nút Search: $keyword")
        page.fill(searchBoxSelector, keyword)
        page.click(searchButtonSelector)
        println("Đã thực hiện tìm kiếm với nút")
    }

    fun hasSearchResults(): Boolean {
        try {
            // Chờ trang load lại sau khi search
            page.waitForLoadState()
            // Chờ một chút để kết quả xuất hiện
            page.waitForTimeout(2000.0)
            
            // Debug: kiểm tra các selector kết quả search
            println("🔍 Debug: Kiểm tra kết quả search...")
            
            val results = page.locator(searchResultsSelector)
            val count = results.count()
            println("📊 Tìm thấy $count kết quả với selector '$searchResultsSelector'")
            
            // Thử các selector khác
            try {
                val altResults = page.locator("#search")
                println("📊 Tìm thấy ${altResults.count()} element với selector '#search'")
            } catch (e: Exception) {
                println("❌ Lỗi với '#search': ${e.message}")
            }
            
            try {
                val divResults = page.locator("div[data-sokoban-container]")
                println("📊 Tìm thấy ${divResults.count()} element với selector 'div[data-sokoban-container]'")
            } catch (e: Exception) {
                println("❌ Lỗi với 'div[data-sokoban-container]': ${e.message}")
            }
            
            // Chụp screenshot để xem trang kết quả
            page.screenshot(Page.ScreenshotOptions().setPath(Paths.get("screenshots/search-results.png")))
            println("📸 Đã chụp screenshot kết quả search")
            
            return count > 0
        } catch (e: Exception) {
            println("⚠️ Lỗi khi kiểm tra kết quả tìm kiếm: ${e.message}")
            return false
        }
    }

    fun clickFirstResult() {
        try {
            page.waitForTimeout(2000.0)
            page.locator(searchResultsSelector).first().locator("a").click()
            println("🔗 Đã click vào kết quả đầu tiên")
        } catch (e: Exception) {
            println("⚠️ Không thể click vào kết quả đầu tiên: ${e.message}")
        }
    }

    fun getCurrentUrl(): String {
        return page.url()
    }

    fun waitForGooglePageLoad() {
        page.waitForLoadState()
        
        // Debug: thử nhiều selector khác nhau
        println("🔍 Debug: Kiểm tra các selector cho search box...")
        
        try {
            val inputQ = page.locator("input[name='q']")
            if (inputQ.count() > 0) {
                println("✅ Tìm thấy input[name='q']")
            } else {
                println("❌ Không tìm thấy input[name='q']")
            }
        } catch (e: Exception) {
            println("❌ Lỗi với input[name='q']: ${e.message}")
        }
        
        try {
            val textareaQ = page.locator("textarea[name='q']")
            if (textareaQ.count() > 0) {
                println("✅ Tìm thấy textarea[name='q']")
            } else {
                println("❌ Không tìm thấy textarea[name='q']")
            }
        } catch (e: Exception) {
            println("❌ Lỗi với textarea[name='q']: ${e.message}")
        }
        
        try {
            val searchBox = page.locator("[name='q']")
            if (searchBox.count() > 0) {
                println("✅ Tìm thấy [name='q']")
            } else {
                println("❌ Không tìm thấy [name='q']")
            }
        } catch (e: Exception) {
            println("❌ Lỗi với [name='q']: ${e.message}")
        }
        
        try {
            val searchInput = page.locator("input[type='text']")
            println("📊 Tìm thấy ${searchInput.count()} input[type='text']")
        } catch (e: Exception) {
            println("❌ Lỗi với input[type='text']: ${e.message}")
        }
        
        // Chụp screenshot để xem trang hiện tại
        page.screenshot(Page.ScreenshotOptions().setPath(Paths.get("screenshots/debug-google-page.png")))
        println("📸 Đã chụp screenshot debug")
        
        // Chờ selector chính với timeout ngắn hơn
        try {
            page.waitForSelector(searchBoxSelector, Page.WaitForSelectorOptions().setTimeout(10000.0))
            println("✅ Trang Google đã load hoàn tất")
        } catch (e: Exception) {
            println("⚠️ Không tìm thấy search box sau 10s: ${e.message}")
        }
    }
} 