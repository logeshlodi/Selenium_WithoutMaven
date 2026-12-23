# Compiles every example with plain javac (no Maven, no Gradle). Windows version of build.sh.
#   powershell -ExecutionPolicy Bypass -File scripts\build.ps1
$ErrorActionPreference = "Stop"
Set-Location (Split-Path -Parent $PSScriptRoot)

if (-not (Get-ChildItem lib -Filter *.jar -ErrorAction SilentlyContinue)) {
    throw "lib\ is empty. Run scripts\fetch-libs.ps1 first."
}

if (Test-Path bin) { Remove-Item -Recurse -Force bin }
New-Item -ItemType Directory bin | Out-Null
# javac reads one path per line from an @file; forward slashes work on Windows too.
Get-ChildItem src -Recurse -Filter *.java |
    ForEach-Object { '"' + $_.FullName.Replace('\', '/') + '"' } |
    Set-Content -Encoding ascii bin\sources.txt
# $env:JAVAC_OPTS adds options; CI sets it to -Werror so a new warning fails the build.
# @(...) keeps a single option as an array; a bare string would be split into characters.
$javacOpts = @()
if ($env:JAVAC_OPTS) { $javacOpts = @($env:JAVAC_OPTS -split " " | Where-Object { $_ }) }
javac --release 21 -encoding UTF-8 -Xlint:deprecation,removal @javacOpts -cp "lib/*" -d bin "@bin/sources.txt"
if ($LASTEXITCODE -ne 0) { throw "javac failed" }
Remove-Item bin\sources.txt
$count = (Get-ChildItem bin -Recurse -Filter *.class).Count
Write-Host "Compiled $count classes into bin\."
