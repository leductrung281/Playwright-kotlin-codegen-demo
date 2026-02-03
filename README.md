# Playwright Kotlin Automation Framework

Framework automation testing sử dụng **Playwright** và **Kotlin** với mô hình **Page Object Model (POM)**. Dự án được thiết kế để dễ dàng mở rộng và bảo trì với cấu trúc rõ ràng, tách biệt giữa test logic và core logic.

## 📁 Cấu trúc dự án

```
Playwright-kotlin-mcp-agent/
│
├── 📁 .github/
│   └── 📁 workflows/              # CI/CD workflows
│       └── ci.yml                 # GitHub Actions CI workflow
│
├── 📁 docs/                       # Documentation
│   ├── CODEGEN_GUIDE.md          # Hướng dẫn sử dụng codegen
│   └── PROJECT_STRUCTURE.md       # Chi tiết cấu trúc dự án
│
├── 📁 scripts/                    # Utility scripts
│   ├── run-codegen.sh            # Chạy Playwright codegen
│   ├── convert-to-kotlin.sh      # Convert Java sang Kotlin
│   └── check-mcp-setup.sh         # Kiểm tra MCP setup
│
├── 📁 src/
│   ├── 📁 main/
│   │   ├── 📁 kotlin/
│   │   │   ├── 📁 core/          # Core framework components
│   │   │   │   ├── ConfigReader.kt      # Configuration management
│   │   │   │   └── DriverFactory.kt     # Playwright driver management
│   │   │   ├── 📁 utils/         # Utility classes
│   │   │   │   └── WaitHelper.kt        # Wait operations helper
│   │   │   └── 📁 constants/     # Constants
│   │   │       └── Paths.kt            # Path constants
│   │   └── 📁 resources/         # Main resources
│   │       ├── config.properties       # Main configuration
│   │       └── log4j.properties        # Logging configuration
│   │
│   └── 📁 test/
│       ├── 📁 kotlin/
│       │   ├── 📁 base/          # Base test classes
│       │   │   └── BaseTest.kt          # Base class cho tất cả tests
│       │   ├── 📁 pages/         # Page Object Model
│       │   │   ├── GooglePage.kt       # Google page object
│       │   │   └── LoginPage.kt        # Login page object
│       │   ├── 📁 tests/         # Test cases
│       │   │   ├── GoogleTest.kt       # Google test cases
│       │   │   └── LoginTest.kt        # Login test cases
│       │   ├── 📁 fixtures/     # Test data và fixtures
│       │   │   └── TestData.kt        # Test data constants
│       │   ├── 📁 helpers/       # Test helpers
│       │   ├── CodegenRunner.kt        # Codegen runner
│       │   └── GeneratedTest.kt        # Auto-generated test
│       └── 📁 resources/         # Test resources
│
├── 📁 screenshots/               # Screenshots từ tests
│   ├── 📁 tests/                 # Screenshots từ test runs
│   ├── 📁 failures/              # Screenshots khi test fail
│   └── 📁 success/               # Screenshots khi test pass
│
├── 📁 reports/                   # Test reports
│
├── 📄 pom.xml                    # Maven configuration
├── 📄 README.md                  # This file
├── 📄 .gitignore                 # Git ignore rules
└── 📄 package.json               # Node.js dependencies
```

> 📖 Xem chi tiết cấu trúc dự án tại [docs/PROJECT_STRUCTURE.md](docs/PROJECT_STRUCTURE.md)

## 🚀 Tính năng chính

### ✅ **Core Framework**
- **ConfigReader, DriverFactory, WaitHelper**: Chỉ chứa logic thuần, KHÔNG phụ thuộc JUnit/TestNG
- **BaseTest**: Được đặt ở `src/test/kotlin/base/`, chứa annotation JUnit, chỉ dùng cho test
- **Constants**: Tổ chức constants trong `src/main/kotlin/constants/`

### ✅ **Page Object Model**
- **LoginPage, GooglePage**: Page object cho các chức năng UI
- **WaitHelper**: Utility class cho explicit waits và element interactions

### ✅ **Configuration Management**
- External configuration qua `config.properties`
- Environment-specific settings
- Browser configuration (Chrome, Firefox, WebKit)
- Timeout và screenshot settings

### ✅ **Test Framework**
- **JUnit 5** integration (chỉ dùng trong test layer)
- Automatic screenshot capture on test failure
- Parallel execution support
- Comprehensive logging

## 🛠️ Cài đặt và Setup

### **Prerequisites**
- Java 8+
- Maven 3.6+
- Kotlin 1.9.10+

### **Quick Start**
```bash
# Clone repository
git clone <repository-url>
cd Playwright-kotlin

# Install dependencies
mvn clean install

# Run all tests
mvn test
```

## 🧪 Chạy Tests

### **Chạy tất cả tests**
```bash
mvn test
```

### **Chạy test cụ thể**
```bash
# Chạy Login tests
mvn test -Dtest=LoginTest

# Chạy Google tests
mvn test -Dtest=GoogleTest
```

### **Chạy method cụ thể**
```bash
# Chạy một test method
mvn test -Dtest=LoginTest#testSuccessfulLogin

# Chạy với pattern
mvn test -Dtest="*Test"
```

### **Chạy với configuration**
```bash
# Chạy với custom config
mvn test -DconfigFile=test-config.properties
```

## 📝 Cách sử dụng Framework

### **1. Tạo Page Object mới**

```kotlin
class MyPage(page: Page) /* không cần kế thừa BaseTest */ {
    // Selectors
    private val myButtonSelector = "#my-button"
    private val myInputSelector = "#my-input"
    // Actions
    fun clickMyButton() { /* ... */ }
    fun enterText(text: String) { /* ... */ }
    fun isButtonVisible(): Boolean { /* ... */ }
}
```

### **2. Tạo Test Case mới**

```kotlin
import org.junit.jupiter.api.*
import core.JUnitBaseTest // hoặc BaseTest nếu dùng JUnit

class MyTest : BaseTest() {
    private lateinit var myPage: MyPage
    @BeforeEach
    fun setUp() {
        myPage = MyPage(page)
    }
    @Test
    fun testMyFunctionality() {
        // Test logic ở đây
    }
}
```

### **3. Sử dụng Configuration**

```kotlin
val baseUrl = ConfigReader.getBaseUrl()
val timeout = ConfigReader.getTimeout()
val browser = ConfigReader.getBrowserType()
```

## ⚙️ Configuration

### **Browser Configuration** (`config.properties`)
```properties
# Browser settings
browser=chromium
headless=false
slowMo=1000
# URLs
baseUrl=https://www.google.com
loginUrl=https://example.com/login
# Timeouts
timeout=30
elementTimeout=10000
pageLoadTimeout=30000
# Screenshots
screenshotPath=screenshots
takeScreenshotOnFailure=true
```

### **Logging Configuration** (`log4j.properties`)
```properties
# Console logging
log4j.rootLogger=INFO, stdout, file
log4j.appender.stdout=org.apache.log4j.ConsoleAppender
log4j.appender.stdout.layout=org.apache.log4j.PatternLayout
```

## 🔧 Mở rộng Framework

### **Thêm Page Object**
1. Tạo file trong `src/test/kotlin/pages/`
2. Không cần kế thừa BaseTest, chỉ sử dụng core logic
3. Implement page-specific methods
4. Sử dụng `WaitHelper` cho element interactions

### **Thêm Test Case**
1. Tạo file trong `src/test/kotlin/tests/`
2. Kế thừa từ `BaseTest` (ở test layer)
3. Sử dụng Page Objects cho UI interactions
4. Viết assertions với JUnit 5
5. Sử dụng `TestData` từ `fixtures/` cho test data

### **Thêm Utility**
1. Tạo file trong `src/main/kotlin/utils/`
2. Implement helper methods
3. Sử dụng trong Page Objects hoặc Test Cases

### **Thêm Test Data**
1. Tạo constants trong `src/test/kotlin/fixtures/TestData.kt`
2. Tổ chức theo object/namespace
3. Sử dụng trong test cases

## 🧪 Test Examples

### **Login Test**
```kotlin
@Test
fun testSuccessfulLogin() {
    loginPage.openLoginPage()
    loginPage.waitForLoginPageLoad()
    loginPage.login("validuser", "validpassword")
    Assertions.assertTrue(loginPage.hasSuccessMessage())
    // takeScreenshot("successful-login") nếu cần
}
```

### **Google Search Test**
```kotlin
@Test
fun testGoogleSearch() {
    googlePage.openGoogle()
    googlePage.acceptCookiesIfPresent()
    googlePage.search("Playwright Kotlin")
    Assertions.assertTrue(googlePage.hasSearchResults())
    // takeScreenshot("google-search") nếu cần
}
```

## 🎯 Best Practices

### **Tách biệt core và test**
- ✅ Core KHÔNG phụ thuộc JUnit/TestNG
- ✅ BaseTest chỉ nằm ở test layer
- ✅ Dễ tái sử dụng core cho nhiều dự án/framework khác nhau

### **Page Object Design**
- ✅ Mỗi trang web = 1 Page Object
- ✅ Encapsulate selectors trong Page Object
- ✅ Cung cấp meaningful method names
- ✅ Không chứa assertions trong Page Object
- ✅ Sử dụng core methods

### **Test Case Design**
- ✅ Focus vào business logic
- ✅ Sử dụng Page Objects cho UI interactions
- ✅ Viết assertions rõ ràng với JUnit 5
- ✅ Mỗi test case test 1 scenario
- ✅ Sử dụng descriptive test names

### **Configuration Management**
- ✅ Sử dụng external config files
- ✅ Hỗ trợ multiple environments
- ✅ Không hardcode values
- ✅ Environment-specific settings

### **Wait Strategy**
- ✅ Sử dụng WaitHelper
- ✅ Explicit waits cho elements
- ✅ Tránh Thread.sleep()
- ✅ Proper timeout handling

## 🐛 Troubleshooting

### **Common Issues**

1. **Driver không khởi tạo**
   ```bash
   # Kiểm tra config.properties
   cat resources/config.properties
   ```

2. **Element không tìm thấy**
   ```kotlin
   // Sử dụng WaitHelper
   waitHelper.waitForElement(selector)
   ```

3. **Test fail**
   ```bash
   # Kiểm tra screenshots
   ls screenshots/
   ```

### **Debug Mode**
```bash
# Chạy với debug logging
mvn test -DlogLevel=DEBUG
# Chạy single test với verbose output
mvn test -Dtest=LoginTest#testSuccessfulLogin -X
```

## 📊 Reporting

Framework hỗ trợ:
- ✅ **Screenshot capture** tự động khi test fail
- ✅ **Console logging** với log4j
- ✅ **File logging** cho debugging
- ✅ **JUnit 5 test reports**
- ✅ **Maven Surefire reports**

## 🚀 Playwright Codegen

### **Sử dụng Codegen**
```bash
# Chạy codegen
./scripts/run-codegen.sh
# Hoặc sử dụng Playwright CLI
npx playwright codegen --target=java -o src/test/kotlin/GeneratedTest.kt
```

> 📖 Xem hướng dẫn chi tiết tại [docs/CODEGEN_GUIDE.md](docs/CODEGEN_GUIDE.md)

### **Generated Code**
- Code được tạo tự động trong `GeneratedTest.kt`
- Có thể chuyển đổi thành Page Objects
- Hỗ trợ multiple browsers

## 📈 Performance

- ✅ **Parallel execution** với JUnit 5
- ✅ **Configurable timeouts**
- ✅ **Resource cleanup** tự động
- ✅ **Memory efficient**
- ✅ **Browser reuse** options

## 🤝 Contributing

1. Follow existing code structure
2. Add tests cho new features
3. Update documentation
4. Use meaningful commit messages
5. Follow Kotlin coding conventions

## 📚 Additional Resources

- [Playwright Documentation](https://playwright.dev/)
- [Kotlin Documentation](https://kotlinlang.org/)
- [JUnit 5 User Guide](https://junit.org/junit5/docs/current/user-guide/)
- [Maven Documentation](https://maven.apache.org/)
