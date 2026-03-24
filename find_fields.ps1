$root = $PSScriptRoot
if (-not $root) { $root = Get-Location }
$dst = Join-Path $root "src\main\java\kiko"

$allFields = @{}
Get-ChildItem -Path $dst -Recurse -Filter "*.java" | ForEach-Object {
    $lines = Get-Content $_.FullName
    foreach ($line in $lines) {
        $regex = [regex]'(?:Blocks|Items|MapColor|Properties|ConnectingBlock|SoundEvents|SoundCategory|Formatting|ActionResult|Direction|FenceBlock|BlockRotation)\.field_(\d+)'
        $m = $regex.Matches($line)
        foreach ($match in $m) {
            $full = $match.Value
            if (-not $allFields.ContainsKey($full)) {
                $allFields[$full] = 0
            }
            $allFields[$full]++
        }
    }
}
$allFields.GetEnumerator() | Sort-Object -Property Value -Descending | ForEach-Object {
    Write-Host "$($_.Key) = $($_.Value)"
}
