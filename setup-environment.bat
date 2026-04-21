@echo off
chcp 65001 >nul
echo ========================================
echo 脱壳环境配置向导
echo ========================================
echo.

echo 本脚本将帮助你配置 Android 逆向环境
echo.
pause

REM 检查 Python
echo [1/5] 检查 Python...
where python >nul 2>&1
if %errorlevel% neq 0 (
    echo [✗] Python 未安装
    echo.
    echo 正在打开 Python 下载页面...
    start https://www.python.org/downloads/
    echo.
    echo 请下载并安装 Python 3.x
    echo 安装时请勾选 "Add Python to PATH"
    echo.
    echo 安装完成后，请重新运行此脚本
    pause
    exit /b 1
) else (
    python --version
    echo [✓] Python 已安装
)

REM 检查 ADB
echo.
echo [2/5] 检查 Android Debug Bridge (ADB)...
where adb >nul 2>&1
if %errorlevel% neq 0 (
    echo [✗] ADB 未安装
    echo.
    echo 正在打开 Android SDK Platform Tools 下载页面...
    start https://developer.android.com/studio/releases/platform-tools
    echo.
    echo 请下载并解压 Platform Tools
    echo 然后将解压目录添加到系统 PATH 环境变量
    echo.
    echo 或者下载完整的 Android Studio
    echo.
    pause
) else (
    adb version
    echo [✓] ADB 已安装
)

REM 安装 Python 包
echo.
echo [3/5] 安装 Python 依赖包...
echo.
echo 正在安装 frida-tools...
pip install frida-tools
echo.
echo 正在安装 frida-dexdump...
pip install frida-dexdump
echo.
echo 正在安装 androguard...
pip install androguard
echo.
echo [✓] Python 包安装完成

REM 下载 frida-server
echo.
echo [4/5] 下载 frida-server...
echo.
echo frida-server 需要根据你的设备架构下载
echo.
echo 常见架构:
echo   - arm64-v8a  (大多数现代手机)
echo   - armeabi-v7a (旧手机)
echo   - x86_64     (模拟器)
echo   - x86        (旧模拟器)
echo.
echo 正在打开 frida-server 下载页面...
start https://github.com/frida/frida/releases
echo.
echo 请下载对应架构的 frida-server
echo 下载后保存到当前目录
echo.
pause

REM 推荐模拟器
echo.
echo [5/5] 推荐 Android 模拟器...
echo.
echo 如果你没有 Root 设备，推荐使用以下模拟器:
echo.
echo 1. Genymotion (推荐)
echo    - 性能好，易于 Root
echo    - 下载: https://www.genymotion.com/
echo.
echo 2. 夜神模拟器
echo    - 自带 Root
echo    - 下载: https://www.yeshen.com/
echo.
echo 3. 雷电模拟器
echo    - 自带 Root
echo    - 下载: https://www.ldmnq.com/
echo.
echo 4. MuMu 模拟器
echo    - 自带 Root
echo    - 下载: https://mumu.163.com/
echo.

set /p choice="是否打开模拟器下载页面? (y/n): "
if /i "%choice%"=="y" (
    start https://www.genymotion.com/
)

echo.
echo ========================================
echo 环境配置完成！
echo ========================================
echo.
echo 下一步:
echo   1. 启动 Android 模拟器或连接设备
echo   2. 确保设备已 Root
echo   3. 运行 auto-unpack.bat 开始脱壳
echo.
pause
