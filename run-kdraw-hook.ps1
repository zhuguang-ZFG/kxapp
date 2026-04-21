[CmdletBinding()]
param(
    [string]$DeviceId,
    [string]$PackageName = "com.kvenjoy.kdraw",
    [string]$HookScript = "frida-dump.js",
    [string]$SessionDir,
    [string]$OutputRoot = "output\dynamic-analysis",
    [string]$ActivityName = ".SplashActivity",
    [switch]$NoSpawn,
    [switch]$LaunchAppIfNeeded,
    [switch]$CollectArtifactsAfter
)

Set-StrictMode -Version Latest
$ErrorActionPreference = "Stop"

. "$PSScriptRoot\dynamic-common.ps1"

$fridaPath = Resolve-FridaPath
$adbPath = Resolve-AdbPath
$resolvedDeviceId = Resolve-DeviceId -AdbPath $adbPath -DeviceId $DeviceId

$hookPath = Join-Path $PSScriptRoot $HookScript
if (-not (Test-Path $hookPath)) {
    throw "Hook script not found: $hookPath"
}
$hookPath = (Resolve-Path $hookPath).Path

$sessionDir = Resolve-SessionDirectory -SessionDir $SessionDir -BasePath $OutputRoot
$logPath = Join-Path $sessionDir "frida-hook.log"

Write-Step "Using frida: $fridaPath"
Write-Step "Using adb: $adbPath"
Write-Step "Using device: $resolvedDeviceId"
Write-Step "Hook script: $hookPath"
Write-Step "Session directory: $sessionDir"

$metadata = @{
    mode = "frida-hook"
    packageName = $PackageName
    deviceId = $resolvedDeviceId
    hookScript = $hookPath
    activityName = $ActivityName
    spawned = (-not $NoSpawn)
}
Write-SessionMetadata -SessionDir $sessionDir -Metadata $metadata | Out-Null

$args = @("-U")
if ($NoSpawn) {
    if ($LaunchAppIfNeeded) {
        Write-Step "Force-stopping and starting package before attach"
        Stop-AndroidPackage -AdbPath $adbPath -DeviceId $resolvedDeviceId -PackageName $PackageName
        Start-Sleep -Milliseconds 800
        Start-AndroidPackage -AdbPath $adbPath -DeviceId $resolvedDeviceId -PackageName $PackageName -ActivityName $ActivityName | Out-Host
        Start-Sleep -Seconds 2
    }
    $args += @($PackageName, "-l", $hookPath)
} else {
    Stop-AndroidPackage -AdbPath $adbPath -DeviceId $resolvedDeviceId -PackageName $PackageName
    $args += @("-f", $PackageName, "-l", $hookPath)
}

Write-Step "Writing live output to $logPath"
& $fridaPath @args 2>&1 | Tee-Object -FilePath $logPath

if ($CollectArtifactsAfter) {
    Write-Step "Collecting device-side artifacts after hook session"
    & powershell -NoProfile -ExecutionPolicy Bypass -File (Join-Path $PSScriptRoot "collect-kdraw-artifacts.ps1") `
        -DeviceId $resolvedDeviceId `
        -PackageName $PackageName `
        -SessionDir $sessionDir
} else {
    & powershell -NoProfile -ExecutionPolicy Bypass -File (Join-Path $PSScriptRoot "summarize-kdraw-session.ps1") `
        -SessionDir $sessionDir
}
