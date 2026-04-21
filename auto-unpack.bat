@echo off
chcp 65001 >nul
echo ========================================
echo kdraw.apk 自动脱壳工具
echo ========================================
echo.

REM 检查环境
echo [1/6] 检查环境...
where python >nul 2>&1
if %errorlevel% neq 0 (
    echo [✗] Python 未安装
    echo.
    echo 请先安装 Python: https://www.python.org/downloads/
    pause
    exit /b 1
)
echo [✓] Python 已安装

where adb >nul 2>&1
if %errorlevel% neq 0 (
    echo [✗] ADB 未安装
    echo.
    echo 请安装 Android SDK Platform Tools
    echo 下载地址: https://developer.android.com/studio/releases/platform-tools
    pause
    exit /b 1
)
echo [✓] ADB 已安装

REM 检查设备
echo.
echo [2/6] 检查 Android 设备...
adb devices | findstr "device$" >nul
if %errorlevel% neq 0 (
    echo [✗] 未检测到 Android 设备
    echo.
    echo 请确保:
    echo   1. 设备已连接并开启 USB 调试
    echo   2. 或者启动 Android 模拟器
    echo.
    pause
    exit /b 1
)
echo [✓] 设备已连接

REM 检查 Root
echo.
echo [3/6] 检查 Root 权限...
adb shell su -c "echo test" >nul 2>&1
if %errorlevel% neq 0 (
    echo [✗] 设备未 Root
    echo.
    echo 脱壳需要 Root 权限，请使用以下方法之一:
    echo   1. 使用已 Root 的模拟器 (推荐 Genymotion)
    echo   2. Root 你的设备
    echo   3. 使用云手机服务
    echo.
    pause
    exit /b 1
)
echo [✓] 设备已 Root

REM 安装 Frida
echo.
echo [4/6] 安装 Frida 工具...
pip show frida-tools >nul 2>&1
if %errorlevel% neq 0 (
    echo 正在安装 frida-tools...
    pip install frida-tools
)
echo [✓] Frida 已安装

pip show frida-dexdump >nul 2>&1
if %errorlevel% neq 0 (
    echo 正在安装 frida-dexdump...
    pip install frida-dexdump
)
echo [✓] frida-dexdump 已安装

REM 推送 frida-server
echo.
echo [5/6] 配置 frida-server...
echo 请确保已下载对应架构的 frida-server
echo 下载地址: https://github.com/frida/frida/releases
echo.
set /p frida_path="请输入 frida-server 文件路径 (或按回车跳过): "

if not "%frida_path%"=="" (
    if exist "%frida_path%" (
        echo 正在推送 frida-server...
        adb push "%frida_path%" /data/local/tmp/frida-server
        adb shell chmod 755 /data/local/tmp/frida-server
        echo [✓] frida-server 已配置
        
        echo 正在启动 frida-server...
        start /B adb shell /data/local/tmp/frida-server
        timeout /t 3 >nul
        echo [✓] frida-server 已启动
    ) else (
        echo [✗] 文件不存在: %frida_path%
    )
)

REM 开始脱壳
echo.
echo [6/6] 开始脱壳...
echo.
echo 方法 1: 使用 frida-dexdump (推荐)
echo ----------------------------------------

if not exist "unpacked" mkdir unpacked

echo 正在脱壳 kdraw.apk...
echo 这可能需要几分钟，请耐心等待...
echo.

REM 检查应用是否已安装
adb shell pm list packages | findstr "com.kvenjoy.kdraw" >nul
if %errorlevel% neq 0 (
    echo 应用未安装，正在安装...
    adb install kdraw.apk
    if %errorlevel% neq 0 (
        echo [✗] 安装失败
        pause
        exit /b 1
    )
    echo [✓] 应用已安装
)

REM 使用 frida-dexdump 脱壳
echo.
echo 执行脱壳命令...
frida-dexdump -U -f com.kvenjoy.kdraw -o unpacked

if %errorlevel% equ 0 (
    echo.
    echo ========================================
    echo [✓] 脱壳成功！
    echo ========================================
    echo.
    echo DEX 文件已保存到: unpacked\
    echo.
    
    REM 使用 JADX 反编译
    echo 正在使用 JADX 反编译...
    if exist "tools\jadx\bin\jadx.bat" (
        set JAVA_HOME=%~dp0tools\jdk\jdk-17.0.18+8
        for %%f in (unpacked\*.dex) do (
            echo 反编译: %%f
            tools\jadx\bin\jadx.bat "%%f" -d "unpacked\sources_%%~nf"
        )
        echo.
        echo [✓] 反编译完成！
        echo.
        echo 源码位置: unpacked\sources_*\
    ) else (
        echo.
        echo 请手动使用 JADX 反编译 DEX 文件:
        echo   tools\jadx\bin\jadx.bat unpacked\*.dex -d unpacked\sources
    )
    
    echo.
    echo ========================================
    echo 完成！
    echo ========================================
    echo.
    echo 下一步:
    echo   1. 查看源码: unpacked\sources_*\
    echo   2. 使用 JADX GUI: tools\jadx\bin\jadx-gui.bat unpacked\*.dex
    echo.
) else (
    echo.
    echo ========================================
    echo [✗] 脱壳失败
    echo ========================================
    echo.
    echo 可能的原因:
    echo   1. frida-server 未正确启动
    echo   2. 应用检测到 Frida
    echo   3. 设备不兼容
    echo.
    echo 请尝试:
    echo   1. 重启 frida-server
    echo   2. 使用其他脱壳工具 (BlackDex, FART)
    echo   3. 查看日志: adb logcat
    echo.
)

pause
