@echo off
echo 正在启动 JADX GUI...
echo.
echo 提示: JADX GUI 将打开 kdraw.apk 文件
echo 你可以在图形界面中浏览反编译的代码
echo.

set JAVA_HOME=%~dp0tools\jdk\jdk-17.0.18+8
set PATH=%JAVA_HOME%\bin;%PATH%

start "" "%~dp0tools\jadx\bin\jadx-gui.bat" "%~dp0kdraw.apk"

echo JADX GUI 已启动！
echo.
pause
