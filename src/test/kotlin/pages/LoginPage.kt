package pages
import com.microsoft.playwright.Page
import com.microsoft.playwright.options.AriaRole

/**
 * Login Page Object theo mô hình POM
 * Sử dụng Composition pattern (nhận Page trong constructor, không kế thừa)
 */
class LoginPage(private val page: Page) {
    
    // Page URL
    private val loginUrl = "https://example.com/login"
    
    // Selectors
    private val usernameFieldSelector = "#username"
    private val passwordFieldSelector = "#password"
    private val loginButtonSelector = "#login-button"
    private val errorMessageSelector = ".error-message"
    private val successMessageSelector = ".success-message"
    private val forgotPasswordLinkSelector = "#forgot-password"
    private val rememberMeCheckboxSelector = "#remember-me"
    
    /**
     * Mở trang login
     */
    fun openLoginPage() {
        page.navigate(loginUrl)
        println("🌐 Đã mở trang login")
    }
    
    /**
     * Nhập username
     */
    fun enterUsername(username: String) {
        page.fill(usernameFieldSelector, username)
        println("👤 Đã nhập username: $username")
    }
    
    /**
     * Nhập password
     */
    fun enterPassword(password: String) {
        page.fill(passwordFieldSelector, password)
        println("🔒 Đã nhập password")
    }
    
    /**
     * Click nút login
     */
    fun clickLoginButton() {
        page.click(loginButtonSelector)
        println("🔘 Đã click nút login")
    }
    
    /**
     * Thực hiện login với username và password
     */
    fun login(username: String, password: String) {
        enterUsername(username)
        enterPassword(password)
        clickLoginButton()
        println("🚀 Đã thực hiện login")
    }
    
    /**
     * Thực hiện login với remember me
     */
    fun loginWithRememberMe(username: String, password: String) {
        enterUsername(username)
        enterPassword(password)
        page.click(rememberMeCheckboxSelector)
        clickLoginButton()
        println("🚀 Đã thực hiện login với remember me")
    }
    
    /**
     * Click forgot password link
     */
    fun clickForgotPassword() {
        page.click(forgotPasswordLinkSelector)
        println("🔗 Đã click forgot password")
    }
    
    /**
     * Kiểm tra có thông báo lỗi không
     */
    fun hasErrorMessage(): Boolean {
        return try {
            page.locator(errorMessageSelector).isVisible()
        } catch (e: Exception) {
            false
        }
    }
    
    /**
     * Lấy nội dung thông báo lỗi
     */
    fun getErrorMessage(): String? {
        return if (hasErrorMessage()) {
            page.locator(errorMessageSelector).textContent()
        } else {
            null
        }
    }
    
    /**
     * Kiểm tra có thông báo thành công không
     */
    fun hasSuccessMessage(): Boolean {
        return try {
            page.locator(successMessageSelector).isVisible()
        } catch (e: Exception) {
            false
        }
    }
    
    /**
     * Lấy nội dung thông báo thành công
     */
    fun getSuccessMessage(): String? {
        return if (hasSuccessMessage()) {
            page.locator(successMessageSelector).textContent()
        } else {
            null
        }
    }
    
    /**
     * Kiểm tra đang ở trang login không
     */
    fun isOnLoginPage(): Boolean {
        return page.url().contains("login")
    }
    
    /**
     * Chờ trang login load
     */
    fun waitForLoginPageLoad() {
        page.waitForLoadState()
        page.waitForSelector(usernameFieldSelector)
        page.waitForSelector(passwordFieldSelector)
        println("✅ Trang login đã load hoàn tất")
    }
    
    /**
     * Xóa dữ liệu form
     */
    fun clearForm() {
        page.fill(usernameFieldSelector, "")
        page.fill(passwordFieldSelector, "")
        println("🧹 Đã xóa dữ liệu form")
    }
    
    /**
     * Kiểm tra form có trống không
     */
    fun isFormEmpty(): Boolean {
        val username = page.locator(usernameFieldSelector).inputValue()
        val password = page.locator(passwordFieldSelector).inputValue()
        return username.isEmpty() && password.isEmpty()
    }
    
    /**
     * Kiểm tra username field có trống không
     */
    fun isUsernameEmpty(): Boolean {
        val username = page.locator(usernameFieldSelector).inputValue()
        return username.isEmpty()
    }
    
    /**
     * Kiểm tra password field có trống không
     */
    fun isPasswordEmpty(): Boolean {
        val password = page.locator(passwordFieldSelector).inputValue()
        return password.isEmpty()
    }
    
    /**
     * Lấy giá trị username hiện tại
     */
    fun getUsernameValue(): String {
        return page.locator(usernameFieldSelector).inputValue()
    }
    
    /**
     * Kiểm tra remember me checkbox có được check không
     */
    fun isRememberMeChecked(): Boolean {
        return page.locator(rememberMeCheckboxSelector).isChecked()
    }
    
    /**
     * Check/uncheck remember me checkbox
     */
    fun toggleRememberMe() {
        page.locator(rememberMeCheckboxSelector).click()
        println("☑️ Đã toggle remember me checkbox")
    }
    
    /**
     * Chụp screenshot (helper method)
     */
    fun takeScreenshot(fileName: String) {
        try {
            page.screenshot(Page.ScreenshotOptions()
                .setPath(java.nio.file.Paths.get("screenshots/$fileName.png")))
            println("📸 Đã chụp screenshot: $fileName")
        } catch (e: Exception) {
            println("⚠️ Không thể chụp screenshot: ${e.message}")
        }
    }
} 