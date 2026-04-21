# 手动脱壳详细指南

## 📋 前置准备

### 1. 安装必要工具

#### Windows 环境

```powershell
# 安装 Python (如果未安装)
# 下载: https://www.python.org/downloads/
# 安装时勾选 "Add Python to PATH"

# 安装 Frida 工具
pip install frida-tools frida-dexdump androguard

# 下载 Android SDK Platform Tools
# 下载: https://developer.android.com/studio/releases/platform-tools
# 解压后添加到 PATH 环境变量
```

### 2. 准备 Android 设备

#### 选项 A: 使用模拟器（推荐）

**Genymotion（最推荐）**
```
1. 下载: https://www.genymotion.com/
2. 安装并注册账号
3. 创建虚拟设备 (推荐 Android 9.0+)
4. 启动虚拟设备
5. 默认已 Root
```

**夜神模拟器**
```
1. 下载: https://www.yeshen.com/
2. 安装并启动
3. 默认已 Root
4. 连接: adb connect 127.0.0.1:62001
```

**雷电模拟器**
```
1. 下载: https://www.ldmnq.com/
2. 安装并启动
3. 默认已 Root
4. 连接: adb connect 127.0.0.1:5555
```

#### 选项 B: 使用真实设备

```
1. 开启开发者选项
2. 开启 USB 调试
3. Root 设备 (使用 Magisk 等工具)
4. 连接电脑
```

### 3. 下载 frida-server

```bash
# 查看设备架构
adb shell getprop ro.product.cpu.abi

# 根据架构下载对应的 frida-server
# 下载地址: https://github.com/frida/frida/releases

# 常见架构:
# - arm64-v8a: frida-server-16.x.x-android-arm64.xz
# - armeabi-v7a: frida-server-16.x.x-android-arm.xz
# - x86_64: frida-server-16.x.x-android-x86_64.xz
# - x86: frida-server-16.x.x-android-x86.xz
```

## 🚀 脱壳步骤

### 方法 1: 使用 frida-dexdump（推荐）

#### 步骤 1: 启动 frida-server

```bash
# 解压 frida-server
# Windows: 使用 7-Zip 解压 .xz 文件

# 推送到设备
adb push frida-server /data/local/tmp/

# 赋予执行权限
adb shell chmod 755 /data/local/tmp/frida-server

# 启动 frida-server
adb shell /data/local/tmp/frida-server &

# 或者在新终端中启动
adb shell
su
/data/local/tmp/frida-server
```

#### 步骤 2: 安装应用

```bash
# 安装 kdraw.apk
adb install kdraw.apk

# 或者如果已安装，卸载后重新安装
adb uninstall com.kvenjoy.kdraw
adb install kdraw.apk
```

#### 步骤 3: 执行脱壳

```bash
# 方法 A: 使用 frida-dexdump (最简单)
frida-dexdump -U -f com.kvenjoy.kdraw

# 方法 B: 使用自定义脚本
frida -U -f com.kvenjoy.kdraw -l frida-dump.js --no-pause

# 方法 C: 附加到运行中的进程
# 先启动应用，然后:
frida-dexdump -U com.kvenjoy.kdraw
```

#### 步骤 4: 等待完成

```
脱壳过程可能需要 1-5 分钟
DEX 文件会保存在当前目录
文件名类似: com.kvenjoy.kdraw_*.dex
```

#### 步骤 5: 反编译

```bash
# 使用 JADX 反编译
jadx -d unpacked_source *.dex

# 或使用 JADX GUI
jadx-gui com.kvenjoy.kdraw_*.dex
```

### 方法 2: 使用 BlackDex

#### 步骤 1: 下载并安装 BlackDex

```bash
# 下载 BlackDex APK
# GitHub: https://github.com/CodingGay/BlackDex/releases

# 安装
adb install BlackDex.apk
```

#### 步骤 2: 使用 BlackDex 脱壳

```
1. 在设备上打开 BlackDex 应用
2. 找到 "kdraw" 应用
3. 点击应用图标
4. 选择 "脱壳"
5. 等待完成
```

#### 步骤 3: 导出 DEX 文件

```bash
# DEX 文件保存在:
# /data/user/0/top.niunaijun.blackdex/files/

# 导出到电脑
adb pull /data/user/0/top.niunaijun.blackdex/files/ ./blackdex_output/
```

#### 步骤 4: 反编译

```bash
jadx -d unpacked_source blackdex_output/*.dex
```

### 方法 3: 使用 FART

#### 步骤 1: 刷入 FART ROM

```
1. 下载 FART ROM: https://github.com/hanbinglengyue/FART
2. 根据设备型号选择对应的 ROM
3. 刷入设备 (需要解锁 Bootloader)
```

#### 步骤 2: 配置脱壳目标

```bash
# 连接设备
adb shell

# 切换到 root
su

# 设置脱壳目标
echo "com.kvenjoy.kdraw" > /data/fart/target.txt
```

#### 步骤 3: 运行应用

```bash
# 启动应用
adb shell am start -n com.kvenjoy.kdraw/.SplashActivity

# FART 会自动脱壳
# 等待应用完全启动
```

#### 步骤 4: 获取 DEX 文件

```bash
# DEX 文件保存在:
# /data/fart/com.kvenjoy.kdraw/

# 导出
adb pull /data/fart/com.kvenjoy.kdraw/ ./fart_output/
```

## 🔍 验证脱壳结果

### 检查 DEX 文件

```bash
# 查看 DEX 文件大小
ls -lh *.dex

# 使用 dexdump 查看 DEX 信息
dexdump -f *.dex | head -n 50

# 检查类数量
dexdump -f *.dex | grep "Class descriptor" | wc -l
```

### 验证关键类

```bash
# 使用 JADX 搜索关键类
jadx -d unpacked_source *.dex

# 查找真实 Application
grep -r "extends Application" unpacked_source/

# 查找主要 Activity
grep -r "FontEditorActivity" unpacked_source/
grep -r "HomeActivity" unpacked_source/
```

## 🐛 常见问题

### 问题 1: frida-server 无法启动

```bash
# 检查架构是否匹配
adb shell getprop ro.product.cpu.abi

# 重新下载正确架构的 frida-server

# 检查是否已有 frida-server 在运行
adb shell ps | grep frida

# 杀死旧进程
adb shell killall frida-server
```

### 问题 2: frida-dexdump 连接失败

```bash
# 检查 frida-server 是否运行
adb shell ps | grep frida

# 检查 frida 版本是否匹配
frida --version
adb shell /data/local/tmp/frida-server --version

# 重启 frida-server
adb shell killall frida-server
adb shell /data/local/tmp/frida-server &
```

### 问题 3: 应用检测到 Frida

```bash
# 使用 Frida 反检测脚本
frida -U -f com.kvenjoy.kdraw -l frida-anti-detection.js

# 或者使用 Magisk Hide
# 在 Magisk 中隐藏 Root 状态
```

### 问题 4: DEX 文件损坏

```bash
# 尝试多次脱壳
frida-dexdump -U -f com.kvenjoy.kdraw

# 使用不同的脱壳工具
# BlackDex, FART, FDex2

# 检查 DEX 文件头
hexdump -C *.dex | head -n 5
# 应该看到: 64 65 78 0a (dex.)
```

### 问题 5: 反编译后代码混乱

```
这是正常的，360 加固会进行代码混淆

解决方法:
1. 使用 JADX 的反混淆功能
2. 手动分析和重命名
3. 使用符号恢复工具
```

## 📊 预期结果

### 脱壳成功后，你应该看到:

```
unpacked_source/
├── com/
│   └── kvenjoy/
│       └── kdraw/
│           ├── HomeActivity.java
│           ├── FontEditorActivity.java
│           ├── LoginActivity.java
│           ├── machine/
│           │   ├── CoreService.java
│           │   └── WifiSettingsActivity.java
│           ├── editor/
│           │   ├── FontEditorHomeActivity.java
│           │   └── FontEditorFullScreenActivity.java
│           ├── virtual/
│           │   └── VirtualActivity.java
│           ├── fileBrowser/
│           │   └── FileBrowserDialog.java
│           ├── utils/
│           ├── models/
│           ├── network/
│           └── database/
└── resources/
```

### 关键文件

- **Application 类**: 真实的应用入口
- **Activity 类**: 所有界面逻辑
- **Service 类**: 后台服务
- **网络类**: API 调用和通信
- **数据库类**: 数据存储
- **工具类**: 辅助功能

## 💡 高级技巧

### 1. 批量脱壳

```bash
# 创建脚本批量处理
for app in app1 app2 app3; do
    frida-dexdump -U -f $app
done
```

### 2. 自动化反编译

```bash
# 脱壳后自动反编译
frida-dexdump -U -f com.kvenjoy.kdraw && \
jadx -d unpacked_source *.dex
```

### 3. 对比分析

```bash
# 对比加固前后的代码
diff -r original_source/ unpacked_source/
```

### 4. 提取字符串

```bash
# 从 DEX 中提取所有字符串
strings *.dex > strings.txt
```

## 📚 参考资源

- [Frida 官方文档](https://frida.re/docs/)
- [frida-dexdump GitHub](https://github.com/hluwa/frida-dexdump)
- [BlackDex GitHub](https://github.com/CodingGay/BlackDex)
- [FART GitHub](https://github.com/hanbinglengyue/FART)
- [JADX GitHub](https://github.com/skylot/jadx)
- [Android 逆向工程](https://github.com/android-reverse-engineering)

## ⚠️ 重要提示

1. 脱壳仅用于学习和研究
2. 不要分发脱壳后的代码
3. 尊重知识产权
4. 遵守相关法律法规

---

**祝你脱壳成功！** 🎉

如有问题，请查看常见问题部分或搜索相关资料。
