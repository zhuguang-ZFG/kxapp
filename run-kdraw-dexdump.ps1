[CmdletBinding()]
param(
    [string]$DeviceId,
    [string]$PackageName = "com.kvenjoy.kdraw",
    [string]$OutputRoot = "output\dexdump",
    [string]$SessionDir,
    [string]$ActivityName = ".SplashActivity",
    [switch]$NoSpawn,
    [switch]$LaunchAppIfNeeded,
    [switch]$CollectArtifactsAfter
)

Set-StrictMode -Version Latest
$ErrorActionPreference = "Stop"

. "$PSScriptRoot\dynamic-common.ps1"

$dexdumpPath = Resolve-FridaDexdumpPath
$adbPath = Resolve-AdbPath
$resolvedDeviceId = Resolve-DeviceId -AdbPath $adbPath -DeviceId $DeviceId

$sessionDir = Resolve-SessionDirectory -SessionDir $SessionDir -BasePath $OutputRoot
$logPath = Join-Path $sessionDir "frida-dexdump.log"

Write-Step "Using frida-dexdump: $dexdumpPath"
Write-Step "Using device: $resolvedDeviceId"
Write-Step "Output directory: $sessionDir"

$metadata = @{
    mode = "frida-dexdump"
    packageName = $PackageName
    deviceId = $resolvedDeviceId
    outputDir = $sessionDir
    activityName = $ActivityName
    spawned = (-not $NoSpawn)
}
Write-SessionMetadata -SessionDir $sessionDir -Metadata $metadata | Out-Null

$args = @("-U")
if (-not $NoSpawn) {
    Stop-AndroidPackage -AdbPath $adbPath -DeviceId $resolvedDeviceId -PackageName $PackageName
    $args += @("-f")
} elseif ($LaunchAppIfNeeded) {
    Write-Step "Force-stopping and starting package before dexdump attach"
    Stop-AndroidPackage -AdbPath $adbPath -DeviceId $resolvedDeviceId -PackageName $PackageName
    Start-Sleep -Milliseconds 800
    Start-AndroidPackage -AdbPath $adbPath -DeviceId $resolvedDeviceId -PackageName $PackageName -ActivityName $ActivityName | Out-Host
    Start-Sleep -Seconds 2
}
if ($NoSpawn) {
    $args += @("-n", $PackageName)
} else {
    $args += @($PackageName)
}
$args += @("-o", $sessionDir)

Write-Step "Writing live output to $logPath"
& $dexdumpPath @args 2>&1 | Tee-Object -FilePath $logPath

Write-Good "frida-dexdump finished"
Write-Host "DEX output: $sessionDir"

if ($CollectArtifactsAfter) {
    Write-Step "Collecting device-side artifacts after dexdump"
    & powershell -NoProfile -ExecutionPolicy Bypass -File (Join-Path $PSScriptRoot "collect-kdraw-artifacts.ps1") `
        -DeviceId $resolvedDeviceId `
        -PackageName $PackageName `
        -SessionDir $sessionDir
} else {
    & powershell -NoProfile -ExecutionPolicy Bypass -File (Join-Path $PSScriptRoot "summarize-kdraw-session.ps1") `
        -SessionDir $sessionDir
}
