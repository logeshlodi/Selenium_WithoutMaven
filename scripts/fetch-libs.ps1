# Downloads every jar listed in libraries.txt from Maven Central into lib\.
# Windows version of scripts/fetch-libs.sh (see that file for why it exists).
#
# Usage:   powershell -ExecutionPolicy Bypass -File scripts\fetch-libs.ps1
# Mirror:  $env:MAVEN_REPO_URL = "https://my.mirror/maven2"
$ErrorActionPreference = "Stop"
$ProgressPreference = "SilentlyContinue"   # makes Invoke-WebRequest much faster

$projectDir = Split-Path -Parent $PSScriptRoot
$manifest = Join-Path $projectDir "libraries.txt"
$libDir = Join-Path $projectDir "lib"
$repoUrl = if ($env:MAVEN_REPO_URL) { $env:MAVEN_REPO_URL } else { "https://repo1.maven.org/maven2" }

New-Item -ItemType Directory -Force -Path $libDir | Out-Null
$wanted = @()

foreach ($line in Get-Content $manifest) {
    $line = $line.Trim()
    if ($line -eq "" -or $line.StartsWith("#")) { continue }
    $parts = $line -split "\s+"
    $coords = $parts[0].Split(":")
    $checksum = $parts[1].ToLower()
    $group, $artifact, $version = $coords[0], $coords[1], $coords[2]
    $jar = "$artifact-$version.jar"
    $wanted += $jar
    $target = Join-Path $libDir $jar

    if ((Test-Path $target) -and ((Get-FileHash $target -Algorithm SHA256).Hash.ToLower() -eq $checksum)) {
        continue
    }

    $url = "$repoUrl/$($group.Replace('.', '/'))/$artifact/$version/$jar"
    Write-Host "Downloading $jar"
    # Up to 3 tries: mirrors and proxies sometimes fail for a moment.
    for ($attempt = 1; $attempt -le 3; $attempt++) {
        try { Invoke-WebRequest -Uri $url -OutFile "$target.part" -UseBasicParsing; break }
        catch {
            if ($attempt -eq 3) { throw "Could not download $url" }
            Write-Host "  try $attempt failed, retrying..."
            Start-Sleep -Seconds ($attempt * 2)
        }
    }
    $actual = (Get-FileHash "$target.part" -Algorithm SHA256).Hash.ToLower()
    if ($actual -ne $checksum) {
        Remove-Item "$target.part"
        throw "Checksum mismatch for $jar (expected $checksum, got $actual)"
    }
    Move-Item -Force "$target.part" $target
}

Get-ChildItem $libDir -Filter *.jar | Where-Object { $wanted -notcontains $_.Name } | ForEach-Object {
    Write-Host "Removing $($_.Name) (not in libraries.txt)"
    Remove-Item $_.FullName
}

Write-Host "lib\ has $($wanted.Count) jars."
