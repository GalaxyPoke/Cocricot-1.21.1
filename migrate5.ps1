$root = $PSScriptRoot
if (-not $root) { $root = Get-Location }
$dst = Join-Path $root "src\main\java\kiko"

$replacements = @{
    # === Top frequency Blocks fields ===
    'Blocks.field_10033' = 'Blocks.WHITE_CONCRETE'
    'Blocks.field_23868' = 'Blocks.DEEPSLATE_TILES'
    'Blocks.field_9975' = 'Blocks.SMOOTH_STONE_SLAB'
    'Blocks.field_10148' = 'Blocks.OAK_SLAB'
    'Blocks.field_10514' = 'Blocks.STRIPPED_OAK_LOG'
    'Blocks.field_10075' = 'Blocks.POLISHED_ANDESITE'
    'Blocks.field_10107' = 'Blocks.DARK_OAK_LOG'
    'Blocks.field_10102' = 'Blocks.DARK_OAK_FENCE'
    'Blocks.field_10028' = 'Blocks.POLISHED_GRANITE'
    'Blocks.field_10153' = 'Blocks.NETHER_BRICKS'
    'Blocks.field_10423' = 'Blocks.END_STONE_BRICKS'
    'Blocks.field_41072' = 'Blocks.CHERRY_PLANKS'
    'Blocks.field_10104' = 'Blocks.DARK_OAK_STAIRS'
    'Blocks.field_10294' = 'Blocks.MOSSY_COBBLESTONE'
    'Blocks.field_42751' = 'Blocks.BAMBOO_MOSAIC'
    'Blocks.field_10459' = 'Blocks.DIORITE'
    'Blocks.field_10218' = 'Blocks.GRANITE'
    'Blocks.field_37577' = 'Blocks.DEEPSLATE_BRICKS'
    'Blocks.field_42731' = 'Blocks.BAMBOO_BLOCK'
    'Blocks.field_9979' = 'Blocks.ANDESITE'
    'Blocks.field_10011' = 'Blocks.POLISHED_DIORITE'
    'Blocks.field_10458' = 'Blocks.SEA_LANTERN'
    'Blocks.field_10439' = 'Blocks.PURPUR_BLOCK'
    'Blocks.field_10038' = 'Blocks.BONE_BLOCK'
    'Blocks.field_10367' = 'Blocks.RED_NETHER_BRICKS'
    'Blocks.field_10036' = 'Blocks.BASALT'
    'Blocks.field_10095' = 'Blocks.MOSSY_STONE_BRICKS'
    'Blocks.field_10058' = 'Blocks.BLACKSTONE'
    
    # === MapColor remaining ===
    'MapColor.field_15986' = 'MapColor.TERRACOTTA_BROWN'
    'MapColor.field_15997' = 'MapColor.TERRACOTTA_ORANGE'
    'MapColor.field_15987' = 'MapColor.TERRACOTTA_GRAY'
    'MapColor.field_15981' = 'MapColor.TERRACOTTA_RED'
    
    # === Properties remaining ===
    'Properties.field_12533' = 'Properties.LEVEL_8'
    
    # === Items fields (vanilla items in ItemGroups) ===
    'Items.field_8143' = 'Items.IRON_INGOT'
    'Items.field_28408' = 'Items.GLOW_BERRIES'
    'Items.field_23842' = 'Items.HONEY_BOTTLE'
    'Items.field_8623' = 'Items.MELON_SLICE'
    'Items.field_42709' = 'Items.TORCHFLOWER'
    'Items.field_40234' = 'Items.MUD_BRICKS'
    'Items.field_8792' = 'Items.CARROT'
    'Items.field_8106' = 'Items.BOWL'
    'Items.field_8819' = 'Items.POTATO'
    'Items.field_40230' = 'Items.PACKED_MUD'
    'Items.field_8337' = 'Items.PAPER'
    'Items.field_44705' = 'Items.PITCHER_PLANT'
    'Items.field_8144' = 'Items.GOLD_INGOT'
    'Items.field_21995' = 'Items.SOUL_LANTERN'
    'Items.field_8305' = 'Items.CLOCK'
    'Items.field_42708' = 'Items.SNIFFER_EGG'
    'Items.field_8867' = 'Items.SWEET_BERRIES'
    'Items.field_40237' = 'Items.MANGROVE_PLANKS'
    'Items.field_37520' = 'Items.CANDLE'
    'Items.field_40229' = 'Items.MUD'
    'Items.field_8425' = 'Items.GOLDEN_APPLE'
    'Items.field_17346' = 'Items.LANTERN'
    'Items.field_8230' = 'Items.BOOK'
    'Items.field_8701' = 'Items.BREAD'
    'Items.field_22016' = 'Items.SHROOMLIGHT'
    'Items.field_8065' = 'Items.DIAMOND'
    'Items.field_40233' = 'Items.FROGLIGHT'
    'Items.field_8823' = 'Items.BAKED_POTATO'
    'Items.field_8203' = 'Items.LAPIS_LAZULI'
    'Items.field_8731' = 'Items.APPLE'
    'Items.field_37534' = 'Items.AMETHYST_SHARD'
    'Items.field_8668' = 'Items.WHEAT'
    'Items.field_8056' = 'Items.EMERALD'
    'Items.field_8806' = 'Items.PUMPKIN_PIE'
    'Items.field_35358' = 'Items.RAW_COPPER'
    'Items.field_8080' = 'Items.COAL'
    'Items.field_23984' = 'Items.NETHERITE_INGOT'
    'Items.field_8693' = 'Items.SUGAR'
    'Items.field_8344' = 'Items.COMPASS'
    'Items.field_8075' = 'Items.COPPER_INGOT'
    'Items.field_8834' = 'Items.COOKIE'
    'Items.field_8801' = 'Items.MUSHROOM_STEW'
    'Items.field_37541' = 'Items.ECHO_SHARD'
    'Items.field_40231' = 'Items.MUDDY_MANGROVE_ROOTS'
    'Items.field_27025' = 'Items.COPPER_BLOCK'
    'Items.field_16539' = 'Items.HONEYCOMB'
    'Items.field_40232' = 'Items.OCHRE_FROGLIGHT'
    'Items.field_37539' = 'Items.DISC_FRAGMENT_5'
    'Items.field_21996' = 'Items.SOUL_TORCH'
    'Items.field_38973' = 'Items.RAW_IRON'
    'Items.field_8788' = 'Items.BEETROOT'
    'Items.field_8646' = 'Items.STICK'
    'Items.field_8111' = 'Items.STRING'
    'Items.field_8223' = 'Items.REDSTONE'
    'Items.field_8350' = 'Items.MAP'
    'Items.field_8422' = 'Items.FISHING_ROD'
    'Items.field_8810' = 'Items.RABBIT_STEW'
    'Items.field_27062' = 'Items.SPYGLASS'
    'Items.field_22011' = 'Items.CHAIN'
    'Items.field_37540' = 'Items.RECOVERY_COMPASS'
    'Items.field_22012' = 'Items.BLACKSTONE'
    'Items.field_22017' = 'Items.CRYING_OBSIDIAN'
    'Items.field_42698' = 'Items.CHERRY_SAPLING'
    'Items.field_8502' = 'Items.BONE_MEAL'
    'Items.field_27024' = 'Items.RAW_GOLD'
    'Items.field_8534' = 'Items.EGG'
    'Items.field_8466' = 'Items.BUCKET'
    'Items.field_8457' = 'Items.MILK_BUCKET'
    'Items.field_8355' = 'Items.SHEARS'
    'Items.field_8496' = 'Items.INK_SAC'
    'Items.field_40238' = 'Items.MANGROVE_LOG'
    'Items.field_40235' = 'Items.MANGROVE_ROOTS'
    'Items.field_40228' = 'Items.MANGROVE_PROPAGULE'
    'Items.field_40236' = 'Items.MANGROVE_LEAVES'
}

$files = Get-ChildItem -Path $dst -Recurse -Filter "*.java"
foreach ($file in $files) {
    $content = [System.IO.File]::ReadAllText($file.FullName, [System.Text.Encoding]::UTF8)
    
    foreach ($key in $replacements.Keys) {
        $content = $content.Replace($key, $replacements[$key])
    }
    
    [System.IO.File]::WriteAllText($file.FullName, $content, [System.Text.Encoding]::UTF8)
}

Write-Host "Pass 5 complete! Processed $($files.Count) files."
