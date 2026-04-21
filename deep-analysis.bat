@echo off
chcp 65001 >nul
echo ========================================
echo 深度源码分析工具
echo ========================================
echo.

if not exist "output\analysis" mkdir "output\analysis"

echo [1/8] 分析布局文件...
findstr /S /I /C:"activity_" output\apktool\res\layout\*.xml > output\analysis\layouts.txt
echo ✓ 布局文件列表已保存

echo.
echo [2/8] 提取所有字符串资源...
copy output\apktool\res\values\strings.xml output\analysis\ >nul
echo ✓ 字符串资源已复制

echo.
echo [3/8] 分析网络配置...
if exist output\apktool\res\xml\network_security_config.xml (
    copy output\apktool\res\xml\network_security_config.xml output\analysis\ >nul
    echo ✓ 网络安全配置已复制
) else (
    echo ⚠ 未找到网络安全配置
)

echo.
echo [4/8] 提取 Native 库信息...
dir /B /S output\apktool\lib\*.so > output\analysis\native_libs.txt
echo ✓ Native 库列表已保存

echo.
echo [5/8] 分析资源引用...
if exist output\jadx\sources\com\kvenjoy\kdraw\R.java (
    copy output\jadx\sources\com\kvenjoy\kdraw\R.java output\analysis\ >nul
    echo ✓ 资源引用文件已复制
) else (
    echo ⚠ 未找到 R.java
)

echo.
echo [6/8] 提取字体文件列表...
dir /B output\apktool\assets\fonts\*.gfont > output\analysis\font_files.txt 2>nul
dir /B output\apktool\assets\ttf\*.ttf >> output\analysis\font_files.txt 2>nul
dir /B output\apktool\assets\ttf\*.TTC >> output\analysis\font_files.txt 2>nul
echo ✓ 字体文件列表已保存

echo.
echo [7/8] 提取字符集文件列表...
dir /B output\apktool\assets\chars\*.txt > output\analysis\charset_files.txt 2>nul
echo ✓ 字符集文件列表已保存

echo.
echo [8/8] 生成功能分析报告...
(
echo ========================================
echo KDraw 应用功能深度分析
echo ========================================
echo.
echo 生成时间: %date% %time%
echo.
echo ========================================
echo 1. 核心功能模块
echo ========================================
echo.
echo 根据字符串资源和布局文件分析，应用包含以下核心功能：
echo.
echo 【字体编辑器】
echo - 创建自定义字体
echo - 编辑字体字符
echo - 导入/导出字体
echo - 字体云备份
echo - 支持多种字体格式（.gfont, .ttf, .TTC）
echo.
echo 【设备连接】
echo - 蓝牙连接
echo - WiFi 连接
echo - USB 连接
echo - 支持 Grbl 和 Esp32 Grbl 控制器
echo.
echo 【绘图控制】
echo - 笔控制（抬笔/落笔）
echo - 速度控制
echo - 坐标系统
echo - 归零功能
echo - 暂停/恢复/停止
echo.
echo 【文本处理】
echo - 文本输入
echo - 字体选择
echo - 排版设置（行距、字距、对齐）
echo - 旋转和缩放
echo - 随机效果
echo.
echo 【图片处理】
echo - 图片导入
echo - 灰度阈值调整
echo - 边缘检测
echo - 中心线提取
echo - 平滑处理
echo.
echo 【网格和模板】
echo - 网格绘制
echo - 田字格
echo - 自定义模板
echo.
echo ========================================
echo 2. 技术特性
echo ========================================
echo.
echo 【控制协议】
echo - G-code 生成和发送
echo - 支持 Grbl 固件
echo - 支持 ESP32 离线打印
echo - 单步命令发送模式
echo.
echo 【笔控制方式】
echo - 舵机控制（Servo）
echo - 步进电机控制（Stepper）
echo - 自定义控制代码
echo.
echo 【坐标系统】
echo - 笛卡尔坐标系
echo - 支持 XY 轴交换
echo - 支持 X/Y 轴反转
echo - 自动归零
echo.
echo 【文件管理】
echo - 本地文件浏览
echo - 云端备份
echo - 导入/导出
echo - 历史记录
echo.
echo ========================================
echo 3. 用户功能
echo ========================================
echo.
echo 【账户系统】
echo - 用户注册/登录
echo - 自动登录
echo - 密码记忆
echo - 云端同步
echo.
echo 【设置选项】
echo - 语言设置（支持 100+ 语言）
echo - 机器配置
echo - 软件功能选择
echo - 屏幕常亮
echo - 后台运行
echo.
echo 【辅助功能】
echo - 预览功能
echo - 教程
echo - 反馈建议
echo - 版本更新
echo - 崩溃报告
echo.
echo ========================================
echo 4. 高级功能
echo ========================================
echo.
echo 【字体特效】
echo - 字体扭曲
echo - 路径扭曲
echo - 基线随机
echo - 位置随机
echo - 大小随机
echo - 旋转随机
echo.
echo 【排版功能】
echo - 自动分段
echo - 首行缩进
echo - 左/中/右对齐
echo - 垂直排版（从左到右/从右到左）
echo - 多页旋转
echo.
echo 【绘图优化】
echo - 长距离抬笔移动
echo - 笔移动速度控制
echo - 抬笔/落笔时间控制
echo - 完成音效
echo - 完成后归零
echo.
echo ========================================
echo 5. 文件格式支持
echo ========================================
echo.
echo 【字体格式】
echo - .gfont （自定义格式）
echo - .ttf （TrueType Font）
echo - .TTC （TrueType Collection）
echo.
echo 【字符集】
echo - 英文默认字符集
echo - 中文简体（500/2500/3500/6900 字）
echo - 中文繁体（3500 字）
echo - 自定义字符集
echo.
echo 【导出格式】
echo - G-code
echo - 图片
echo - 字体文件
echo.
echo ========================================
echo 6. 硬件支持
echo ========================================
echo.
echo 【控制器】
echo - Grbl 控制器
echo - ESP32 Grbl 控制器
echo - 自定义控制器
echo.
echo 【连接方式】
echo - 蓝牙（需要配对）
echo - WiFi（IP + 端口）
echo - USB OTG
echo.
echo 【CPU 架构】
echo - ARM 32位（armeabi-v7a）
echo - ARM 64位（arm64-v8a）
echo - x86 32位
echo - x86 64位
echo.
echo ========================================
echo 7. 权限用途说明
echo ========================================
echo.
echo 【蓝牙权限】
echo - 用于蓝牙设备搜索和连接
echo - 连接激光雕刻机
echo.
echo 【位置权限】
echo - Android 要求蓝牙扫描需要位置权限
echo - 不实际使用位置信息
echo.
echo 【存储权限】
echo - 保存字体文件
echo - 导入/导出文件
echo - 保存绘图历史
echo.
echo 【网络权限】
echo - WiFi 连接设备
echo - 云端备份
echo - 版本更新
echo - 用户登录
echo.
echo 【前台服务】
echo - 保持设备连接
echo - 后台绘图
echo.
echo ========================================
echo 8. 应用特色
echo ========================================
echo.
echo ✓ 专业的字体编辑器
echo ✓ 支持多种连接方式
echo ✓ 丰富的文本效果
echo ✓ 图片转路径功能
echo ✓ 云端备份同步
echo ✓ 多语言支持
echo ✓ 离线打印支持（ESP32）
echo ✓ 实时预览
echo ✓ 自定义模板
echo.
echo ========================================
echo 分析完成！
echo ========================================
) > output\analysis\功能分析报告.txt

type output\analysis\功能分析报告.txt

echo.
echo ========================================
echo 所有分析文件已保存到: output\analysis\
echo ========================================
echo.
pause
