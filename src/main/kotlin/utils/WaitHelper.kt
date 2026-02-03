import com.microsoft.playwright.Page
import com.microsoft.playwright.options.*

/**
 * Utility class cho các thao tác wait
 * Cung cấp các phương thức wait tiện lợi
 */
class WaitHelper(private val page: Page) {
    
    /**
     * Chờ element xuất hiện
     */
    fun waitForElement(selector: String, timeout: Double = 30000.0) {
        try {
            page.waitForSelector(selector, Page.WaitForSelectorOptions().setTimeout(timeout))
            println("✅ Element đã xuất hiện: $selector")
        } catch (e: Exception) {
            println("❌ Timeout chờ element: $selector")
            throw e
        }
    }
    
    /**
     * Chờ element biến mất
     */
    fun waitForElementToDisappear(selector: String, timeout: Double = 30000.0) {
        try {
            page.waitForSelector(selector, Page.WaitForSelectorOptions()
                .setState(WaitForSelectorState.HIDDEN)
                .setTimeout(timeout))
            println("✅ Element đã biến mất: $selector")
        } catch (e: Exception) {
            println("❌ Timeout chờ element biến mất: $selector")
            throw e
        }
    }
    
    /**
     * Chờ element có thể click được
     */
    fun waitForElementToBeClickable(selector: String, timeout: Double = 30000.0) {
        try {
            page.waitForSelector(selector, Page.WaitForSelectorOptions()
                .setState(WaitForSelectorState.VISIBLE)
                .setTimeout(timeout))
            println("✅ Element có thể click: $selector")
        } catch (e: Exception) {
            println("❌ Timeout chờ element clickable: $selector")
            throw e
        }
    }
    
    /**
     * Chờ element có text
     */
    fun waitForElementWithText(selector: String, text: String, timeout: Double = 30000.0) {
        try {
            page.waitForSelector(selector, Page.WaitForSelectorOptions().setTimeout(timeout))
            val actualText = page.textContent(selector)
            if (actualText != text) {
                throw Exception("Text not matched. Expected: '$text', Actual: '$actualText'")
            }
            println("✅ Element có text '$text': $selector")
        } catch (e: Exception) {
            println("❌ Timeout chờ element với text: $selector")
            throw e
        }
    }
    
    /**
     * Chờ URL thay đổi
     */
    fun waitForUrl(url: String, timeout: Double = 30000.0) {
        try {
            page.waitForURL(url, Page.WaitForURLOptions().setTimeout(timeout))
            println("✅ URL đã thay đổi thành: $url")
        } catch (e: Exception) {
            println("❌ Timeout chờ URL: $url")
            throw e
        }
    }
    
    /**
     * Chờ URL chứa pattern
     */
    fun waitForUrlPattern(pattern: String, timeout: Double = 30000.0) {
        try {
            page.waitForURL({ it.contains(pattern) }, Page.WaitForURLOptions().setTimeout(timeout))
            println("✅ URL chứa pattern: $pattern")
        } catch (e: Exception) {
            println("❌ Timeout chờ URL pattern: $pattern")
            throw e
        }
    }
    
    /**
     * Chờ page load hoàn tất
     */
    fun waitForPageLoad(timeout: Double = 30000.0) {
        try {
            page.waitForLoadState(LoadState.NETWORKIDLE, Page.WaitForLoadStateOptions().setTimeout(timeout))
            println("✅ Page đã load hoàn tất")
        } catch (e: Exception) {
            println("❌ Timeout chờ page load")
            throw e
        }
    }
    
    /**
     * Chờ DOM content load
     */
    fun waitForDomContentLoaded(timeout: Double = 30000.0) {
        try {
            page.waitForLoadState(LoadState.DOMCONTENTLOADED, Page.WaitForLoadStateOptions().setTimeout(timeout))
            println("✅ DOM content đã load")
        } catch (e: Exception) {
            println("❌ Timeout chờ DOM content")
            throw e
        }
    }
    
    /**
     * Chờ timeout đơn giản
     */
    fun waitForTimeout(timeout: Double) {
        page.waitForTimeout(timeout)
        println("⏱️ Đã chờ: ${timeout}ms")
    }
    
    /**
     * Chờ element có attribute
     */
    fun waitForElementWithAttribute(selector: String, attribute: String, value: String, timeout: Double = 30000.0) {
        try {
            page.waitForSelector(selector, Page.WaitForSelectorOptions().setTimeout(timeout))
            val attr = page.getAttribute(selector, attribute)
            if (attr != value) {
                throw Exception("Attribute not matched. Expected: '$value', Actual: '$attr'")
            }
            println("✅ Element có attribute $attribute='$value': $selector")
        } catch (e: Exception) {
            println("❌ Timeout chờ element với attribute: $selector")
            throw e
        }
    }
    
    /**
     * Chờ element có class
     */
    fun waitForElementWithClass(selector: String, className: String, timeout: Double = 30000.0) {
        waitForElementWithAttribute(selector, "class", className, timeout)
    }
    
    /**
     * Chờ element có id
     */
    fun waitForElementWithId(selector: String, id: String, timeout: Double = 30000.0) {
        waitForElementWithAttribute(selector, "id", id, timeout)
    }
} 