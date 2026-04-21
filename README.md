# kdraw.apk 逆向工程项目

## 🎉 环境配置完成！

所有逆向工程工具已成功下载并配置完成。

## 📦 已安装的工具

- ✅ **APKTool 2.12.0** - APK 反编译工具
- ✅ **JADX 1.5.5** - DEX 转 Java 反编译工具
- ✅ **Microsoft OpenJDK 17** - Java 运行环境

## 🚀 快速开始

### 方法 1: 一键反编译（已完成）

反编译已经完成！查看结果：

```bash
# 查看反编译输出
cd output
```

### 方法 2: 使用 JADX GUI（推荐）

双击运行图形界面：

```bash
open-jadx-gui.bat
```

JADX GUI 提供了更友好的代码浏览体验，包括：
- 代码搜索
- 交叉引用
- 代码导航
- 资源查看

### 方法 3: 手动使用工具

#### 使用 APKTool 反编译

```bash
tools\apktool.bat d kdraw.apk -o output_custom
```

#### 使用 JADX 命令行

```bash
tools\jadx-cli.bat kdraw.apk -d output_custom
```

## 📂 目录结构

```
kxapp/
├── kdraw.apk                  # 原始 APK 文件
├── tools/                     # 逆向工程工具
│   ├── apktool.jar           # APKTool
│   ├── apktool.bat           # APKTool 启动脚本
│   ├── jadx/                 # JADX 工具
│   └── jdk/                  # Java 运行环境
├── output/                    # 反编译输出目录
│   ├── apktool/              # APKTool 输出
│   ├── jadx/                 # JADX 输出
│   └── 逆向分析报告.md       # 详细分析报告
├── decompile.bat             # 一键反编译脚本
├── open-jadx-gui.bat         # 打开 JADX GUI
└── README.md                 # 本文件
```

## 📊 反编译结果

### 重要发现

⚠️ **该 APK 已被 360 加固保护！**

- 真实代码被加密存储
- 需要脱壳才能获取完整源代码
- 当前可以分析：资源文件、布局、清单文件

### 查看分析报告

详细的逆向分析报告：

```bash
output/逆向分析报告.md
```

报告包含：
- 应用基本信息
- 权限分析
- 功能模块分析
- 加固检测结果
- 进一步分析建议

## 🔍 主要输出文件

### APKTool 输出 (output/apktool/)

- `AndroidManifest.xml` - 应用清单文件
- `res/` - 所有资源文件（布局、图片、字符串等）
- `smali/` - Smali 字节码
- `assets/` - 资产文件（字体、字符集等）

### JADX 输出 (output/jadx/)

- `sources/` - Java 源代码
- `resources/` - 资源文件

## 🛠️ 常用命令

### 重新反编译

```bash
decompile.bat
```

### 查看 APK 信息

```bash
tools\apktool.bat d kdraw.apk
```

### 重新打包 APK

```bash
tools\apktool.bat b output/apktool -o kdraw_modified.apk
```

### 签名 APK

需要先生成密钥：

```bash
keytool -genkey -v -keystore my-release-key.jks -keyalg RSA -keysize 2048 -validity 10000 -alias my-key-alias
```

然后签名：

```bash
jarsigner -verbose -sigalg SHA1withRSA -digestalg SHA1 -keystore my-release-key.jks kdraw_modified.apk my-key-alias
```

## 📚 应用信息

- **应用名称**: KDraw
- **包名**: com.kvenjoy.kdraw
- **版本**: 1.9.2 (52)
- **用途**: 激光雕刻机控制应用
- **主要功能**:
  - 字体编辑
  - 蓝牙/WiFi 设备连接
  - 雕刻预览
  - 文件管理

## 🔐 安全提示

1. 本项目仅用于学习和研究目的
2. 请遵守相关法律法规
3. 不要用于非法用途
4. 修改应用可能违反服务条款

## 🆘 常见问题

### Q: 为什么反编译的代码很少？

A: 该 APK 使用了 360 加固保护，真实代码被加密。需要进行脱壳操作才能获取完整代码。

### Q: 如何脱壳？

A: 可以使用以下工具：
- Frida + frida-dexdump
- BlackDex
- FART
- GDA (需要 root 设备)

### Q: 可以修改应用吗？

A: 可以修改资源文件和布局，但修改业务逻辑需要先脱壳。修改后需要重新签名。

### Q: JADX GUI 打不开？

A: 确保 Java 环境正确配置。可以尝试手动设置 JAVA_HOME 环境变量。

## 📖 参考资源

- [APKTool 官方文档](https://apktool.org/)
- [JADX GitHub](https://github.com/skylot/jadx)
- [Android 逆向工程指南](https://github.com/android-reverse-engineering)

## 📝 更新日志

- **2026-04-20**: 初始化项目，完成工具配置和首次反编译

---

**项目状态**: ✅ 工具配置完成 | ✅ 基础反编译完成 | ⚠️ 需要脱壳进行深入分析
