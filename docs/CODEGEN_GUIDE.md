# Hướng dẫn sử dụng Codegen với Kotlin

## Cách 1: Sử dụng Playwright CLI (Khuyến nghị)

### Bước 1: Chạy codegen
```bash
# Mở browser và bắt đầu ghi
./scripts/run-codegen.sh
# Hoặc
playwright codegen --target=java -o src/test/kotlin/GeneratedTest.kt
```

### Bước 2: Thực hiện thao tác
- Browser sẽ mở và bạn có thể thực hiện các thao tác
- Tất cả thao tác sẽ được ghi lại
- Nhấn Ctrl+C để dừng ghi

### Bước 3: Chuyển đổi sang Kotlin
```bash
# Chạy script chuyển đổi
./scripts/convert-to-kotlin.sh
```

### Bước 4: Chỉnh sửa code
Mở file `src/test/kotlin/GeneratedTest.kt` và chỉnh sửa:

```kotlin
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
            
            // Thêm code được ghi bởi codegen vào đây
            page.navigate("https://example.com")
            page.getByRole(AriaRole.BUTTON, Page.GetByRoleOptions().setName("Click me")).click()
            
            page.close()
        }
    }
}
```

## Cách 2: Sử dụng CodegenRunner.kt

### Bước 1: Chạy CodegenRunner
```bash
mvn test-compile exec:java -Dexec.mainClass="CodegenRunnerKt" -Dexec.classpathScope=test
```

### Bước 2: Thực hiện thao tác
- Browser sẽ mở với trang Playwright.dev
- Thực hiện các thao tác cần thiết
- Nhấn Ctrl+C để dừng

### Bước 3: Copy code từ GeneratedTest.java.backup
- Mở file backup và copy code Java
- Chuyển đổi sang Kotlin syntax

## Cách 3: Sử dụng script tự động

### Bước 1: Chạy script
```bash
./scripts/run-codegen.sh
```

### Bước 2: Chuyển đổi tự động
```bash
./scripts/convert-to-kotlin.sh
```

## Chuyển đổi Java sang Kotlin

### Cú pháp cơ bản:

| Java | Kotlin |
|------|--------|
| `public class Example` | `object Example` |
| `public static void main(String[] args)` | `@JvmStatic fun main(args: Array<String>)` |
| `try (Playwright playwright = ...)` | `Playwright.create().use { playwright ->` |
| `Browser browser = ...` | `val browser = ...` |
| `new BrowserType.LaunchOptions()` | `BrowserType.LaunchOptions()` |
| `System.out.println()` | `println()` |

### Ví dụ chuyển đổi:

**Java (từ codegen):**
```java
public class Example {
  public static void main(String[] args) {
    try (Playwright playwright = Playwright.create()) {
      Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions()
        .setHeadless(false));
      BrowserContext context = browser.newContext();
      Page page = context.newPage();
      page.navigate("https://example.com");
      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Click")).click();
    }
  }
}
```

**Kotlin (sau chuyển đổi):**
```kotlin
object Example {
    @JvmStatic
    fun main(args: Array<String>) {
        Playwright.create().use { playwright ->
            val browser = playwright.chromium().launch(BrowserType.LaunchOptions()
                    .setHeadless(false))
            val context = browser.newContext()
            val page = context.newPage()
            page.navigate("https://example.com")
            page.getByRole(AriaRole.BUTTON, Page.GetByRoleOptions().setName("Click")).click()
        }
    }
}
```

## Chạy test được tạo

```bash
# Compile
mvn test-compile

# Chạy test
mvn test-compile exec:java -Dexec.mainClass="GeneratedTestKt" -Dexec.classpathScope=test
```

## Lưu ý quan trọng

1. **Playwright CLI chỉ tạo code Java**: Điều này là bình thường, chúng ta cần chuyển đổi thủ công
2. **Sử dụng `object` thay vì `class`**: Cho các class chỉ có static methods
3. **Sử dụng `@JvmStatic`**: Để Java có thể gọi method từ Kotlin
4. **Sử dụng `use` function**: Tự động quản lý resources
5. **Sử dụng `val` và `var`**: Thay vì khai báo kiểu Java

## Troubleshooting

### Lỗi "Unknown JVM target version"
- Đảm bảo `kotlin.compiler.jvmTarget` trong `pom.xml` là `1.8` (không phải `8`)

### Lỗi "No sources found"
- Đảm bảo file `.kt` nằm trong thư mục `src/test/kotlin/`

### Lỗi "Class not found"
- Chạy `mvn clean compile test-compile` trước khi chạy test

