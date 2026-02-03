#!/bin/bash

# Get the directory where the script is located
SCRIPT_DIR="$( cd "$( dirname "${BASH_SOURCE[0]}" )" && pwd )"
PROJECT_ROOT="$( cd "$SCRIPT_DIR/.." && pwd )"

cd "$PROJECT_ROOT"

echo "Starting Playwright Codegen..."
echo "This will open a browser where you can record your actions"
echo "The generated code will be saved to the specified file"
echo ""

# Kiểm tra xem có playwright CLI không
if command -v playwright &> /dev/null; then
    echo "Using system Playwright CLI..."
    playwright codegen --target=java -o src/test/kotlin/GeneratedTest.kt
else
    echo "Installing Playwright CLI..."
    npx playwright install
    npx playwright codegen --target=java -o src/test/kotlin/GeneratedTest.kt
fi

echo ""
echo "Codegen completed!"
echo "Check the generated file: src/test/kotlin/GeneratedTest.kt"

