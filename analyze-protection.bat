@echo off
chcp 65001 >nul
echo ========================================
echo APK 加固检测工具
echo ========================================
echo.

echo [检测结果]
echo.
echo ✓ 检测到 360 加固保护（梆梆加固）
echo.
echo [加固特征]
echo - Application 类: com.stub.StubApp
echo - 加密文件: assets/.jgapp
echo - 加固库:
echo   • libjiagu.so (ARM 32位)
echo   • libjiagu_a64.so (ARM 64位)
echo   • libjiagu_x86.so (x86 32位)
echo   • libjiagu_x64.so (x64 64位)
echo.
echo [影响]
echo ✓ 可以分析: AndroidManifest.xml、资源文件、布局
echo ✗ 无法分析: 业务逻辑代码（已加密）
echo.
echo [脱壳建议]
echo.
echo 推荐使用以下工具进行脱壳:
echo.
echo 1. Frida + frida-dexdump
echo    - 需要 root 设备或模拟器
echo    - 动态脱壳，效果最好
echo    - 命令: frida-dexdump -U -f com.kvenjoy.kdraw
echo.
echo 2. BlackDex
echo    - 需要 root 设备
echo    - 安装 BlackDex APK
echo    - 在应用中选择目标应用脱壳
echo.
echo 3. FART
echo    - 需要刷入 FART 框架
echo    - 支持主动调用脱壳
echo    - 效果好但配置复杂
echo.
echo 4. GDA (GJoy Dex Analyzer)
echo    - 静态分析工具
echo    - 可以尝试自动脱壳
echo    - 下载: http://www.gda.wiki:9090/
echo.
echo [在线检测工具]
echo - 腾讯金刚审计: https://service.security.tencent.com/kingkong
echo - 360 显微镜: https://appscan.360.cn/
echo - 梆梆安全: https://dev.bangcle.com/
echo.
echo ========================================
echo 详细信息请查看: output\逆向分析报告.md
echo ========================================
echo.
pause
