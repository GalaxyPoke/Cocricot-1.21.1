$root = $PSScriptRoot
if (-not $root) { $root = Get-Location }
$file = Join-Path $root "src\main\java\kiko\cocricot\common\ModBlocks.java"
$utf8NoBom = New-Object System.Text.UTF8Encoding $false
$content = [System.IO.File]::ReadAllText($file, [System.Text.Encoding]::UTF8)
$orig = $content

# Fix all Settings.copy() from PillarBlock-based blocks that have AXIS-dependent mapColor
# Only fix lines that DON'T already have .mapColor() after copy()
# Strategy: Replace Settings.copy(Blocks.XXX) with Settings.copy(Blocks.XXX).mapColor(COLOR)
# for lines that don't already have .mapColor() immediately after

# DARK_OAK_LOG -> add .mapColor(MapColor.BROWN)
$content = [regex]::Replace($content, 
    'Settings\.copy\(Blocks\.DARK_OAK_LOG\)\.strength',
    'Settings.copy(Blocks.DARK_OAK_LOG).mapColor(MapColor.BROWN).strength')

# BONE_BLOCK -> add .mapColor(MapColor.PALE_YELLOW)
$content = [regex]::Replace($content, 
    'Settings\.copy\(Blocks\.BONE_BLOCK\)\.strength',
    'Settings.copy(Blocks.BONE_BLOCK).mapColor(MapColor.PALE_YELLOW).strength')

# STRIPPED_OAK_LOG -> add .mapColor(MapColor.OAK_TAN)
$content = [regex]::Replace($content, 
    'Settings\.copy\(Blocks\.STRIPPED_OAK_LOG\)\.strength',
    'Settings.copy(Blocks.STRIPPED_OAK_LOG).mapColor(MapColor.OAK_TAN).strength')

# HAY_BLOCK -> add .mapColor(MapColor.YELLOW)
$content = [regex]::Replace($content, 
    'Settings\.copy\(Blocks\.HAY_BLOCK\)\.strength',
    'Settings.copy(Blocks.HAY_BLOCK).mapColor(MapColor.YELLOW).strength')

# PURPUR_BLOCK -> add .mapColor where missing (some already have it)
$content = [regex]::Replace($content, 
    'Settings\.copy\(Blocks\.PURPUR_BLOCK\)\.strength',
    'Settings.copy(Blocks.PURPUR_BLOCK).mapColor(MapColor.MAGENTA).strength')

# BASALT lines without .mapColor - add it (FIRE line already has it, check others)
$content = [regex]::Replace($content,
    'Settings\.copy\(Blocks\.BASALT\)\.strength',
    'Settings.copy(Blocks.BASALT).mapColor(MapColor.GRAY).strength')

if ($content -ne $orig) {
    [System.IO.File]::WriteAllText($file, $content, $utf8NoBom)
    Write-Host "Fixed PillarBlock Settings.copy() mapColor issues."
} else {
    Write-Host "No changes needed."
}
