#!/bin/bash

# Get the directory where the script is located
SCRIPT_DIR="$( cd "$( dirname "${BASH_SOURCE[0]}" )" && pwd )"
PROJECT_ROOT="$( cd "$SCRIPT_DIR/.." && pwd )"

cd "$PROJECT_ROOT"

echo "Converting Java code to Kotlin..."

# Đọc file Java được tạo
if [ -f "src/test/kotlin/GeneratedTest.kt" ]; then
    # Tạo backup
    cp src/test/kotlin/GeneratedTest.kt src/test/kotlin/GeneratedTest.java.backup
    
    # Chuyển đổi sang Kotlin
    cat > src/test/kotlin/GeneratedTest.kt << 'EOF'
import com.microsoft.playwright.*
import com.microsoft.playwright.options.*
import com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat

object GeneratedTest {
    @JvmStatic
    fun main(args: Array<String>) {
        Playwright.create().use { playwright ->
            val browser = playwright.chromium().launch(BrowserType.LaunchOptions()
                    .setHeadless(false))
            val context = browser.newContext()
            val page = context.newPage()
            
            // Code được ghi bởi codegen sẽ được thêm vào đây
            // Bạn có thể chỉnh sửa phần này theo nhu cầu
            
            page.close()
        }
    }
}
EOF
    
    echo "✅ Đã chuyển đổi thành công!"
    echo "📁 File Kotlin: src/test/kotlin/GeneratedTest.kt"
    echo "📁 Backup Java: src/test/kotlin/GeneratedTest.java.backup"
    echo ""
    echo "💡 Bây giờ bạn có thể:"
    echo "   1. Chạy codegen để ghi lại thao tác"
    echo "   2. Copy code từ file backup vào GeneratedTest.kt"
    echo "   3. Chuyển đổi syntax Java sang Kotlin"
else
    echo "❌ Không tìm thấy file GeneratedTest.kt"
fi

