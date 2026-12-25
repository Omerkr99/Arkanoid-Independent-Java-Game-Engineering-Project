# Builds a standalone Windows app (no Java needed on the target PC):
#   dist\MyGame\MyGame.exe   - the game, needs the rest of its folder
#   dist\MyGame.zip          - the same folder, ready to share
$ErrorActionPreference = 'Stop'
$name  = 'MyGame'
$root  = $PSScriptRoot
$build = Join-Path $root 'out\exe-build'
$dist  = Join-Path $root 'dist'

# Find a full JDK (21 or newer) that contains jpackage
$homes = @($env:JAVA_HOME) + @(Get-ChildItem 'C:\Program Files\Java', "$env:USERPROFILE\.jdks" -Directory -ErrorAction SilentlyContinue |
    Sort-Object Name -Descending | ForEach-Object FullName)
$jdk = $homes | Where-Object { $_ -and (Test-Path "$_\bin\jpackage.exe") } | Select-Object -First 1
if (-not $jdk) { throw 'No JDK with jpackage was found. Install JDK 21+ or set JAVA_HOME.' }
Write-Host "Using JDK: $jdk"

function Invoke-Tool($tool, $arguments) {
    & "$jdk\bin\$tool.exe" @arguments
    if ($LASTEXITCODE -ne 0) { throw "$tool failed (exit code $LASTEXITCODE)" }
}

foreach ($dir in $build, "$dist\$name") {
    if (Test-Path $dir) { Remove-Item -Recurse -Force $dir }
}
New-Item -ItemType Directory -Force "$build\classes", "$build\input", $dist | Out-Null

Write-Host 'Compiling...'
Push-Location $root
try {
    $sources = Get-ChildItem src -Recurse -Filter *.java | Resolve-Path -Relative
    Invoke-Tool javac (@('--release', '21', '-encoding', 'UTF-8', '-cp', 'libs\javafx\*', '-d', "$build\classes") + $sources)
} finally { Pop-Location }
# resources go into the jar straight from their own folder: copying them next to the classes would
# merge "sounds" into the "Sounds" package on Windows, and names inside a jar are case sensitive

Write-Host 'Packaging...'
Invoke-Tool jar @('--create', '--file', "$build\input\$name.jar", '--main-class', 'Main', '-C', "$build\classes", '.', '-C', "$root\resources", '.')
Copy-Item "$root\libs\javafx\*.jar" "$build\input"
Invoke-Tool jpackage @('--type', 'app-image', '--name', $name, '--app-version', '1.0',
    '--input', "$build\input", '--main-jar', "$name.jar", '--main-class', 'Main',
    '--add-modules', 'java.base,java.desktop,java.logging,java.xml,jdk.unsupported',
    '--java-options', '--enable-native-access=ALL-UNNAMED',
    '--dest', $dist)

# Freshly created files may be locked for a moment (antivirus, IDE), so retry
for ($try = 1; ; $try++) {
    try {
        Compress-Archive -Path "$dist\$name" -DestinationPath "$dist\$name.zip" -Force -ErrorAction Stop
        break
    } catch {
        if ($try -ge 5) { throw }
        Start-Sleep -Seconds 2
    }
}
Write-Host "Done: $dist\$name\$name.exe"
