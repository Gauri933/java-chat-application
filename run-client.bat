@echo off
echo.
echo ========================================
echo    Modern Chat Client
echo ========================================
echo.

REM Check if build exists
if not exist "bin\client\ChatClient.class" (
    echo ❌ Client not built. Running build first...
    call build.bat
    if %errorlevel% neq 0 (
        echo ❌ Build failed
        pause
        exit /b 1
    )
)

echo 🚀 Starting Modern Chat Client...
echo 💡 Make sure the server is running first!
echo.

java -cp bin client.ChatClient

echo.
echo 👋 Client closed
pause