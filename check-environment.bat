@echo off
chcp 65001 >nul
echo ========================================
echo 脱壳环境检查工具
echo ========================================
echo.

set ERROR_COUNT=0

REM 检查 Python
echo [1/5] 检查 Python...
where python >nul 2>&1
if %errorlevel% equ 0 (
    echo [✓] Python 已安装
    python --version
) else (
    echo [✗] Python 未安装
    echo     下载地址: https://www.python.org/downloads/
    set /a ERROR_COUNT+=1
)
echo.

REM 检查 ADB
echo [2/5] 检查 ADB...
where adb >nul 2>&1
if %errorlevel% equ 0 (
    echo [✓] ADB 已安装
    adb version | findstr "Android Debug Bridge"
) else (
    echo [✗] ADB 未安装
    echo     下载地址: https://developer.android.com/studio/releases/platform-tools
    set /a ERROR_COUNT+=1
)
echo.

REM 检查 Frida
echo [3/5] 检查 Frida...
pip show frida-tools >nul 2>&1
if %errorlevel% equ 0 (
    echo [✓] frida-tools 已安装
    pip show frida-tools | findstr "Version:"
) else (
    echo [✗] frida-tools 未安装
    echo     安装命令: pip install frida-tools
    set /a ERROR_COUNT+=1
)

pip show frida-dexdump >nul 2>&1
if %errorlevel% equ 0 (
    echo [✓] frida-dexdump 已安装
    pip show frida-dexdump | findstr "Version:"
) else (
    echo [✗] frida-dexdump 未安装
    echo     安装命令: pip install frida-dexdump
    set /a ERROR_COUNT+=1
)
echo.

REM 检查设备
echo [4/5] 检查 Android 设备...
where adb >nul 2>&1
if %errorlevel% equ 0 (
    adb devices | findstr "device$" >nul
    if %errorlevel% equ 0 (
        echo [✓] 设备已连接
        adb devices
    ) else (
        echo [✗] 未检测到设备
        echo     请启动模拟器或连接真实设备
        set /a ERROR_COUNT+=1
    )
) else (
    echo [✗] 无法检查设备（ADB 未安装）
    set /a ERROR_COUNT+=1
)
echo.

REM 检查 Root
echo [5/5] 检查 Root 权限...
where adb >nul 2>&1
if %errorlevel% equ 0 (
    adb devices | findstr "device$" >nul
    if %errorlevel% equ 0 (
        adb shell su -c "echo test" >nul 2>&1
        if %errorlevel% equ 0 (
            echo [✓] 设备已 Root
        ) else (
            echo [✗] 设备未 Root
            echo     请使用已 Root 的模拟器或设备
            set /a ERROR_COUNT+=1
        )
    ) else (
        echo [✗] 无法检查 Root（设备未连接）
        set /a ERROR_COUNT+=1
    )
) else (
    echo [✗] 无法检查 Root（ADB 未安装）
    set /a ERROR_COUNT+=1
)
echo.

REM 总结
echo ========================================
echo 检查结果
echo ========================================
echo.

if %ERROR_COUNT% equ 0 (
    echo [✓] 所有检查通过！
    echo.
    echo 你可以开始脱壳了：
    echo   1. 确保 frida-server 已下载
    echo   2. 运行 auto-unpack.bat
    echo.
) else (
    echo [✗] 发现 %ERROR_COUNT% 个问题
    echo.
    echo 请解决以上问题后再继续。
    echo.
    echo 详细指南:
    echo   - 开始脱壳.md
    echo   - manual-unpack-guide.md
    echo.
)

REM 额外信息
echo ========================================
echo 额外信息
echo ========================================
echo.

REM 检查设备架构
where adb >nul 2>&1
if %errorlevel% equ 0 (
    adb devices | findstr "device$" >nul
    if %errorlevel% equ 0 (
        echo 设备架构:
        adb shell getprop ro.product.cpu.abi
        echo.
        echo 根据架构下载 frida-server:
        echo   x86_64 → frida-server-xxx-android-x86_64.xz
        echo   x86 → frida-server-xxx-android-x86.xz
        echo   arm64-v8a → frida-server-xxx-android-arm64.xz
        echo   armeabi-v7a → frida-server-xxx-android-arm.xz
        echo.
        echo 下载地址: https://github.com/frida/frida/releases
        echo.
    )
)

REM 检查 frida-server
if exist "frida-server" (
    echo [✓] frida-server 文件存在
) else (
    echo [✗] frida-server 文件不存在
    echo     请下载并重命名为 frida-server
)
echo.

echo ========================================
echo 推荐操作
echo ========================================
echo.

if %ERROR_COUNT% gtr 0 (
    echo 1. 阅读 开始脱壳.md 了解详细步骤
    echo 2. 安装缺失的工具
    echo 3. 准备 Root 设备或模拟器
    echo 4. 重新运行本脚本检查
) else (
    echo 1. 下载 frida-server（如果还没有）
    echo 2. 运行 auto-unpack.bat 开始脱壳
    echo 3. 等待完成并查看结果
)
echo.

pause
