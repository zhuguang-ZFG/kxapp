[CmdletBinding()]
param()

Set-StrictMode -Version Latest
$ErrorActionPreference = "Stop"

function Write-Step {
    param([string]$Message)
    Write-Host "[*] $Message"
}

function Write-Good {
    param([string]$Message)
    Write-Host "[+] $Message" -ForegroundColor Green
}

function Write-Bad {
    param([string]$Message)
    Write-Host "[-] $Message" -ForegroundColor Red
}

function Resolve-CommandPath {
    param([Parameter(Mandatory = $true)][string]$Name)

    $cmd = Get-Command $Name -ErrorAction SilentlyContinue | Select-Object -First 1
    if ($cmd) {
        return $cmd.Source
    }

    return $null
}

function Resolve-AdbPath {
    $candidates = @()

    $fromPath = Resolve-CommandPath -Name "adb"
    if ($fromPath) {
        $candidates += $fromPath
    }

    foreach ($base in @($env:ANDROID_HOME, $env:ANDROID_SDK_ROOT)) {
        if ($base) {
            $candidates += (Join-Path $base "platform-tools\adb.exe")
        }
    }

    $candidates += @(
        (Join-Path $PSScriptRoot "tools\platform-tools\adb.exe"),
        "$env:LOCALAPPDATA\Android\Sdk\platform-tools\adb.exe",
        "C:\Program Files (x86)\Android\android-sdk\platform-tools\adb.exe",
        "C:\Program Files\Android\android-sdk\platform-tools\adb.exe",
        "C:\Android\platform-tools\adb.exe",
        "D:\Android\platform-tools\adb.exe"
    )

    foreach ($candidate in $candidates | Where-Object { $_ } | Select-Object -Unique) {
        if (Test-Path $candidate) {
            return (Resolve-Path $candidate).Path
        }
    }

    throw "ADB not found. Install Android Platform Tools or set ANDROID_HOME / ANDROID_SDK_ROOT."
}

function Resolve-FridaPath {
    $path = Resolve-CommandPath -Name "frida"
    if (-not $path) {
        throw "frida not found. Install frida-tools first."
    }
    return $path
}

function Resolve-FridaDexdumpPath {
    $path = Resolve-CommandPath -Name "frida-dexdump"
    if (-not $path) {
        throw "frida-dexdump not found. Install frida-dexdump first."
    }
    return $path
}

function Invoke-Adb {
    param(
        [Parameter(Mandatory = $true)][string]$AdbPath,
        [string]$DeviceId,
        [Parameter(ValueFromRemainingArguments = $true)][string[]]$Arguments
    )

    $finalArgs = @()
    if ($DeviceId) {
        $finalArgs += @("-s", $DeviceId)
    }
    $finalArgs += $Arguments
    & $AdbPath @finalArgs
}

function Get-ConnectedDevices {
    param([Parameter(Mandatory = $true)][string]$AdbPath)

    $lines = & $AdbPath devices
    $devices = @()
    foreach ($line in $lines) {
        if ($line -match "^(?<id>\S+)\s+device$") {
            $devices += $matches["id"]
        }
    }
    return $devices
}

function Resolve-DeviceId {
    param(
        [Parameter(Mandatory = $true)][string]$AdbPath,
        [string]$DeviceId
    )

    $devices = @(Get-ConnectedDevices -AdbPath $AdbPath)
    if ($DeviceId) {
        if ($devices -contains $DeviceId) {
            return $DeviceId
        }
        throw "Device '$DeviceId' is not connected."
    }

    if ($devices.Count -eq 1) {
        return $devices[0]
    }

    if ($devices.Count -eq 0) {
        throw "No Android device found via adb."
    }

    throw ("Multiple devices found: " + ($devices -join ", ") + ". Re-run with -DeviceId.")
}

function Test-RootAccess {
    param(
        [Parameter(Mandatory = $true)][string]$AdbPath,
        [Parameter(Mandatory = $true)][string]$DeviceId
    )

    try {
        $out = Invoke-Adb -AdbPath $AdbPath -DeviceId $DeviceId shell su -c id 2>$null
        return ($out -join "`n") -match "uid=0"
    } catch {
        return $false
    }
}

function New-SessionDirectory {
    param([string]$BasePath = "output\dynamic-analysis")

    $root = Join-Path $PSScriptRoot $BasePath
    if (-not (Test-Path $root)) {
        New-Item -ItemType Directory -Path $root | Out-Null
    }

    $name = Get-Date -Format "yyyyMMdd-HHmmss"
    $dir = Join-Path $root $name
    New-Item -ItemType Directory -Path $dir | Out-Null
    return $dir
}

function Resolve-SessionDirectory {
    param(
        [string]$SessionDir,
        [string]$BasePath = "output\dynamic-analysis"
    )

    if ($SessionDir) {
        $candidate = $SessionDir
        if (-not [System.IO.Path]::IsPathRooted($candidate)) {
            $candidate = Join-Path $PSScriptRoot $candidate
        }
        if (-not (Test-Path $candidate)) {
            New-Item -ItemType Directory -Path $candidate -Force | Out-Null
        }
        return (Resolve-Path $candidate).Path
    }

    return New-SessionDirectory -BasePath $BasePath
}

function Get-DeviceAbi {
    param(
        [Parameter(Mandatory = $true)][string]$AdbPath,
        [Parameter(Mandatory = $true)][string]$DeviceId
    )

    $abi = Invoke-Adb -AdbPath $AdbPath -DeviceId $DeviceId shell getprop ro.product.cpu.abi
    return ($abi | Select-Object -First 1).Trim()
}

function Get-PlatformToolsDownloadUrl {
    return "https://developer.android.com/studio/releases/platform-tools"
}

function Get-FridaReleasesUrl {
    return "https://github.com/frida/frida/releases"
}

function Get-AdbSearchHints {
    return @(
        "$env:LOCALAPPDATA\Android\Sdk\platform-tools\adb.exe",
        "ANDROID_HOME\platform-tools\adb.exe",
        "ANDROID_SDK_ROOT\platform-tools\adb.exe"
    )
}

function Invoke-AdbShell {
    param(
        [Parameter(Mandatory = $true)][string]$AdbPath,
        [Parameter(Mandatory = $true)][string]$DeviceId,
        [Parameter(Mandatory = $true)][string]$Command
    )

    return Invoke-Adb -AdbPath $AdbPath -DeviceId $DeviceId shell $Command
}

function Invoke-AdbShellSu {
    param(
        [Parameter(Mandatory = $true)][string]$AdbPath,
        [Parameter(Mandatory = $true)][string]$DeviceId,
        [Parameter(Mandatory = $true)][string]$Command
    )

    return Invoke-Adb -AdbPath $AdbPath -DeviceId $DeviceId shell su -c $Command
}

function Stop-AndroidPackage {
    param(
        [Parameter(Mandatory = $true)][string]$AdbPath,
        [Parameter(Mandatory = $true)][string]$DeviceId,
        [Parameter(Mandatory = $true)][string]$PackageName
    )

    Invoke-AdbShell -AdbPath $AdbPath -DeviceId $DeviceId -Command "am force-stop $PackageName" | Out-Null
}

function Start-AndroidPackage {
    param(
        [Parameter(Mandatory = $true)][string]$AdbPath,
        [Parameter(Mandatory = $true)][string]$DeviceId,
        [Parameter(Mandatory = $true)][string]$PackageName,
        [string]$ActivityName
    )

    if ($ActivityName) {
        $component = if ($ActivityName.StartsWith(".")) {
            "$PackageName/$ActivityName"
        } elseif ($ActivityName.Contains("/")) {
            $ActivityName
        } else {
            "$PackageName/$ActivityName"
        }

        return Invoke-AdbShell -AdbPath $AdbPath -DeviceId $DeviceId -Command "am start -n $component"
    }

    return Invoke-AdbShell -AdbPath $AdbPath -DeviceId $DeviceId -Command "monkey -p $PackageName -c android.intent.category.LAUNCHER 1"
}

function Get-PackageApkPaths {
    param(
        [Parameter(Mandatory = $true)][string]$AdbPath,
        [Parameter(Mandatory = $true)][string]$DeviceId,
        [Parameter(Mandatory = $true)][string]$PackageName
    )

    $lines = Invoke-AdbShell -AdbPath $AdbPath -DeviceId $DeviceId -Command "pm path $PackageName"
    $paths = @()
    foreach ($line in $lines) {
        if ($line -match '^package:(.+)$') {
            $paths += $matches[1].Trim()
        }
    }
    return $paths
}

function Get-RemoteArtifactCandidates {
    param([Parameter(Mandatory = $true)][string]$PackageName)

    return @(
        "/data/data/$PackageName",
        "/data/user/0/$PackageName",
        "/data/user_de/0/$PackageName",
        "/sdcard/Android/data/$PackageName",
        "/storage/emulated/0/Android/data/$PackageName"
    )
}

function Get-InterestingRemoteFiles {
    param(
        [Parameter(Mandatory = $true)][string]$AdbPath,
        [Parameter(Mandatory = $true)][string]$DeviceId,
        [Parameter(Mandatory = $true)][string]$PackageName,
        [string[]]$ExtraRoots
    )

    $roots = @()
    $roots += Get-RemoteArtifactCandidates -PackageName $PackageName
    $roots += "/data/app"
    if ($ExtraRoots) {
        $roots += $ExtraRoots
    }

    $escapedRoots = $roots |
        Where-Object { $_ } |
        Select-Object -Unique |
        ForEach-Object { "'$_'" }

    $findCommand = "for p in " + ($escapedRoots -join " ") + "; do if [ -e `"`$p`" ]; then find `"`$p`" -maxdepth 6 -type f \( -name '*.dex' -o -name '*.odex' -o -name '*.vdex' -o -name '*.jar' -o -name 'libjiagu*.so' -o -path '*/.jiagu/*' -o -path '*/code_cache/*' \) 2>/dev/null; fi; done"
    $lines = Invoke-AdbShellSu -AdbPath $AdbPath -DeviceId $DeviceId -Command $findCommand

    return $lines |
        ForEach-Object { $_.Trim() } |
        Where-Object { $_ -and -not $_.StartsWith("find:") } |
        Select-Object -Unique
}

function Copy-RemotePathToLocal {
    param(
        [Parameter(Mandatory = $true)][string]$AdbPath,
        [Parameter(Mandatory = $true)][string]$DeviceId,
        [Parameter(Mandatory = $true)][string]$RemotePath,
        [Parameter(Mandatory = $true)][string]$DestinationRoot
    )

    $relative = $RemotePath.TrimStart("/") -replace '[\\/:*?"<>|]', "_"
    if (-not $relative) {
        $relative = "root"
    }

    $localPath = Join-Path $DestinationRoot $relative
    $parent = Split-Path -Parent $localPath
    if ($parent -and -not (Test-Path $parent)) {
        New-Item -ItemType Directory -Path $parent -Force | Out-Null
    }

    Invoke-Adb -AdbPath $AdbPath -DeviceId $DeviceId pull $RemotePath $localPath | Out-Null
    return $localPath
}

function Write-SessionMetadata {
    param(
        [Parameter(Mandatory = $true)][string]$SessionDir,
        [Parameter(Mandatory = $true)][hashtable]$Metadata
    )

    $metadataPath = Join-Path $SessionDir "session-metadata.json"

    $merged = @{}
    if (Test-Path $metadataPath) {
        try {
            $existing = Get-Content -Path $metadataPath -Raw | ConvertFrom-Json -AsHashtable
            if ($existing) {
                foreach ($key in $existing.Keys) {
                    $merged[$key] = $existing[$key]
                }
            }
        } catch {
        }
    }

    foreach ($key in $Metadata.Keys) {
        $merged[$key] = $Metadata[$key]
    }

    $merged | ConvertTo-Json -Depth 6 | Set-Content -Path $metadataPath -Encoding UTF8
    return $metadataPath
}
