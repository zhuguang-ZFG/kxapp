@echo off
echo ========================================
echo APK 逆向工程工具
echo ========================================
echo.

REM 创建输出目录
if not exist "output" mkdir output
if not exist "output\apktool" mkdir output\apktool
if not exist "output\jadx" mkdir output\jadx

echo [1/3] 使用 APKTool 反编译资源和 Smali 代码...
tools\apktool.bat d kdraw.apk -o output\apktool -f
if %errorlevel% neq 0 (
    echo APKTool 反编译失败！
    pause
    exit /b 1
)
echo APKTool 反编译完成！

echo.
echo [2/3] 使用 JADX 反编译为 Java 源代码...
tools\jadx\bin\jadx.bat kdraw.apk -d output\jadx --show-bad-code
if %errorlevel% neq 0 (
    echo JADX 反编译失败！
    pause
    exit /b 1
)
echo JADX 反编译完成！

echo.
echo [3/3] 生成分析报告...
echo ======================================== > output\README.txt
echo APK 逆向工程结果 >> output\README.txt
echo ======================================== >> output\README.txt
echo. >> output\README.txt
echo 文件: kdraw.apk >> output\README.txt
echo 时间: %date% %time% >> output\README.txt
echo. >> output\README.txt
echo 目录说明: >> output\README.txt
echo - output\apktool\  : APKTool 输出（Smali 代码、资源文件、AndroidManifest.xml） >> output\README.txt
echo - output\jadx\     : JADX 输出（Java 源代码） >> output\README.txt
echo. >> output\README.txt
echo 主要文件: >> output\README.txt
echo - AndroidManifest.xml : 应用清单文件 >> output\README.txt
echo - smali/              : Smali 字节码 >> output\README.txt
echo - res/                : 资源文件 >> output\README.txt
echo - sources/            : Java 源代码 >> output\README.txt
echo - resources/          : 解码后的资源 >> output\README.txt
echo ======================================== >> output\README.txt

echo.
echo ========================================
echo 逆向工程完成！
echo ========================================
echo.
echo 输出目录: output\
echo - APKTool 输出: output\apktool\
echo - JADX 输出: output\jadx\
echo.
pause
