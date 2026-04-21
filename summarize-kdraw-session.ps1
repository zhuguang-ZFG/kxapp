[CmdletBinding()]
param(
    [Parameter(Mandatory = $true)][string]$SessionDir
)

Set-StrictMode -Version Latest
$ErrorActionPreference = "Stop"

. "$PSScriptRoot\dynamic-common.ps1"

$resolvedSessionDir = Resolve-SessionDirectory -SessionDir $SessionDir
$hookLog = Join-Path $resolvedSessionDir "frida-hook.log"
$dexdumpLog = Join-Path $resolvedSessionDir "frida-dexdump.log"
$artifactDir = Join-Path $resolvedSessionDir "device-artifacts"
$summaryPath = Join-Path $resolvedSessionDir "dynamic-summary.md"
$metadataPath = Join-Path $resolvedSessionDir "session-metadata.json"

function Get-Matches {
    param(
        [string]$Path,
        [Parameter(Mandatory = $true)][string]$Pattern
    )

    if (-not (Test-Path $Path)) {
        return @()
    }

    $matches = Select-String -Path $Path -Pattern $Pattern -AllMatches
    if (-not $matches) {
        return @()
    }

    return $matches | ForEach-Object {
        foreach ($m in $_.Matches) {
            $m.Groups[1].Value
        }
    } | Where-Object { $_ } | Select-Object -Unique
}

function Get-LogLines {
    param(
        [string]$Path,
        [Parameter(Mandatory = $true)][string]$Pattern
    )

    if (-not (Test-Path $Path)) {
        return @()
    }

    return Select-String -Path $Path -Pattern $Pattern | ForEach-Object { $_.Line.Trim() } | Select-Object -Unique
}

$realAppCandidates = @()
$realAppCandidates += Get-Matches -Path $hookLog -Pattern 'StubApp\.a\(Context\) -> ([^ \r\n]+)'
$realAppCandidates += Get-Matches -Path $hookLog -Pattern 'LoadedApk\.makeApplication -> ([^ \r\n]+)'
$realAppCandidates += Get-Matches -Path $hookLog -Pattern 'Instrumentation\.callApplicationOnCreate -> ([^ \r\n]+)'
$realAppCandidates += Get-Matches -Path $hookLog -Pattern 'Application\.onCreate -> ([^ \r\n]+)'
$realAppCandidates += Get-Matches -Path $hookLog -Pattern 'Application\.attach -> ([^ \r\n]+)'
$realAppCandidates = $realAppCandidates | Where-Object { $_ -and $_ -ne 'com.stub.StubApp' } | Select-Object -Unique
$realAppCandidates = @($realAppCandidates)

$entryRunCandidates = @()
$entryRunCandidates += Get-Matches -Path $hookLog -Pattern 'StubApp\.strEntryApplication\(after\)=([^ \r\n]+)'
$entryRunCandidates += Get-Matches -Path $hookLog -Pattern 'ClassLoader\.loadClass(?:\(resolve=.*\))? -> ([^ \r\n]*entryRunApplication[^ \r\n]*)'
$entryRunCandidates += Get-Matches -Path $hookLog -Pattern 'Class\.forName -> ([^ \r\n]*entryRunApplication[^ \r\n]*)'
$entryRunCandidates += Get-Matches -Path $hookLog -Pattern 'enumerateLoadedClasses -> ([^ \r\n]*entryRunApplication[^ \r\n]*)'
$entryRunCandidates = $entryRunCandidates | Select-Object -Unique
$entryRunCandidates = @($entryRunCandidates)

$dexPaths = @()
$dexPaths += Get-Matches -Path $hookLog -Pattern 'DexFile\((?:String|File)\) -> (.+)'
$dexPaths += Get-Matches -Path $hookLog -Pattern 'DexClassLoader dexPath=(.+)'
$dexPaths += Get-Matches -Path $hookLog -Pattern 'PathClassLoader dexPath=(.+)'
$dexPaths += Get-Matches -Path $hookLog -Pattern 'dexElement\[\d+\]=(.+)'
$dexPaths += Get-Matches -Path $hookLog -Pattern 'dexFile\[\d+\]=(.+)'
$dexPaths = $dexPaths | Select-Object -Unique
$dexPaths = @($dexPaths)

$fridaDumpedDex = @()
$fridaDumpedDex += Get-Matches -Path $hookLog -Pattern 'DEX dumped reason=.* path=(.+)'
$fridaDumpedDex = $fridaDumpedDex | Select-Object -Unique
$fridaDumpedDex = @($fridaDumpedDex)

$nativeLoads = @()
$nativeLoads += Get-LogLines -Path $hookLog -Pattern 'Runtime\.load0'
$nativeLoads += Get-LogLines -Path $hookLog -Pattern 'Runtime\.loadLibrary0'
$nativeLoads = $nativeLoads | Select-Object -Unique
$nativeLoads = @($nativeLoads)

$hookErrors = Get-LogLines -Path $hookLog -Pattern '^\[-\]'
$hookErrors = @($hookErrors)
$dexdumpDexFiles = @()
if (Test-Path $resolvedSessionDir) {
    $dexdumpDexFiles = Get-ChildItem -Path $resolvedSessionDir -Filter *.dex -File -ErrorAction SilentlyContinue | Select-Object -ExpandProperty FullName
}

$artifactFiles = @()
if (Test-Path $artifactDir) {
    $artifactFiles = Get-ChildItem -Path $artifactDir -Recurse -File -ErrorAction SilentlyContinue |
        Where-Object { $_.Extension -in @('.dex', '.odex', '.vdex', '.jar', '.so', '.apk') } |
        Select-Object -ExpandProperty FullName
}

$metadata = @{
    summaryGeneratedAt = (Get-Date).ToString("s")
    realApplicationCandidates = $realAppCandidates
    entryRunApplicationCandidates = $entryRunCandidates
    dexSignals = $dexPaths
    fridaDumpedDex = $fridaDumpedDex
    dexdumpDexFiles = $dexdumpDexFiles
    artifactFiles = $artifactFiles
    nativeLoads = $nativeLoads
    hookErrors = $hookErrors
}
Write-SessionMetadata -SessionDir $resolvedSessionDir -Metadata $metadata | Out-Null

$lines = @()
$lines += "# Dynamic Session Summary"
$lines += ""
$lines += "Session: `$resolvedSessionDir`"
$lines += ""
$lines += "## Real Application Candidates"
if ($realAppCandidates.Count -gt 0) {
    foreach ($item in $realAppCandidates) {
        $lines += "- $item"
    }
} else {
    $lines += "- No real Application candidate parsed yet"
}
$lines += ""
$lines += "## entryRunApplication Candidates"
if ($entryRunCandidates.Count -gt 0) {
    foreach ($item in $entryRunCandidates) {
        $lines += "- $item"
    }
} else {
    $lines += "- No entryRunApplication candidate parsed yet"
}
$lines += ""
$lines += "## DEX Signals From Hook"
if ($dexPaths.Count -gt 0) {
    foreach ($item in $dexPaths) {
        $lines += "- $item"
    }
} else {
    $lines += "- No DEX path signal parsed yet"
}
$lines += ""
$lines += "## Frida Memory Dumped DEX"
if ($fridaDumpedDex.Count -gt 0) {
    foreach ($item in $fridaDumpedDex) {
        $lines += "- $item"
    }
} else {
    $lines += "- No Frida memory-dumped DEX path parsed yet"
}
$lines += ""
$lines += "## frida-dexdump Output"
if ($dexdumpDexFiles.Count -gt 0) {
    foreach ($item in $dexdumpDexFiles) {
        $lines += "- $item"
    }
} else {
    $lines += "- No .dex files found directly under session directory"
}
$lines += ""
$lines += "## Pulled Device Artifacts"
if ($artifactFiles.Count -gt 0) {
    foreach ($item in $artifactFiles) {
        $lines += "- $item"
    }
} else {
    $lines += "- No pulled device artifacts found"
}
$lines += ""
$lines += "## Native Load Signals"
if ($nativeLoads.Count -gt 0) {
    foreach ($item in $nativeLoads) {
        $lines += "- $item"
    }
} else {
    $lines += "- No native load signal parsed yet"
}
$lines += ""
$lines += "## Hook Errors"
if ($hookErrors.Count -gt 0) {
    foreach ($item in $hookErrors | Select-Object -First 20) {
        $lines += "- $item"
    }
} else {
    $lines += "- No hook errors captured"
}

$lines | Set-Content -Path $summaryPath -Encoding UTF8

Write-Good "Session summary generated"
Write-Host "Summary: $summaryPath"
