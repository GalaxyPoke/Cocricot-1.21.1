$root = $PSScriptRoot
if (-not $root) { $root = Get-Location }
$dst = Join-Path $root "src\main\java\kiko"
$utf8NoBom = New-Object System.Text.UTF8Encoding $false

$files = Get-ChildItem -Path $dst -Recurse -Filter "*.java"
$changed = 0
foreach ($file in $files) {
    $content = [System.IO.File]::ReadAllText($file.FullName, [System.Text.Encoding]::UTF8)
    $orig = $content

    # === 1. Fix ModBlocks: new BlockSoundGroup(BlockSetType.field_42823, settings) -> new Custom_SlideDoorBlock(settings) ===
    # field_42823 is BlockSetType.OAK but Custom_SlideDoorBlock no longer takes BlockSetType
    $content = $content.Replace('new BlockSoundGroup(BlockSetType.field_42823, ', 'new Custom_SlideDoorBlock(')

    # === 2. Fix SetDoubleBlock_HorizontalFacing HALF property (same issue as SetDoubleBlock) ===
    $content = $content.Replace(
        'public static final EnumProperty<IntProperty> HALF = Properties.LEVEL_8;',
        'public static final EnumProperty<DoubleBlockHalf> HALF = EnumProperty.of("half", DoubleBlockHalf.class);')
    $content = $content.Replace(
        'IntProperty doubleBlockHalf = (IntProperty)state.get(HALF);',
        'DoubleBlockHalf doubleBlockHalf = state.get(HALF);')

    # === 3. Fix getTopYInclusive -> getTopY (remaining ones) ===
    $content = $content.Replace('world.getTopYInclusive()', 'world.getTopY()')

    # === 4. Fix canSurvive -> canPlaceAt (remaining ones) ===
    $content = $content.Replace('super.canSurvive(state, world, pos)', 'super.canPlaceAt(state, world, pos)')

    # === 5. Fix ConnectNSEWBlock raw type iteration ===
    $content = $content.Replace(
        'for (Map.Entry entry : surroundingStates.entrySet())',
        'for (Map.Entry<Direction, BlockState> entry : surroundingStates.entrySet())')

    # === 6. Fix Custom_ShelfBlock - isIn vs contains for tags ===
    $content = $content.Replace(
        'blockState.contains(ModTags.Blocks.',
        'blockState.isIn(ModTags.Blocks.')

    # === 7. Add missing Properties import where needed ===
    if ($content.Contains('Properties.WATERLOGGED') -and -not $content.Contains('import net.minecraft.state.property.Properties;')) {
        if ($content.Contains('package kiko.cocricot.blocks;')) {
            $content = $content.Replace(
                'package kiko.cocricot.blocks;',
                "package kiko.cocricot.blocks;`n`nimport net.minecraft.state.property.Properties;")
        }
    }

    # === 8. Fix import for Custom_SlideDoorBlock in ModBlocks ===
    if ($content.Contains('new Custom_SlideDoorBlock(') -and -not $content.Contains('import kiko.cocricot.blocks.Custom_SlideDoorBlock;')) {
        $content = $content.Replace(
            'import kiko.cocricot.blocks.Custom_Blind;',
            "import kiko.cocricot.blocks.Custom_Blind;`nimport kiko.cocricot.blocks.Custom_SlideDoorBlock;")
    }

    # === 9. Fix BlockSoundGroup import -> remove if no longer used ===
    # Actually keep it - it might be used elsewhere

    if ($content -ne $orig) {
        [System.IO.File]::WriteAllText($file.FullName, $content, $utf8NoBom)
        $changed++
    }
}
Write-Host "Fixed API v3 in $changed files."
