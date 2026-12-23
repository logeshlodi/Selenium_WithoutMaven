# Runs one example by its full class name. Windows version of run.sh.
#   powershell -ExecutionPolicy Bypass -File scripts\run.ps1 waitConceptExamples.ExplicitWait_alertIsPresent
# Extra JVM options go in $env:JAVA_OPTS, for example $env:JAVA_OPTS = "-Dheadless=true".
param([Parameter(Mandatory = $true)][string]$Class, [Parameter(ValueFromRemainingArguments = $true)][string[]]$Rest)
$ErrorActionPreference = "Stop"
Set-Location (Split-Path -Parent $PSScriptRoot)

if (-not (Test-Path bin)) { & "$PSScriptRoot\build.ps1" }
$javaOpts = if ($env:JAVA_OPTS) { $env:JAVA_OPTS -split " " } else { @() }
# On Windows the classpath separator is ';' (on Linux and macOS it is ':').
& java @javaOpts -cp "bin;lib/*" $Class @Rest
exit $LASTEXITCODE
