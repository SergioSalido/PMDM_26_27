$ErrorActionPreference = 'Stop'
$version = '9.1.0'
$base = Join-Path $env:LOCALAPPDATA 'UD3-Gradle'
$gradle = Join-Path $base "gradle-$version\bin\gradle.bat"
if (-not (Test-Path $gradle)) {
    New-Item -ItemType Directory -Force $base | Out-Null
    $zip = Join-Path $base "gradle-$version-bin.zip"
    Invoke-WebRequest "https://services.gradle.org/distributions/gradle-$version-bin.zip" -OutFile $zip
    Expand-Archive $zip -DestinationPath $base -Force
}
foreach ($n in 1..5) {
    Push-Location (Join-Path $PSScriptRoot "E$n")
    try {
        & $gradle wrapper --gradle-version $version
        if ($LASTEXITCODE -ne 0) { throw "Error en E$n. Comprueba Java y el SDK de Android." }
    } finally { Pop-Location }
}
