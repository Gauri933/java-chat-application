@echo off
setlocal enabledelayedexpansion

echo.
echo ========================================
echo    Modern Chat Application Builder
echo ========================================
echo.

REM Check if Java is installed
java -version >nul 2>&1
if %errorlevel% neq 0 (
    echo ❌ Error: Java is not installed or not in PATH
    echo Please install Java JDK 8 or higher
    pause
    exit /b 1
)

echo ✅ Java found
echo.

REM Create directories
if not exist "bin" mkdir bin
if not exist "logs" mkdir logs
if not exist "lib" mkdir lib

echo 🔨 Building Modern Chat Application...
echo.

REM Clean previous build
if exist "bin\*.class" (
    echo 🧹 Cleaning previous build...
    del /q bin\*.class
)

REM Compile common classes
echo 📦 Compiling common classes...
javac -d bin -cp . src/common/*.java
if %errorlevel% neq 0 (
    echo ❌ Error compiling common classes
    pause
    exit /b 1
)
echo ✅ Common classes compiled

REM Compile server classes
echo 🖥️ Compiling server classes...
javac -d bin -cp bin src/server/*.java
if %errorlevel% neq 0 (
    echo ❌ Error compiling server classes
    pause
    exit /b 1
)
echo ✅ Server classes compiled

REM Compile client classes
echo 💻 Compiling client classes...
javac -d bin -cp bin src/client/*.java
if %errorlevel% neq 0 (
    echo ❌ Error compiling client classes
    pause
    exit /b 1
)
echo ✅ Client classes compiled

echo.
echo 🎉 Build completed successfully!
echo.
echo 📋 Available commands:
echo   • Start Server:    run-server.bat
echo   • Start Client:    run-client.bat
echo   • Run Demo:        demo.bat
echo   • Clean Build:     clean.bat
echo.
pause