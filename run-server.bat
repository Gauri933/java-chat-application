@echo off
echo.
echo ========================================
echo    Modern Chat Server
echo ========================================
echo.

REM Check if build exists
if not exist "bin\server\ChatServer.class" (
    echo ❌ Server not built. Running build first...
    call build.bat
    if %errorlevel% neq 0 (
        echo ❌ Build failed
        pause
        exit /b 1
    )
)

echo 🚀 Starting Modern Chat Server...
echo 📡 Server will run on port 12345
echo 💡 Type 'quit' to stop the server
echo.

java -cp bin server.ChatServer

echo.
echo 👋 Server stopped
pause