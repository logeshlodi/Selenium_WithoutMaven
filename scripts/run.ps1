# Runs one example by its full class name. Windows version of run.sh.
#   powershell -ExecutionPolicy Bypass -File scripts\run.ps1 io.github.logeshlodi.selenium.classic.waits.ExplicitWaitAlertIsPresentExample
# Extra JVM options go in $env:JAVA_OPTS, for example $env:JAVA_OPTS = "-Dheadless=true".
param([Parameter(Mandatory = $true)][string]$Class, [Parameter(ValueFromRemainingArguments = $true)][string[]]$Rest)
$ErrorActionPreference = "Stop"
Set-Location (Split-Path -Parent $PSScriptRoot)

if (-not (Test-Path bin)) { & "$PSScriptRoot\build.ps1" }
# @(...) keeps a single option as an array; a bare string would be split into characters.
$javaOpts = @()
if ($env:JAVA_OPTS) { $javaOpts = @($env:JAVA_OPTS -split " " | Where-Object { $_ }) }
# On Windows the classpath separator is ';' (on Linux and macOS it is ':').
& java @javaOpts -cp "bin;lib/*" $Class @Rest
exit $LASTEXITCODE
