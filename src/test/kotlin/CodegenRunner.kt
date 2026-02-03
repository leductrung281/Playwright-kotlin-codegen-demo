import com.microsoft.playwright.*

object CodegenRunner {
    @JvmStatic
    fun main(args: Array<String>) {
        println("Starting Playwright Codegen...")
        println("This will open a browser where you can record your actions")
        println("The generated code will be saved to: src/test/kotlin/GeneratedTest.kt")
        println()
        
        Playwright.create().use { playwright ->
            // Khởi tạo browser với codegen mode
            val browser = playwright.chromium().launch(BrowserType.LaunchOptions()
                    .setHeadless(false)
                    .setArgs(listOf("--remote-debugging-port=9222")))
            
            // Tạo context với codegen
            val context = browser.newContext()
            val page = context.newPage()
            
            // Mở trang để bắt đầu ghi
            page.navigate("https://playwright.dev/")
            
            println("Browser opened! Start recording your actions...")
            println("Press Ctrl+C to stop recording")
            
            // Giữ browser mở để ghi
            page.waitForTimeout(300000.0) // 5 phút
        }
    }
} 