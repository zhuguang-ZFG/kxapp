# 分析 Native 库
Write-Host "========================================" -ForegroundColor Cyan
Write-Host "Native 库分析工具" -ForegroundColor Green
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""

$libPath = "output\apktool\lib\arm64-v8a\libnative-lib.so"

if (Test-Path $libPath) {
    $fileInfo = Get-Item $libPath
    Write-Host "文件: $($fileInfo.Name)" -ForegroundColor Yellow
    Write-Host "大小: $($fileInfo.Length) 字节"
    Write-Host "修改时间: $($fileInfo.LastWriteTime)"
    Write-Host ""
    
    # 读取文件头
    $bytes = [System.IO.File]::ReadAllBytes($libPath)
    $header = $bytes[0..15]
    
    Write-Host "ELF 文件头:" -ForegroundColor Yellow
    $hexHeader = ($header | ForEach-Object { $_.ToString("X2") }) -join ' '
    Write-Host $hexHeader
    Write-Host ""
    
    # 检查是否是 ELF 文件
    if ($bytes[0] -eq 0x7F -and $bytes[1] -eq 0x45 -and $bytes[2] -eq 0x4C -and $bytes[3] -eq 0x46) {
        Write-Host "✓ 这是一个有效的 ELF 文件" -ForegroundColor Green
        
        # 架构信息
        $class = $bytes[4]
        $data = $bytes[5]
        $machine = [BitConverter]::ToUInt16($bytes, 18)
        
        Write-Host ""
        Write-Host "架构信息:" -ForegroundColor Yellow
        Write-Host "  Class: $(if ($class -eq 1) { '32-bit' } elseif ($class -eq 2) { '64-bit' } else { 'Unknown' })"
        Write-Host "  Data: $(if ($data -eq 1) { 'Little Endian' } elseif ($data -eq 2) { 'Big Endian' } else { 'Unknown' })"
        Write-Host "  Machine: $machine ($(if ($machine -eq 0xB7) { 'AArch64' } elseif ($machine -eq 0x28) { 'ARM' } else { 'Other' }))"
    } else {
        Write-Host "✗ 这不是一个有效的 ELF 文件" -ForegroundColor Red
    }
    
    Write-Host ""
    Write-Host "尝试提取字符串..." -ForegroundColor Yellow
    
    # 提取可打印字符串
    $text = [System.Text.Encoding]::ASCII.GetString($bytes)
    $strings = [regex]::Matches($text, '[\x20-\x7E]{4,}') | ForEach-Object { $_.Value }
    
    Write-Host "找到 $($strings.Count) 个字符串"
    Write-Host ""
    
    # 显示前 50 个有意义的字符串
    Write-Host "前 50 个字符串:" -ForegroundColor Yellow
    $interesting = $strings | Where-Object { 
        $_ -match 'com\.|java\.|android\.|\.so$|\.dex$|class|method|field|string|init|load|decrypt|encrypt|key|password|token|api|http|url'
    } | Select-Object -First 50
    
    if ($interesting.Count -gt 0) {
        $interesting | ForEach-Object { Write-Host "  $_" }
    } else {
        Write-Host "  未找到有意义的字符串" -ForegroundColor Gray
        Write-Host ""
        Write-Host "显示前 20 个字符串:" -ForegroundColor Yellow
        $strings | Select-Object -First 20 | ForEach-Object { Write-Host "  $_" }
    }
    
} else {
    Write-Host "✗ 文件不存在: $libPath" -ForegroundColor Red
}

Write-Host ""
Write-Host "========================================" -ForegroundColor Cyan
