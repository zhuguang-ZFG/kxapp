@echo off
chcp 65001 >nul
echo ========================================
echo APK 信息提取工具
echo ========================================
echo.

if not exist "output\extracted" mkdir "output\extracted"

echo [1/5] 提取应用基本信息...
findstr /C:"package=" /C:"versionCode=" /C:"versionName=" output\apktool\AndroidManifest.xml > output\extracted\app_info.txt
echo ✓ 已保存到: output\extracted\app_info.txt

echo.
echo [2/5] 提取权限列表...
findstr /C:"uses-permission" output\apktool\AndroidManifest.xml > output\extracted\permissions.txt
echo ✓ 已保存到: output\extracted\permissions.txt

echo.
echo [3/5] 提取 Activity 列表...
findstr /C:"<activity" output\apktool\AndroidManifest.xml > output\extracted\activities.txt
echo ✓ 已保存到: output\extracted\activities.txt

echo.
echo [4/5] 提取 Service 列表...
findstr /C:"<service" output\apktool\AndroidManifest.xml > output\extracted\services.txt
echo ✓ 已保存到: output\extracted\services.txt

echo.
echo [5/5] 复制关键文件...
copy output\apktool\AndroidManifest.xml output\extracted\ >nul
copy output\apktool\apktool.yml output\extracted\ >nul
echo ✓ 已复制 AndroidManifest.xml 和 apktool.yml

echo.
echo ========================================
echo 信息提取完成！
echo ========================================
echo.
echo 提取的文件保存在: output\extracted\
echo.
echo 文件列表:
echo - app_info.txt        : 应用基本信息
echo - permissions.txt     : 权限列表
echo - activities.txt      : Activity 列表
echo - services.txt        : Service 列表
echo - AndroidManifest.xml : 完整清单文件
echo - apktool.yml         : APK 配置信息
echo.
pause
