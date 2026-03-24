$root = $PSScriptRoot
if (-not $root) { $root = Get-Location }
$dst = Join-Path $root "src\main\java\kiko"

$replacements = @{
    # === Blocks.method_26107 -> luminance helper ===
    'Blocks.method_26107' = 'Blocks.createLightLevelFromLitBlockState'
    
    # === MapColor fields (comprehensive) ===
    'MapColor.field_16009' = 'MapColor.BLACK'
    'MapColor.field_16010' = 'MapColor.YELLOW'
    'MapColor.field_16011' = 'MapColor.PALE_GREEN'
    'MapColor.field_16012' = 'MapColor.ORANGE'
    'MapColor.field_16013' = 'MapColor.LIGHT_GRAY'
    'MapColor.field_16014' = 'MapColor.CYAN'
    'MapColor.field_16015' = 'MapColor.PURPLE'
    'MapColor.field_16016' = 'MapColor.BLUE'
    'MapColor.field_16017' = 'MapColor.DARK_GREEN'
    'MapColor.field_16018' = 'MapColor.RED'
    'MapColor.field_16019' = 'MapColor.GRAY'
    'MapColor.field_16020' = 'MapColor.DARK_RED'
    'MapColor.field_16021' = 'MapColor.PALE_YELLOW'
    'MapColor.field_16023' = 'MapColor.LIME'
    'MapColor.field_16024' = 'MapColor.LIGHT_BLUE'
    'MapColor.field_16025' = 'MapColor.DARK_AQUA'
    'MapColor.field_16026' = 'MapColor.DIRT_BROWN'
    'MapColor.field_16027' = 'MapColor.STONE_GRAY'
    'MapColor.field_16028' = 'MapColor.WATER_BLUE'
    'MapColor.field_16029' = 'MapColor.SPRUCE_BROWN'
    'MapColor.field_16030' = 'MapColor.PINK'
    'MapColor.field_16031' = 'MapColor.MAGENTA'
    
    # === Vanilla Blocks fields (for AbstractBlock.Settings.copy) ===
    'Blocks.OAK_LEAVES' = 'Blocks.OAK_LEAVES'
    'Blocks.RED_WOOL' = 'Blocks.RED_WOOL'
    'Blocks.OAK_PLANKS' = 'Blocks.OAK_PLANKS'
    'Blocks.FLOWER_POT' = 'Blocks.FLOWER_POT'
    'Blocks.IRON_BLOCK' = 'Blocks.IRON_BLOCK'
    'Blocks.WHITE_WOOL' = 'Blocks.WHITE_WOOL'
    'Blocks.IRON_BARS' = 'Blocks.IRON_BARS'
    'Blocks.HAY_BLOCK' = 'Blocks.HAY_BLOCK'
    'Blocks.field_10340' = 'Blocks.STONE'
    'Blocks.field_10508' = 'Blocks.SPRUCE_PLANKS'
    'Blocks.field_10105' = 'Blocks.DARK_OAK_PLANKS'
    'Blocks.field_10307' = 'Blocks.BIRCH_PLANKS'
    'Blocks.field_10462' = 'Blocks.ACACIA_PLANKS'
    'Blocks.field_10263' = 'Blocks.JUNGLE_PLANKS'
    'Blocks.field_10533' = 'Blocks.BAMBOO_PLANKS'
    'Blocks.field_10082' = 'Blocks.WARPED_PLANKS'
    'Blocks.field_10334' = 'Blocks.CRIMSON_PLANKS'
    'Blocks.field_10469' = 'Blocks.STONE_BRICKS'
    'Blocks.field_10093' = 'Blocks.BRICKS'
    'Blocks.field_10255' = 'Blocks.COBBLESTONE'
    'Blocks.field_10474' = 'Blocks.SMOOTH_STONE'
    'Blocks.field_10349' = 'Blocks.SANDSTONE'
    'Blocks.field_10428' = 'Blocks.QUARTZ_BLOCK'
    'Blocks.field_10560' = 'Blocks.TERRACOTTA'
    'Blocks.field_10302' = 'Blocks.WHITE_TERRACOTTA'
    'Blocks.field_10530' = 'Blocks.GLASS'
    'Blocks.field_10573' = 'Blocks.WHITE_STAINED_GLASS'
    'Blocks.field_10081' = 'Blocks.CLAY'
    'Blocks.field_10342' = 'Blocks.PACKED_ICE'
    'Blocks.field_10327' = 'Blocks.SNOW_BLOCK'
    'Blocks.field_10362' = 'Blocks.GRAVEL'
    'Blocks.field_10522' = 'Blocks.SAND'
    'Blocks.field_10384' = 'Blocks.DIRT'
    'Blocks.field_10219' = 'Blocks.GRASS_BLOCK'
    'Blocks.field_10479' = 'Blocks.CAKE'
    'Blocks.field_22423' = 'Blocks.CANDLE'
    'Blocks.field_10499' = 'Blocks.BOOKSHELF'
    'Blocks.field_22420' = 'Blocks.CALCITE'
    'Blocks.field_10253' = 'Blocks.GLOWSTONE'
    'Blocks.field_10344' = 'Blocks.REDSTONE_LAMP'
    'Blocks.field_10545' = 'Blocks.COAL_BLOCK'
    'Blocks.field_10259' = 'Blocks.GOLD_BLOCK'
    'Blocks.field_10183' = 'Blocks.DIAMOND_BLOCK'
    'Blocks.field_10200' = 'Blocks.EMERALD_BLOCK'
    'Blocks.field_10445' = 'Blocks.LAPIS_BLOCK'
    'Blocks.field_10543' = 'Blocks.NETHERITE_BLOCK'
    'Blocks.field_10480' = 'Blocks.COPPER_BLOCK'
    'Blocks.field_10091' = 'Blocks.PRISMARINE'
    'Blocks.field_10144' = 'Blocks.DARK_PRISMARINE'
    'Blocks.field_10223' = 'Blocks.OBSIDIAN'
    'Blocks.field_10124' = 'Blocks.AIR'
    'Blocks.field_10336' = 'Blocks.ANVIL'
    'Blocks.field_10447' = 'Blocks.CAULDRON'
    'Blocks.field_10490' = 'Blocks.BARREL'
    'Blocks.field_10279' = 'Blocks.CHEST'
    'Blocks.field_10316' = 'Blocks.CAMPFIRE'
    
    # === Remaining methods in block classes ===
    'method_9581' = 'isExcludingAir'
    'method_1073' = 'fullCube'
    'method_26107' = 'createLightLevelFromLitBlockState'
    'method_9553' = 'canPlaceAt'
    'method_9570' = 'getCollisionShape'
    'method_9549' = 'onPlaced'
    
    # === Remaining Blocks fields for sounds ===
    'Blocks.field_10085' = 'Blocks.IRON_BLOCK'
    
    # === Remaining cast cleanup ===
    '(AbstractBlock.Settings)' = ''
    '(AbstractBlock)' = ''
    '(int)' = ''
}

$files = Get-ChildItem -Path $dst -Recurse -Filter "*.java"
foreach ($file in $files) {
    $content = [System.IO.File]::ReadAllText($file.FullName, [System.Text.Encoding]::UTF8)
    
    foreach ($key in $replacements.Keys) {
        $content = $content.Replace($key, $replacements[$key])
    }
    
    [System.IO.File]::WriteAllText($file.FullName, $content, [System.Text.Encoding]::UTF8)
}

Write-Host "Final pass complete! Processed $($files.Count) files."
