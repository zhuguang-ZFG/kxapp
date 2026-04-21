[CmdletBinding()]
param(
    [string]$DeviceId,
    [string]$PackageName = "com.kvenjoy.kdraw",
    [string]$SessionDir,
    [string]$OutputRoot = "output\dynamic-analysis",
    [string[]]$ExtraRemoteRoot
)

Set-StrictMode -Version Latest
$ErrorActionPreference = "Stop"

. "$PSScriptRoot\dynamic-common.ps1"

$adbPath = Resolve-AdbPath
$resolvedDeviceId = Resolve-DeviceId -AdbPath $adbPath -DeviceId $DeviceId
$resolvedSessionDir = Resolve-SessionDirectory -SessionDir $SessionDir -BasePath $OutputRoot
$artifactDir = Join-Path $resolvedSessionDir "device-artifacts"

if (-not (Test-Path $artifactDir)) {
    New-Item -ItemType Directory -Path $artifactDir -Force | Out-Null
}

Write-Step "Using adb: $adbPath"
Write-Step "Using device: $resolvedDeviceId"
Write-Step "Collecting artifacts into: $artifactDir"

$apkPaths = Get-PackageApkPaths -AdbPath $adbPath -DeviceId $resolvedDeviceId -PackageName $PackageName
$apkListPath = Join-Path $artifactDir "package-apk-paths.txt"
$apkPaths | Set-Content -Path $apkListPath -Encoding UTF8

$metadata = @{
    packageName = $PackageName
    deviceId = $resolvedDeviceId
    collectedAt = (Get-Date).ToString("s")
    apkPaths = $apkPaths
    roots = (Get-RemoteArtifactCandidates -PackageName $PackageName) + @($ExtraRemoteRoot)
}

foreach ($apkPath in $apkPaths) {
    try {
        $apkPullDir = Join-Path $artifactDir "package"
        if (-not (Test-Path $apkPullDir)) {
            New-Item -ItemType Directory -Path $apkPullDir -Force | Out-Null
        }
        $localPath = Copy-RemotePathToLocal -AdbPath $adbPath -DeviceId $resolvedDeviceId -RemotePath $apkPath -DestinationRoot $apkPullDir
        Write-Good "Pulled APK path: $apkPath -> $localPath"
    } catch {
        Write-Bad "Failed to pull APK path $apkPath : $($_.Exception.Message)"
    }
}

$files = Get-InterestingRemoteFiles -AdbPath $adbPath -DeviceId $resolvedDeviceId -PackageName $PackageName -ExtraRoots $ExtraRemoteRoot
$remoteListPath = Join-Path $artifactDir "interesting-remote-files.txt"
$files | Set-Content -Path $remoteListPath -Encoding UTF8

if (-not $files -or $files.Count -eq 0) {
    Write-Step "No interesting remote DEX/ODEX/VDEX/jiagu files found"
} else {
    Write-Step "Found $($files.Count) interesting remote files"
}

$pulled = @()
foreach ($remoteFile in $files) {
    try {
        $localPath = Copy-RemotePathToLocal -AdbPath $adbPath -DeviceId $resolvedDeviceId -RemotePath $remoteFile -DestinationRoot $artifactDir
        $pulled += $localPath
        Write-Good "Pulled artifact: $remoteFile"
    } catch {
        Write-Bad "Failed to pull $remoteFile : $($_.Exception.Message)"
    }
}

$metadata["interestingRemoteFiles"] = $files
$metadata["pulledLocalFiles"] = $pulled
$metadataPath = Write-SessionMetadata -SessionDir $resolvedSessionDir -Metadata $metadata

Write-Good "Artifact collection finished"
Write-Host "Artifact directory: $artifactDir"
Write-Host "Metadata: $metadataPath"

& powershell -NoProfile -ExecutionPolicy Bypass -File (Join-Path $PSScriptRoot "summarize-kdraw-session.ps1") `
    -SessionDir $resolvedSessionDir
