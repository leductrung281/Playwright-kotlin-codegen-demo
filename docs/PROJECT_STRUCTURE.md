# Cấu trúc dự án

## Tổng quan

Dự án được tổ chức theo cấu trúc Maven chuẩn với sự tách biệt rõ ràng giữa production code và test code.

## Cấu trúc thư mục

```
Playwright-kotlin-mcp-agent/
│
├── 📁 .github/
│   └── 📁 workflows/              # CI/CD workflows
│       └── ci.yml                 # GitHub Actions CI workflow
│
├── 📁 docs/                       # Documentation
│   ├── CODEGEN_GUIDE.md          # Hướng dẫn sử dụng codegen
│   └── PROJECT_STRUCTURE.md       # File này
│
├── 📁 scripts/                    # Utility scripts
│   ├── run-codegen.sh            # Chạy Playwright codegen
│   ├── convert-to-kotlin.sh      # Convert Java sang Kotlin
│   └── check-mcp-setup.sh        # Kiểm tra MCP setup
│
├── 📁 src/
│   ├── 📁 main/
│   │   ├── 📁 kotlin/
│   │   │   ├── 📁 core/          # Core framework components
│   │   │   │   ├── ConfigReader.kt      # Đọc configuration
│   │   │   │   └── DriverFactory.kt     # Quản lý Playwright driver
│   │   │   ├── 📁 utils/         # Utility classes
│   │   │   │   └── WaitHelper.kt        # Wait operations helper
│   │   │   └── 📁 constants/     # Constants
│   │   │       └── Paths.kt            # Path constants
│   │   └── 📁 resources/         # Main resources
│   │       ├── config.properties       # Configuration file
│   │       └── log4j.properties        # Logging configuration
│   │
│   └── 📁 test/
│       ├── 📁 kotlin/
│       │   ├── 📁 base/          # Base test classes
│       │   │   └── BaseTest.kt          # Base class cho tất cả tests
│       │   ├── 📁 pages/          # Page Object Model
│       │   │   ├── GooglePage.kt        # Google page object
│       │   │   └── LoginPage.kt         # Login page object
│       │   ├── 📁 tests/         # Test cases
│       │   │   ├── GoogleTest.kt        # Google test cases
│       │   │   └── LoginTest.kt         # Login test cases
│       │   ├── 📁 fixtures/      # Test data và fixtures
│       │   │   └── TestData.kt         # Test data constants
│       │   ├── 📁 helpers/       # Test helpers
│       │   ├── CodegenRunner.kt        # Codegen runner
│       │   └── GeneratedTest.kt         # Auto-generated test
│       └── 📁 resources/         # Test resources
│
├── 📁 screenshots/               # Screenshots từ tests
│   ├── 📁 tests/                 # Screenshots từ test runs
│   ├── 📁 failures/              # Screenshots khi test fail
│   └── 📁 success/               # Screenshots khi test pass
│
├── 📁 reports/                   # Test reports
│
├── 📁 target/                    # Maven build output (gitignored)
│
├── 📄 pom.xml                    # Maven configuration
├── 📄 README.md                  # Main documentation
├── 📄 .gitignore                 # Git ignore rules
├── 📄 package.json               # Node.js dependencies
└── 📄 model.mcp.json            # MCP model configuration
```

## Mô tả các thư mục

### `.github/workflows/`
Chứa các GitHub Actions workflows cho CI/CD.

### `docs/`
Tất cả documentation của dự án.

### `scripts/`
Các utility scripts để hỗ trợ development và testing.

### `src/main/kotlin/`
Production code, không phụ thuộc vào test framework.

- **`core/`**: Core framework components (ConfigReader, DriverFactory)
- **`utils/`**: Utility classes (WaitHelper)
- **`constants/`**: Constants (Paths)

### `src/test/kotlin/`
Test code, có thể phụ thuộc vào test framework (JUnit).

- **`base/`**: Base test classes
- **`pages/`**: Page Object Model classes
- **`tests/`**: Test cases
- **`fixtures/`**: Test data và fixtures
- **`helpers/`**: Test helper classes

### `screenshots/`
Screenshots được tổ chức theo category:
- `tests/`: Screenshots từ test runs thông thường
- `failures/`: Screenshots khi test fail
- `success/`: Screenshots khi test pass

### `reports/`
Test reports từ Maven Surefire và các reporting tools khác.

## Best Practices

1. **Tách biệt core và test**: Core code không phụ thuộc JUnit/TestNG
2. **Page Object Model**: Mỗi trang web = 1 Page Object
3. **Constants**: Sử dụng constants cho paths và configuration
4. **Test Data**: Tách test data vào fixtures
5. **Screenshots**: Tổ chức screenshots theo category
6. **Documentation**: Giữ documentation trong `docs/`
7. **Scripts**: Tất cả scripts trong `scripts/`

