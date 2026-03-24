$root = $PSScriptRoot
if (-not $root) { $root = Get-Location }

# Download gradle-wrapper.jar from a known good source
$wrapperUrl = "https://raw.githubusercontent.com/nicoulaj/gradle-wrapper/refs/heads/master/gradle/wrapper/gradle-wrapper.jar"
$destPath = Join-Path $root "gradle\wrapper\gradle-wrapper.jar"

try {
    Invoke-WebRequest -Uri $wrapperUrl -OutFile $destPath -ErrorAction Stop
    Write-Host "Downloaded wrapper jar: $((Get-Item $destPath).Length) bytes"
} catch {
    Write-Host "Download failed, trying alternate source..."
    # Try to extract from the downloaded gradle distribution
    $gradleBin = Join-Path $root "gradle-temp\gradle-8.8\bin\gradle.bat"
    if (Test-Path $gradleBin) {
        Write-Host "Using extracted Gradle to generate wrapper..."
        # Create a minimal build.gradle temporarily
        $tempBuild = Join-Path $root "build_temp.gradle"
        Set-Content -Path $tempBuild -Value "// temp" -Encoding UTF8
        & $gradleBin -b $tempBuild wrapper --gradle-version 8.8 2>&1
        Remove-Item $tempBuild -ErrorAction SilentlyContinue
    }
}

if (Test-Path $destPath) {
    Write-Host "Wrapper JAR ready at: $destPath"
    Write-Host "Size: $((Get-Item $destPath).Length) bytes"
} else {
    Write-Host "ERROR: Could not obtain gradle-wrapper.jar"
}
