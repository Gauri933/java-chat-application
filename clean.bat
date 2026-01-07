@echo off
echo.
echo ========================================
echo    Clean Build
echo ========================================
echo.

echo 🧹 Cleaning build artifacts...

if exist "bin" (
    echo Removing bin directory...
    rmdir /s /q bin
)

if exist "logs" (
    echo Removing logs directory...
    rmdir /s /q logs
)

echo ✅ Clean completed!
echo.
echo Run build.bat to rebuild the project
pause
