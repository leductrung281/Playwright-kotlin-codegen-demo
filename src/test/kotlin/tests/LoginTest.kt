package tests
import org.junit.jupiter.api.*
import org.junit.jupiter.api.Assertions.*
import core.BaseTest
import pages.LoginPage

/**
 * Test cases cho Login functionality
 * Sử dụng LoginPage với framework automation-test-kotlin
 */
class LoginTest : BaseTest() {
    
    private lateinit var loginPage: LoginPage
    
    @BeforeEach
    fun setUpLoginTest() {
        loginPage = LoginPage(page)
        log("🚀 Khởi tạo Login Test")
    }
    
    @AfterEach
    fun tearDownLoginTest() {
        delayBetweenTests(3)
    }
    
    @Test
    fun testSuccessfulLogin() {
        log("🧪 Test login thành công")
        
        // Mở trang login
        loginPage.openLoginPage()
        
        // Chờ trang load
        loginPage.waitForLoginPageLoad()
        
        // Thực hiện login
        loginPage.login("validuser", "validpassword")
        
        // Kiểm tra kết quả
        Assertions.assertTrue(loginPage.hasSuccessMessage(), "Phải có thông báo thành công")
        
        // Chụp screenshot
        loginPage.takeScreenshot("successful-login")
        
        log("✅ Test login thành công hoàn thành")
    }
    
    @Test
    fun testFailedLoginWithInvalidCredentials() {
        log("🧪 Test login thất bại với thông tin không hợp lệ")
        
        // Mở trang login
        loginPage.openLoginPage()
        
        // Chờ trang load
        loginPage.waitForLoginPageLoad()
        
        // Thực hiện login với thông tin sai
        loginPage.login("invaliduser", "invalidpassword")
        
        // Kiểm tra có thông báo lỗi
        Assertions.assertTrue(loginPage.hasErrorMessage(), "Phải có thông báo lỗi")
        
        // Kiểm tra nội dung thông báo lỗi
        val errorMessage = loginPage.getErrorMessage()
        Assertions.assertNotNull(errorMessage, "Thông báo lỗi không được null")
        
        // Chụp screenshot
        loginPage.takeScreenshot("failed-login")
        
        log("✅ Test login thất bại hoàn thành")
    }
    
    @Test
    fun testLoginWithEmptyCredentials() {
        log("🧪 Test login với thông tin trống")
        
        // Mở trang login
        loginPage.openLoginPage()
        
        // Chờ trang load
        loginPage.waitForLoginPageLoad()
        
        // Click login mà không nhập gì
        loginPage.clickLoginButton()
        
        // Kiểm tra có thông báo lỗi
        Assertions.assertTrue(loginPage.hasErrorMessage(), "Phải có thông báo lỗi khi để trống")
        
        // Chụp screenshot
        loginPage.takeScreenshot("empty-credentials")
        
        log("✅ Test login với thông tin trống hoàn thành")
    }
    
    @Test
    fun testLoginFormValidation() {
        log("🧪 Test validation form login")
        
        // Mở trang login
        loginPage.openLoginPage()
        
        // Chờ trang load
        loginPage.waitForLoginPageLoad()
        
        // Kiểm tra form ban đầu trống
        Assertions.assertTrue(loginPage.isFormEmpty(), "Form phải trống ban đầu")
        
        // Nhập username
        loginPage.enterUsername("testuser")
        
        // Click login (chưa nhập password)
        loginPage.clickLoginButton()
        
        // Kiểm tra có thông báo lỗi
        Assertions.assertTrue(loginPage.hasErrorMessage(), "Phải có thông báo lỗi khi thiếu password")
        
        // Xóa form
        loginPage.clearForm()
        
        // Kiểm tra form đã trống
        Assertions.assertTrue(loginPage.isFormEmpty(), "Form phải trống sau khi clear")
        
        // Chụp screenshot
        loginPage.takeScreenshot("form-validation")
        
        log("✅ Test validation form hoàn thành")
    }
    
    @Test
    fun testLoginWithRememberMe() {
        log("🧪 Test login với remember me")
        
        // Mở trang login
        loginPage.openLoginPage()
        
        // Chờ trang load
        loginPage.waitForLoginPageLoad()
        
        // Thực hiện login với remember me
        loginPage.loginWithRememberMe("testuser", "testpassword")
        
        // Kiểm tra remember me được check
        Assertions.assertTrue(loginPage.isRememberMeChecked(), "Remember me phải được check")
        
        // Chụp screenshot
        loginPage.takeScreenshot("login-remember-me")
        
        log("✅ Test login với remember me hoàn thành")
    }
    
    @Test
    fun testForgotPasswordLink() {
        log("🧪 Test forgot password link")
        
        // Mở trang login
        loginPage.openLoginPage()
        
        // Chờ trang load
        loginPage.waitForLoginPageLoad()
        
        // Click forgot password link
        loginPage.clickForgotPassword()
        
        // Chờ URL thay đổi
        loginPage.waitForTimeout(2000.0)
        
        // Kiểm tra đã chuyển trang
        val currentUrl = loginPage.getCurrentUrl()
        Assertions.assertTrue(currentUrl.contains("forgot") || currentUrl.contains("reset"), 
            "Phải chuyển đến trang forgot password")
        
        // Chụp screenshot
        loginPage.takeScreenshot("forgot-password")
        
        log("✅ Test forgot password link hoàn thành")
    }
    
    @Test
    fun testLoginPageNavigation() {
        log("🧪 Test navigation trang login")
        
        // Mở trang login
        loginPage.openLoginPage()
        
        // Kiểm tra đang ở trang login
        Assertions.assertTrue(loginPage.isOnLoginPage(), "Phải ở trang login")
        
        // Kiểm tra title
        val title = loginPage.getTitle()
        Assertions.assertNotNull(title, "Title không được null")
        Assertions.assertFalse(title.isEmpty(), "Title không được trống")
        
        // Chụp screenshot
        loginPage.takeScreenshot("login-page")
        
        log("✅ Test navigation trang login hoàn thành")
    }
} 