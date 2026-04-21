#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
分析 Native 库，尝试找到解密相关的函数
"""

import os
import re

def analyze_native_lib(lib_path):
    """分析 Native 库"""
    print(f"\n分析: {lib_path}")
    print("=" * 60)
    
    if not os.path.exists(lib_path):
        print("[✗] 文件不存在")
        return
    
    size = os.path.getsize(lib_path)
    print(f"文件大小: {size:,} bytes")
    
    # 读取文件内容
    with open(lib_path, 'rb') as f:
        data = f.read()
    
    # 搜索可能的字符串
    print("\n[1] 搜索关键字符串...")
    keywords = [
        b'dex',
        b'DEX',
        b'decrypt',
        b'encrypt',
        b'jiagu',
        b'stub',
        b'Application',
        b'ClassLoader',
        b'DexFile',
        b'loadDex',
        b'openDexFile'
    ]
    
    found_strings = []
    for keyword in keywords:
        if keyword in data:
            # 尝试提取完整字符串
            idx = data.find(keyword)
            while idx != -1:
                # 向前查找字符串开始
                start = idx
                while start > 0 and 32 <= data[start-1] < 127:
                    start -= 1
                
                # 向后查找字符串结束
                end = idx + len(keyword)
                while end < len(data) and 32 <= data[end] < 127:
                    end += 1
                
                string = data[start:end].decode('ascii', errors='ignore')
                if len(string) > 3 and string not in found_strings:
                    found_strings.append(string)
                
                idx = data.find(keyword, idx + 1)
    
    if found_strings:
        print(f"找到 {len(found_strings)} 个相关字符串:")
        for s in found_strings[:20]:  # 只显示前 20 个
            print(f"  - {s}")
    else:
        print("未找到相关字符串")
    
    # 搜索 JNI 函数
    print("\n[2] 搜索 JNI 函数...")
    jni_patterns = [
        b'Java_',
        b'JNI_OnLoad',
        b'RegisterNatives'
    ]
    
    jni_functions = []
    for pattern in jni_patterns:
        if pattern in data:
            idx = data.find(pattern)
            while idx != -1:
                # 提取函数名
                start = idx
                end = idx + len(pattern)
                while end < len(data) and (data[end] == ord('_') or (48 <= data[end] <= 57) or (65 <= data[end] <= 90) or (97 <= data[end] <= 122)):
                    end += 1
                
                func_name = data[start:end].decode('ascii', errors='ignore')
                if func_name not in jni_functions:
                    jni_functions.append(func_name)
                
                idx = data.find(pattern, idx + 1)
    
    if jni_functions:
        print(f"找到 {len(jni_functions)} 个 JNI 函数:")
        for func in jni_functions[:20]:
            print(f"  - {func}")
    else:
        print("未找到 JNI 函数")
    
    # 搜索可能的 DEX 魔数
    print("\n[3] 搜索 DEX 魔数...")
    dex_magic = b'dex\n'
    count = data.count(dex_magic)
    if count > 0:
        print(f"[!] 找到 {count} 个 DEX 魔数位置")
        idx = data.find(dex_magic)
        positions = []
        while idx != -1 and len(positions) < 5:
            positions.append(idx)
            idx = data.find(dex_magic, idx + 1)
        
        for pos in positions:
            print(f"  位置: 0x{pos:08x}")
            # 检查是否是完整的 DEX 文件
            if pos + 36 < len(data):
                file_size = int.from_bytes(data[pos+32:pos+36], 'little')
                print(f"    可能的 DEX 大小: {file_size:,} bytes")
    else:
        print("未找到 DEX 魔数")

def main():
    print("=" * 60)
    print("Native 库分析工具")
    print("=" * 60)
    
    # 分析 libnative-lib.so
    lib_paths = [
        'output/apktool/lib/arm64-v8a/libnative-lib.so',
        'output/apktool/lib/armeabi-v7a/libnative-lib.so',
        'output/apktool/lib/x86_64/libnative-lib.so',
        'output/apktool/lib/x86/libnative-lib.so'
    ]
    
    for lib_path in lib_paths:
        if os.path.exists(lib_path):
            analyze_native_lib(lib_path)
            break  # 只分析第一个找到的
    
    print("\n" + "=" * 60)
    print("分析完成")
    print("=" * 60)
    print("\n结论:")
    print("  Native 库可能包含解密逻辑，但:")
    print("  1. 代码已编译为机器码")
    print("  2. 可能使用了混淆和反调试")
    print("  3. 静态分析难以理解逻辑")
    print("  4. 需要动态调试或脱壳")
    print()

if __name__ == '__main__':
    main()
