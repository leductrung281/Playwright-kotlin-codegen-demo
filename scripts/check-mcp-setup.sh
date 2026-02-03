#!/bin/bash

# Get the directory where the script is located
SCRIPT_DIR="$( cd "$( dirname "${BASH_SOURCE[0]}" )" && pwd )"
PROJECT_ROOT="$( cd "$SCRIPT_DIR/.." && pwd )"

cd "$PROJECT_ROOT"

# Kiểm tra npm
if ! command -v npm &> /dev/null; then
  echo "Bạn cần cài Node.js và npm trước!"
  exit 1
fi

echo "npm đã được cài đặt: $(npm -v)"

# Kiểm tra package.json
if [ ! -f package.json ]; then
  echo "Chưa có package.json, sẽ khởi tạo..."
  npm init -y
else
  echo "Đã có package.json"
fi

# Kiểm tra MCP (cài từ GitHub)
if npm list playwright-mcp &> /dev/null; then
  echo "Đã cài MCP (playwright-mcp)"
else
  echo "Chưa cài MCP, sẽ cài đặt từ GitHub..."
  npm install microsoft/playwright-mcp --save-dev
fi

# Kiểm tra model.mcp.json
if [ ! -f model.mcp.json ]; then
  echo "Chưa có model.mcp.json, hãy tạo file này!"
  echo '{
  "scenarios": [
    {
      "name": "Google Search",
      "steps": [
        { "action": "goto", "url": "https://www.google.com" },
        { "action": "fill", "selector": "[name=\"q\"]", "value": "Playwright" },
        { "action": "press", "selector": "[name=\"q\"]", "key": "Enter" },
        { "action": "waitForSelector", "selector": "#search" }
      ]
    }
  ]
}' > model.mcp.json
  echo "Đã tạo file mẫu model.mcp.json. Bạn có thể chỉnh sửa lại nội dung cho phù hợp."
else
  echo "Đã có model.mcp.json"
fi

echo "\nKiểm tra hoàn tất!"

