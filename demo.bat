@echo off
setlocal enabledelayedexpansion

echo.
echo ========================================
echo    Modern Chat Application Demo
echo ========================================
echo.

echo 🎯 This demo will start:
echo   • 1 Chat Server
echo   • 2 Chat Clients
echo.

REM Build the application
echo 🔨 Building application...
call build.bat
if %errorlevel% neq 0 (
    echo ❌ Build failed!
    pause
    exit /b 1
)

echo.
echo 🚀 Starting demo components...
echo.

REM Start server
echo 📡 Starting server...
start "Modern Chat Server" cmd /k "title Modern Chat Server && run-server.bat"

REM Wait for server to start
echo ⏳ Waiting for server to initialize...
timeout /t 3 /nobreak >nul

REM Start first client
echo 👤 Starting client 1...
start "Modern Chat Client 1" cmd /k "title Modern Chat Client 1 && run-client.bat"

REM Wait a moment
timeout /t 2 /nobreak >nul

REM Start second client
echo 👤 Starting client 2...
start "Modern Chat Client 2" cmd /k "title Modern Chat Client 2 && run-client.bat"

echo.
echo ✅ Demo setup complete!
echo.
echo 📋 Instructions:
echo   1. In the server window, you should see "Chat Server started on port 12345"
echo   2. In each client window, enter different usernames and click Connect
echo   3. Start chatting between the clients
echo   4. Try commands like /help, /users, /pm username message
echo   5. Type 'quit' in server window to stop the server
echo.
echo 🎨 Features to try:
echo   • Modern UI with emojis and colors
echo   • Real-time messaging
echo   • User list updates
echo   • Private messaging
echo   • Command system
echo.
echo Press any key to exit this demo script...
pause >nul