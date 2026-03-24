$root = $PSScriptRoot
if (-not $root) { $root = Get-Location }
$dst = Join-Path $root "src\main\java\kiko"
$utf8NoBom = New-Object System.Text.UTF8Encoding $false

$files = Get-ChildItem -Path $dst -Recurse -Filter "*.java"
$changed = 0
foreach ($file in $files) {
    $content = [System.IO.File]::ReadAllText($file.FullName, [System.Text.Encoding]::UTF8)
    $orig = $content

    # === 1. Fix SetDoubleBlock: HALF property type ===
    # Wrong: EnumProperty<IntProperty> HALF = Properties.LEVEL_8
    # Right: EnumProperty<DoubleBlockHalf> HALF = EnumProperty.of("half", DoubleBlockHalf.class)
    $content = $content.Replace(
        'public static final EnumProperty<IntProperty> HALF = Properties.LEVEL_8;',
        'public static final EnumProperty<DoubleBlockHalf> HALF = EnumProperty.of("half", DoubleBlockHalf.class);')
    # Fix variable type declarations
    $content = $content.Replace(
        'IntProperty doubleBlockHalf = (IntProperty)state.get(HALF);',
        'DoubleBlockHalf doubleBlockHalf = state.get(HALF);')

    # === 2. Fix ConnectNSEW raw type Map iteration ===
    $content = $content.Replace(
        'for (Object entry : stateMap.entrySet()) {',
        'for (Map.Entry<Direction, BlockState> entry : stateMap.entrySet()) {')
    # Also fix the common pattern with raw entrySet
    $content = $content.Replace(
        'Direction dir = entry.getKey();',
        'Direction dir = (Direction) entry.getKey();')
    $content = $content.Replace(
        'BlockState neighborState = entry.getValue();',
        'BlockState neighborState = (BlockState) entry.getValue();')

    # === 3. Fix mirror.apply() returning Direction, not BlockRotation ===
    # state.rotate(mirror.apply(direction)) is wrong
    # Should be: state.with(FACING, mirror.apply(state.get(FACING)))
    $content = $content.Replace(
        'return state.rotate(mirror.apply(state.get(FACING)));',
        'return state.with(FACING, mirror.apply(state.get(FACING)));')

    # === 4. Fix Custom_BicycleBlock getPlayerFacing ===
    $content = $content.Replace('ctx.getPlayerFacing()', 'ctx.getHorizontalPlayerFacing()')

    # === 5. Fix getTopYInclusive ===
    $content = $content.Replace('world.getTopYInclusive()', 'world.getTopY()')

    # === 6. Fix canSurvive (wrong method name from our migration) ===
    # In 1.21.1, Block.canPlaceAt is the correct method name
    $content = $content.Replace('super.canSurvive(state, world, pos)', 'super.canPlaceAt(state, world, pos)')
    $content = $content.Replace('public boolean canSurvive(', 'public boolean canPlaceAt(')

    # === 7. Add Properties import where needed ===
    if ($content.Contains('Properties.WATERLOGGED') -and -not $content.Contains('import net.minecraft.state.property.Properties;')) {
        $content = $content.Replace(
            'package kiko.cocricot.blocks;',
            "package kiko.cocricot.blocks;`nimport net.minecraft.state.property.Properties;")
    }

    if ($content -ne $orig) {
        [System.IO.File]::WriteAllText($file.FullName, $content, $utf8NoBom)
        $changed++
    }
}
Write-Host "Fixed API v2 in $changed files."
