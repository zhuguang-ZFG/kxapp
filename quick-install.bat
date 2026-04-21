@echo off
chcp 65001 >nul
echo ========================================
echo 快速安装脱壳工具
echo ========================================
echo.

echo 本脚本将帮助你安装脱壳所需的工具
echo.

REM 检查 Python
echo [1/3] 检查 Python...
where python >nul 2>&1
if %errorlevel% equ 0 (
    echo [✓] Python 已安装
    python --version
) else (
    echo [✗] Python 未安装
    echo.
    echo 请先安装 Python:
    echo   1. 访问: https://www.python.org/downloads/
    echo   2. 下载最新版本
    echo   3. 安装时勾选 "Add Python to PATH"
    echo   4. 安装完成后重新运行本脚本
    echo.
    pause
    exit /b 1
)
echo.

REM 安装 Frida
echo [2/3] 安装 Frida 工具...
echo.
echo 正在安装 frida-tools...
pip install frida-tools
echo.
echo 正在安装 frida-dexdump...
pip install frida-dexdump
echo.

if %errorlevel% equ 0 (
    echo [✓] Frida 工具安装成功
) else (
    echo [✗] Frida 工具安装失败
    echo.
    echo 请检查网络连接或手动安装:
    echo   pip install frida-tools frida-dexdump
    echo.
    pause
    exit /b 1
)
echo.

REM 检查 ADB
echo [3/3] 检查 ADB...
where adb >nul 2>&1
if %errorlevel% equ 0 (
    echo [✓] ADB 已安装
    adb version | findstr "Android Debug Bridge"
) else (
    echo [✗] ADB 未安装
    echo.
    echo 请安装 Android SDK Platform Tools:
    echo   1. 访问: https://developer.android.com/studio/releases/platform-tools
    echo   2. 下载 Windows 版本
    echo   3. 解压到任意目录（例如 C:\platform-tools\）
    echo   4. 添加到 PATH 环境变量:
    echo      - 右键 "此电脑" → "属性"
    echo      - 点击 "高级系统设置"
    echo      - 点击 "环境变量"
    echo      - 在 "系统变量" 中找到 "Path"
    echo      - 点击 "编辑" → "新建"
    echo      - 添加解压目录路径
    echo      - 点击 "确定" 保存
    echo   5. 重启命令行
    echo.
)
echo.

REM 总结
echo ========================================
echo 安装完成
echo ========================================
echo.

echo 已安装的工具:
pip show frida-tools | findstr "Name Version"
pip show frida-dexdump | findstr "Name Version"
echo.

echo ========================================
echo 下一步操作
echo ========================================
echo.

where adb >nul 2>&1
if %errorlevel% equ 0 (
    echo [✓] 所有工具已安装
    echo.
    echo 下一步:
    echo   1. 准备 Root 设备或模拟器
    echo      推荐: Genymotion (https://www.genymotion.com/)
    echo.
    echo   2. 下载 frida-server
    echo      a. 连接设备后运行: adb shell getprop ro.product.cpu.abi
    echo      b. 访问: https://github.com/frida/frida/releases
    echo      c. 根据架构下载对应版本
    echo      d. 解压并重命名为 frida-server
    echo.
    echo   3. 运行环境检查
    echo      check-environment.bat
    echo.
    echo   4. 开始脱壳
    echo      auto-unpack.bat
    echo.
) else (
    echo [✗] ADB 未安装
    echo.
    echo 请先安装 ADB，然后:
    echo   1. 运行 check-environment.bat 检查环境
    echo   2. 准备 Root 设备或模拟器
    echo   3. 下载 frida-server
    echo   4. 运行 auto-unpack.bat 开始脱壳
    echo.
)

echo 详细指南: 开始脱壳.md
echo.

pause
