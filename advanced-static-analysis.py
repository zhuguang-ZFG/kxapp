#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
高级静态分析脚本 - 尝试从加固的 APK 中提取更多信息
"""

import os
import sys
import zipfile
import struct
import binascii

def analyze_apk(apk_path):
    """分析 APK 文件"""
    print("=" * 60)
    print("高级静态分析工具")
    print("=" * 60)
    print()
    
    if not os.path.exists(apk_path):
        print(f"[✗] APK 文件不存在: {apk_path}")
        return
    
    print(f"[✓] 找到 APK: {apk_path}")
    print()
    
    # 分析 APK 结构
    print("[1] 分析 APK 结构...")
    try:
        with zipfile.ZipFile(apk_path, 'r') as zf:
            files = zf.namelist()
            print(f"    文件总数: {len(files)}")
            
            # 查找 DEX 文件
            dex_files = [f for f in files if f.endswith('.dex')]
            print(f"    DEX 文件: {len(dex_files)}")
            for dex in dex_files:
                info = zf.getinfo(dex)
                print(f"      - {dex}: {info.file_size} bytes")
            
            # 查找加固相关文件
            print()
            print("[2] 查找加固相关文件...")
            jiagu_files = [f for f in files if 'jiagu' in f.lower() or 'stub' in f.lower()]
            if jiagu_files:
                print(f"    找到 {len(jiagu_files)} 个加固相关文件:")
                for f in jiagu_files:
                    info = zf.getinfo(f)
                    print(f"      - {f}: {info.file_size} bytes")
            
            # 查找 assets 中的可疑文件
            print()
            print("[3] 查找 assets 中的可疑文件...")
            asset_files = [f for f in files if f.startswith('assets/')]
            suspicious = [f for f in asset_files if not f.endswith(('.png', '.jpg', '.ttf', '.txt', '.xml', '.gfont', '.TTC'))]
            if suspicious:
                print(f"    找到 {len(suspicious)} 个可疑文件:")
                for f in suspicious:
                    info = zf.getinfo(f)
                    print(f"      - {f}: {info.file_size} bytes")
                    
                    # 尝试读取文件头
                    try:
                        data = zf.read(f)
                        if len(data) > 0:
                            hex_header = binascii.hexlify(data[:min(32, len(data))]).decode()
                            print(f"        文件头: {hex_header}")
                            
                            # 检查是否是 DEX 文件
                            if data[:4] == b'dex\n':
                                print(f"        [!] 这是一个 DEX 文件!")
                    except:
                        pass
            
            # 分析 classes.dex
            print()
            print("[4] 分析主 DEX 文件...")
            if 'classes.dex' in files:
                dex_data = zf.read('classes.dex')
                analyze_dex(dex_data, 'classes.dex')
            
            # 查找 Native 库
            print()
            print("[5] 分析 Native 库...")
            so_files = [f for f in files if f.endswith('.so')]
            print(f"    找到 {len(so_files)} 个 Native 库:")
            
            jiagu_libs = [f for f in so_files if 'jiagu' in f]
            if jiagu_libs:
                print(f"    加固库 ({len(jiagu_libs)}):")
                for f in jiagu_libs:
                    info = zf.getinfo(f)
                    print(f"      - {f}: {info.file_size} bytes")
            
            other_libs = [f for f in so_files if 'jiagu' not in f]
            if other_libs:
                print(f"    其他库 ({len(other_libs)}):")
                for f in other_libs:
                    info = zf.getinfo(f)
                    print(f"      - {f}: {info.file_size} bytes")
    
    except Exception as e:
        print(f"[✗] 分析失败: {e}")

def analyze_dex(dex_data, name):
    """分析 DEX 文件"""
    try:
        # 检查 DEX 魔数
        magic = dex_data[:4]
        if magic != b'dex\n':
            print(f"    [✗] {name} 不是有效的 DEX 文件")
            return
        
        # 读取 DEX 版本
        version = dex_data[4:8].decode('ascii')
        print(f"    DEX 版本: {version}")
        
        # 读取文件大小
        file_size = struct.unpack('<I', dex_data[32:36])[0]
        print(f"    文件大小: {file_size} bytes")
        
        # 读取字符串数量
        string_ids_size = struct.unpack('<I', dex_data[56:60])[0]
        print(f"    字符串数量: {string_ids_size}")
        
        # 读取类型数量
        type_ids_size = struct.unpack('<I', dex_data[60:64])[0]
        print(f"    类型数量: {type_ids_size}")
        
        # 读取方法数量
        method_ids_size = struct.unpack('<I', dex_data[88:92])[0]
        print(f"    方法数量: {method_ids_size}")
        
        # 读取类数量
        class_defs_size = struct.unpack('<I', dex_data[96:100])[0]
        print(f"    类数量: {class_defs_size}")
        
        # 判断是否是加固壳
        if class_defs_size < 10:
            print(f"    [!] 类数量异常少，可能是加固壳")
        
    except Exception as e:
        print(f"    [✗] DEX 分析失败: {e}")

def search_encrypted_dex():
    """搜索可能的加密 DEX 文件"""
    print()
    print("=" * 60)
    print("[6] 搜索可能的加密 DEX 文件...")
    print("=" * 60)
    print()
    
    search_paths = [
        'output/apktool/assets',
        'output/apktool/lib',
        'output/apktool/res/raw'
    ]
    
    for search_path in search_paths:
        if not os.path.exists(search_path):
            continue
        
        print(f"搜索目录: {search_path}")
        for root, dirs, files in os.walk(search_path):
            for file in files:
                filepath = os.path.join(root, file)
                try:
                    with open(filepath, 'rb') as f:
                        data = f.read(4)
                        if data == b'dex\n':
                            print(f"  [!] 找到 DEX 文件: {filepath}")
                except:
                    pass

def analyze_jiagu_structure():
    """分析 360 加固结构"""
    print()
    print("=" * 60)
    print("[7] 分析 360 加固结构...")
    print("=" * 60)
    print()
    
    # 读取加固标识
    jgapp_path = 'output/apktool/assets/.jgapp'
    if os.path.exists(jgapp_path):
        with open(jgapp_path, 'r') as f:
            jiagu_id = f.read().strip()
            print(f"加固标识: {jiagu_id}")
    
    # 分析加固库
    lib_paths = [
        'output/apktool/lib/armeabi-v7a',
        'output/apktool/lib/arm64-v8a',
        'output/apktool/lib/x86',
        'output/apktool/lib/x86_64'
    ]
    
    print()
    print("加固库分析:")
    for lib_path in lib_paths:
        if not os.path.exists(lib_path):
            continue
        
        arch = os.path.basename(lib_path)
        print(f"\n  架构: {arch}")
        
        for file in os.listdir(lib_path):
            if 'jiagu' in file:
                filepath = os.path.join(lib_path, file)
                size = os.path.getsize(filepath)
                print(f"    - {file}: {size:,} bytes")

def main():
    apk_path = 'kdraw.apk'
    
    if len(sys.argv) > 1:
        apk_path = sys.argv[1]
    
    analyze_apk(apk_path)
    search_encrypted_dex()
    analyze_jiagu_structure()
    
    print()
    print("=" * 60)
    print("分析完成")
    print("=" * 60)
    print()
    print("结论:")
    print("  1. 应用使用 360 加固保护")
    print("  2. 真实 DEX 文件被加密")
    print("  3. 静态分析无法获取真实代码")
    print("  4. 需要动态脱壳才能获取源码")
    print()
    print("推荐方案:")
    print("  - 使用 Frida + frida-dexdump")
    print("  - 使用 BlackDex")
    print("  - 使用 FART")
    print()

if __name__ == '__main__':
    main()
