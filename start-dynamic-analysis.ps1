[CmdletBinding()]
param(
    [string]$DeviceId,
    [string]$FridaServerPath,
    [switch]$SkipDexdump,
    [switch]$SkipHook,
    [string]$PackageName = "com.kvenjoy.kdraw",
    [string]$ActivityName = ".SplashActivity",
    [switch]$CollectArtifactsAfter
)

Set-StrictMode -Version Latest
$ErrorActionPreference = "Stop"

. "$PSScriptRoot\dynamic-common.ps1"

Write-Step "Running preflight check"
$checkArgs = @(
    "-NoProfile",
    "-ExecutionPolicy", "Bypass",
    "-File", (Join-Path $PSScriptRoot "check-dynamic-env.ps1")
)
if ($DeviceId) {
    $checkArgs += @("-DeviceId", $DeviceId)
}
if ($FridaServerPath) {
    $checkArgs += @("-FridaServerPath", $FridaServerPath)
}

& powershell @checkArgs
if ($LASTEXITCODE -ne 0) {
    throw "Preflight check failed."
}

if ($FridaServerPath) {
    Write-Step "Starting frida-server"
    $startArgs = @(
        "-NoProfile",
        "-ExecutionPolicy", "Bypass",
        "-File", (Join-Path $PSScriptRoot "start-frida-server.ps1"),
        "-FridaServerPath", $FridaServerPath
    )
    if ($DeviceId) {
        $startArgs += @("-DeviceId", $DeviceId)
    }
    & powershell @startArgs
    if ($LASTEXITCODE -ne 0) {
        throw "Failed to start frida-server."
    }
} else {
    Write-Step "Skipping frida-server start because -FridaServerPath was not provided"
}

$sharedSessionDir = New-SessionDirectory
Write-Step "Shared session directory: $sharedSessionDir"

if (-not $SkipHook) {
    Write-Step "Launching hook session in a new PowerShell window"
    $hookCommand = "powershell -NoExit -ExecutionPolicy Bypass -File `"$PSScriptRoot\run-kdraw-hook.ps1`""
    if ($DeviceId) {
        $hookCommand += " -DeviceId `"$DeviceId`""
    }
    $hookCommand += " -PackageName `"$PackageName`" -ActivityName `"$ActivityName`" -SessionDir `"$sharedSessionDir`""
    if ($CollectArtifactsAfter) {
        $hookCommand += " -CollectArtifactsAfter"
    }
    Start-Process powershell -ArgumentList "-NoExit", "-Command", $hookCommand | Out-Null
} else {
    Write-Step "Hook step skipped"
}

if (-not $SkipDexdump) {
    Write-Step "Launching dexdump session in a new PowerShell window"
    $dumpCommand = "powershell -NoExit -ExecutionPolicy Bypass -File `"$PSScriptRoot\run-kdraw-dexdump.ps1`""
    if ($DeviceId) {
        $dumpCommand += " -DeviceId `"$DeviceId`""
    }
    $dumpCommand += " -PackageName `"$PackageName`" -ActivityName `"$ActivityName`" -SessionDir `"$sharedSessionDir`""
    if ($CollectArtifactsAfter) {
        $dumpCommand += " -CollectArtifactsAfter"
    }
    Start-Process powershell -ArgumentList "-NoExit", "-Command", $dumpCommand | Out-Null
} else {
    Write-Step "Dexdump step skipped"
}

Write-Good "dynamic analysis launch sequence completed"
Write-Host "If both windows opened successfully, keep them running while launching the app."
Write-Host "Shared session: $sharedSessionDir"
