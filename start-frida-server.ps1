[CmdletBinding()]
param(
    [string]$DeviceId,
    [string]$FridaServerPath,
    [string]$RemotePath = "/data/local/tmp/frida-server"
)

Set-StrictMode -Version Latest
$ErrorActionPreference = "Stop"

. "$PSScriptRoot\dynamic-common.ps1"

$adbPath = Resolve-AdbPath
$resolvedDeviceId = Resolve-DeviceId -AdbPath $adbPath -DeviceId $DeviceId

Write-Step "Using adb: $adbPath"
Write-Step "Using device: $resolvedDeviceId"

if (-not (Test-RootAccess -AdbPath $adbPath -DeviceId $resolvedDeviceId)) {
    throw "Root access is required to launch frida-server on the device."
}

if ($FridaServerPath) {
    if (-not (Test-Path $FridaServerPath)) {
        throw "frida-server file not found: $FridaServerPath"
    }

    $fullFridaServerPath = (Resolve-Path $FridaServerPath).Path
    Write-Step "Pushing frida-server from $fullFridaServerPath"
    Invoke-Adb -AdbPath $adbPath -DeviceId $resolvedDeviceId push $fullFridaServerPath $RemotePath | Out-Host
    Invoke-Adb -AdbPath $adbPath -DeviceId $resolvedDeviceId shell su -c "chmod 755 $RemotePath" | Out-Host
}

Write-Step "Stopping old frida-server if it exists"
try {
    Invoke-Adb -AdbPath $adbPath -DeviceId $resolvedDeviceId shell su -c "pkill -f frida-server" | Out-Null
} catch {
}

Write-Step "Starting frida-server"
Invoke-Adb -AdbPath $adbPath -DeviceId $resolvedDeviceId shell su -c "$RemotePath >/dev/null 2>&1 &" | Out-Host
Start-Sleep -Seconds 2

$fridaPs = Resolve-CommandPath -Name "frida-ps"
if ($fridaPs) {
    Write-Step "Checking frida connectivity"
    & $fridaPs -U | Out-Host
}

Write-Good "frida-server start flow completed"
Write-Host ""
Write-Host "Device ABI: $(Get-DeviceAbi -AdbPath $adbPath -DeviceId $resolvedDeviceId)"
Write-Host "Remote frida-server: $RemotePath"

