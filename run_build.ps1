$root = $PSScriptRoot
if (-not $root) { $root = Get-Location }
$gradleBin = Join-Path $root "gradle-temp\gradle-8.8\bin\gradle.bat"
$outFile = Join-Path $root "build_out2.txt"

$process = Start-Process -FilePath "cmd.exe" -ArgumentList "/c", "`"$gradleBin`" compileJava --no-daemon 2>&1" -WorkingDirectory $root -NoNewWindow -Wait -RedirectStandardOutput $outFile -PassThru
Write-Host "Build exit code: $($process.ExitCode)"
