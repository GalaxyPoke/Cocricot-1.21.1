$root = $PSScriptRoot
if (-not $root) { $root = Get-Location }
$dst = Join-Path $root "src\main\java\kiko"
$utf8NoBom = New-Object System.Text.UTF8Encoding $false

$files = Get-ChildItem -Path $dst -Recurse -Filter "*.java"
$changed = 0
foreach ($file in $files) {
    $content = [System.IO.File]::ReadAllText($file.FullName, [System.Text.Encoding]::UTF8)
    $orig = $content

    # Fix LIT property: BooleanProperty.of("lit") -> Properties.LIT
    # Blocks.createLightLevelFromLitBlockState() uses Properties.LIT internally
    # Must use the same Property instance
    $content = $content.Replace(
        'public static final BooleanProperty LIT = BooleanProperty.of("lit");',
        'public static final BooleanProperty LIT = Properties.LIT;')

    # Fix WATERLOGGED property: BooleanProperty.of("waterlogged") -> Properties.WATERLOGGED
    $content = $content.Replace(
        'public static final BooleanProperty WATERLOGGED = BooleanProperty.of("waterlogged");',
        'public static final BooleanProperty WATERLOGGED = Properties.WATERLOGGED;')

    # Add Properties import if needed after replacement
    if ($content.Contains('Properties.LIT') -or $content.Contains('Properties.WATERLOGGED')) {
        if (-not $content.Contains('import net.minecraft.state.property.Properties;')) {
            if ($content.Contains('import net.minecraft.state.property.BooleanProperty;')) {
                $content = $content.Replace(
                    'import net.minecraft.state.property.BooleanProperty;',
                    "import net.minecraft.state.property.BooleanProperty;`nimport net.minecraft.state.property.Properties;")
            }
        }
    }

    if ($content -ne $orig) {
        [System.IO.File]::WriteAllText($file.FullName, $content, $utf8NoBom)
        $changed++
    }
}
Write-Host "Fixed Property identity in $changed files."
