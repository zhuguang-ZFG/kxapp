[CmdletBinding()]
param(
    [string]$DeviceId,
    [string]$FridaServerPath
)

Set-StrictMode -Version Latest
$ErrorActionPreference = "Stop"

. "$PSScriptRoot\dynamic-common.ps1"

$failed = $false

Write-Step "Checking local dynamic analysis environment"

try {
    $fridaPath = Resolve-FridaPath
    Write-Good "frida found: $fridaPath"
} catch {
    $failed = $true
    Write-Bad $_.Exception.Message
    Write-Host "Install command: pip install frida-tools"
}

try {
    $dexdumpPath = Resolve-FridaDexdumpPath
    Write-Good "frida-dexdump found: $dexdumpPath"
} catch {
    $failed = $true
    Write-Bad $_.Exception.Message
    Write-Host "Install command: pip install frida-dexdump"
}

$adbPath = $null
try {
    $adbPath = Resolve-AdbPath
    Write-Good "adb found: $adbPath"
} catch {
    $failed = $true
    Write-Bad $_.Exception.Message
    Write-Host "Download Android Platform Tools: $(Get-PlatformToolsDownloadUrl)"
    Write-Host "Expected adb locations:"
    foreach ($hint in Get-AdbSearchHints) {
        Write-Host "  - $hint"
    }
}

if ($adbPath) {
    try {
        $resolvedDeviceId = Resolve-DeviceId -AdbPath $adbPath -DeviceId $DeviceId
        Write-Good "device found: $resolvedDeviceId"
        Write-Good "device abi: $(Get-DeviceAbi -AdbPath $adbPath -DeviceId $resolvedDeviceId)"

        if (Test-RootAccess -AdbPath $adbPath -DeviceId $resolvedDeviceId) {
            Write-Good "root access available"
        } else {
            $failed = $true
            Write-Bad "root access unavailable"
        }
    } catch {
        $failed = $true
        Write-Bad $_.Exception.Message
    }
}

if ($FridaServerPath) {
    if (Test-Path $FridaServerPath) {
        Write-Good "frida-server file found: $((Resolve-Path $FridaServerPath).Path)"
    } else {
        $failed = $true
        Write-Bad "frida-server file not found: $FridaServerPath"
        Write-Host "Download matching frida-server from: $(Get-FridaReleasesUrl)"
    }
} else {
    Write-Step "frida-server path not provided"
    Write-Host "When ready, pass -FridaServerPath C:\path\to\frida-server"
    Write-Host "Download frida-server from: $(Get-FridaReleasesUrl)"
}

Write-Host ""
if ($failed) {
    Write-Bad "dynamic environment check failed"
    exit 1
}

Write-Good "dynamic environment check passed"
exit 0

