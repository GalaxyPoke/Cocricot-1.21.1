$ErrorActionPreference = "Stop"
$root = $PSScriptRoot
if (-not $root) { $root = Get-Location }
$src = Join-Path $root "decompiled\kiko"
$dst = Join-Path $root "src\main\java\kiko"

# Copy decompiled source to src
if (Test-Path $dst) { Remove-Item $dst -Recurse -Force }
Copy-Item $src $dst -Recurse

# === IMPORT LINE REPLACEMENTS (net.minecraft.class_XXXX -> proper imports) ===
$importMap = @{
    # Block system
    'import net.minecraft.class_2248;' = 'import net.minecraft.block.Block;'
    'import net.minecraft.class_4970;' = 'import net.minecraft.block.AbstractBlock;'
    'import net.minecraft.class_2246;' = 'import net.minecraft.block.Blocks;'
    'import net.minecraft.class_2680;' = 'import net.minecraft.block.BlockState;'
    'import net.minecraft.class_2429;' = 'import net.minecraft.block.ConnectingBlock;'
    'import net.minecraft.class_3620;' = 'import net.minecraft.block.MapColor;'
    'import net.minecraft.class_1921;' = 'import net.minecraft.client.render.RenderLayer;'
    
    # State/Property system
    'import net.minecraft.class_2689;' = 'import net.minecraft.state.StateManager;'
    'import net.minecraft.class_2769;' = 'import net.minecraft.state.property.Property;'
    'import net.minecraft.class_2753;' = 'import net.minecraft.state.property.DirectionProperty;'
    'import net.minecraft.class_2746;' = 'import net.minecraft.state.property.BooleanProperty;'
    'import net.minecraft.class_2754;' = 'import net.minecraft.state.property.EnumProperty;'
    'import net.minecraft.class_2741;' = 'import net.minecraft.state.property.Properties;'
    'import net.minecraft.class_2756;' = 'import net.minecraft.state.property.IntProperty;'
    
    # Math/Position
    'import net.minecraft.class_2350;' = 'import net.minecraft.util.math.Direction;'
    'import net.minecraft.class_2338;' = 'import net.minecraft.util.math.BlockPos;'
    
    # World
    'import net.minecraft.class_1937;' = 'import net.minecraft.world.World;'
    'import net.minecraft.class_1936;' = 'import net.minecraft.world.WorldAccess;'
    'import net.minecraft.class_1922;' = 'import net.minecraft.world.BlockView;'
    
    # Shape
    'import net.minecraft.class_265;' = 'import net.minecraft.util.shape.VoxelShape;'
    'import net.minecraft.class_259;' = 'import net.minecraft.util.shape.VoxelShapes;'
    'import net.minecraft.class_3726;' = 'import net.minecraft.block.ShapeContext;'
    
    # Rotation/Mirror
    'import net.minecraft.class_2470;' = 'import net.minecraft.util.BlockRotation;'
    'import net.minecraft.class_2415;' = 'import net.minecraft.util.BlockMirror;'
    
    # Item system
    'import net.minecraft.class_1750;' = 'import net.minecraft.item.ItemPlacementContext;'
    'import net.minecraft.class_1792;' = 'import net.minecraft.item.Item;'
    'import net.minecraft.class_1802;' = 'import net.minecraft.item.Items;'
    'import net.minecraft.class_1799;' = 'import net.minecraft.item.ItemStack;'
    'import net.minecraft.class_1935;' = 'import net.minecraft.item.ItemConvertible;'
    'import net.minecraft.class_1747;' = 'import net.minecraft.item.BlockItem;'
    'import net.minecraft.class_1761;' = 'import net.minecraft.item.ItemGroup;'
    
    # Registry
    'import net.minecraft.class_2378;' = 'import net.minecraft.registry.Registry;'
    'import net.minecraft.class_7923;' = 'import net.minecraft.registry.Registries;'
    'import net.minecraft.class_5321;' = 'import net.minecraft.registry.RegistryKey;'
    'import net.minecraft.class_7924;' = 'import net.minecraft.registry.RegistryKeys;'
    'import net.minecraft.class_6862;' = 'import net.minecraft.registry.tag.TagKey;'
    
    # Identifier/Text
    'import net.minecraft.class_2960;' = 'import net.minecraft.util.Identifier;'
    'import net.minecraft.class_2561;' = 'import net.minecraft.text.Text;'
    
    # Util
    'import net.minecraft.class_3542;' = 'import net.minecraft.util.StringIdentifiable;'
    'import net.minecraft.class_124;' = 'import net.minecraft.util.Formatting;'
    'import net.minecraft.class_156;' = 'import com.google.common.collect.ImmutableMap;'
    
    # Entity/Player
    'import net.minecraft.class_1657;' = 'import net.minecraft.entity.player.PlayerEntity;'
    'import net.minecraft.class_1269;' = 'import net.minecraft.util.ActionResult;'
    'import net.minecraft.class_1268;' = 'import net.minecraft.util.Hand;'
    'import net.minecraft.class_3965;' = 'import net.minecraft.util.hit.BlockHitResult;'
    
    # Sound
    'import net.minecraft.class_3417;' = 'import net.minecraft.sound.SoundEvents;'
    'import net.minecraft.class_3419;' = 'import net.minecraft.sound.SoundCategory;'
    
    # Tooltip
    'import net.minecraft.class_1836;' = 'import net.minecraft.item.tooltip.TooltipType;'
    
    # Navigation/Pathing
    'import net.minecraft.class_10;' = 'import net.minecraft.entity.ai.pathing.NavigationType;'
    
    # Block sounds
    'import net.minecraft.class_2498;' = 'import net.minecraft.block.BlockSoundGroup;' 
    'import net.minecraft.class_2323;' = 'import net.minecraft.sound.BlockSoundGroup;'
    'import net.minecraft.class_2766;' = 'import net.minecraft.sound.SoundEvent;'
    'import net.minecraft.class_8177;' = 'import net.minecraft.block.BlockSetType;'
    
    # Fluid
    'import net.minecraft.class_3610;' = 'import net.minecraft.fluid.FluidState;'
    'import net.minecraft.class_3611;' = 'import net.minecraft.fluid.Fluids;'
    
    # Waterloggable
    'import net.minecraft.class_2729;' = 'import net.minecraft.block.Waterloggable;'
}

# === INLINE CLASS REPLACEMENTS (in order of specificity - longer patterns first) ===
$classMap = [ordered]@{
    # Inner classes first (more specific)
    'class_4970.class_2251' = 'AbstractBlock.Settings'
    'class_2689.class_2690' = 'StateManager.Builder'
    'class_1792.class_1793' = 'Item.Settings'
    'class_2350.class_2353' = 'Direction.Type'
    'class_2350.class_2351' = 'Direction.Axis'
    
    # Main classes
    'class_4970' = 'AbstractBlock'
    'class_2248' = 'Block'
    'class_2246' = 'Blocks'
    'class_2680' = 'BlockState'
    'class_2689' = 'StateManager'
    'class_2429' = 'ConnectingBlock'
    'class_3620' = 'MapColor'
    'class_1921' = 'RenderLayer'
    'class_2769' = 'Property'
    'class_2753' = 'DirectionProperty'
    'class_2746' = 'BooleanProperty'
    'class_2754' = 'EnumProperty'
    'class_2756' = 'IntProperty'
    'class_2741' = 'Properties'
    'class_2350' = 'Direction'
    'class_2338' = 'BlockPos'
    'class_1937' = 'World'
    'class_1936' = 'WorldAccess'
    'class_1922' = 'BlockView'
    'class_265' = 'VoxelShape'
    'class_259' = 'VoxelShapes'
    'class_3726' = 'ShapeContext'
    'class_2470' = 'BlockRotation'
    'class_2415' = 'BlockMirror'
    'class_1750' = 'ItemPlacementContext'
    'class_1792' = 'Item'
    'class_1802' = 'Items'
    'class_1799' = 'ItemStack'
    'class_1935' = 'ItemConvertible'
    'class_1747' = 'BlockItem'
    'class_1761' = 'ItemGroup'
    'class_2378' = 'Registry'
    'class_7923' = 'Registries'
    'class_5321' = 'RegistryKey'
    'class_7924' = 'RegistryKeys'
    'class_6862' = 'TagKey'
    'class_2960' = 'Identifier'
    'class_2561' = 'Text'
    'class_3542' = 'StringIdentifiable'
    'class_124' = 'Formatting'
    'class_156' = 'ImmutableMap'
    'class_1657' = 'PlayerEntity'
    'class_1269' = 'ActionResult'
    'class_1268' = 'Hand'
    'class_3965' = 'BlockHitResult'
    'class_3417' = 'SoundEvents'
    'class_3419' = 'SoundCategory'
    'class_1836' = 'TooltipType'
    'class_10' = 'NavigationType'
    'class_2498' = 'BlockSoundGroup'
    'class_2323' = 'BlockSoundGroup'
    'class_2766' = 'SoundEvent'
    'class_8177' = 'BlockSetType'
    'class_3610' = 'FluidState'
    'class_3611' = 'Fluids'
    'class_2729' = 'Waterloggable'
}

# === METHOD REPLACEMENTS ===
$methodMap = @{
    'method_9590' = 'setDefaultState'
    'method_9564' = 'getDefaultState'
    'method_11657' = 'with'
    'method_11654' = 'get'
    'method_9515' = 'appendProperties'
    'method_11667' = 'add'
    'method_9605' = 'getPlacementState'
    'method_9541' = 'createCuboidShape'
    'method_9530' = 'getOutlineShape'
    'method_9575' = 'getAmbientOcclusionLightLevel'
    'method_9559' = 'getStateForNeighborUpdate'
    'method_9598' = 'rotate'
    'method_9569' = 'mirror'
    'method_9534' = 'onUse'
    'method_9568' = 'appendTooltip'
    'method_9522' = 'isSideInvisible'
    'method_9516' = 'canPathfindThrough'
    'method_27852' = 'isOf'
    'method_26204' = 'getBlock'
    'method_26206' = 'isSideSolidFullSquare'
    'method_26218' = 'getCollisionShape'
    'method_1105' = 'getMax'
    'method_1077' = 'empty'
    'method_8042' = 'getHorizontalPlayerFacing'
    'method_8038' = 'getPlayerLookDirection'
    'method_8045' = 'getWorld'
    'method_8037' = 'getBlockPos'
    'method_10093' = 'offset'
    'method_10084' = 'up'
    'method_10074' = 'down'
    'method_8320' = 'getBlockState'
    'method_8652' = 'setBlockState'
    'method_8396' = 'playSound'
    'method_10153' = 'getOpposite'
    'method_10166' = 'getAxis'
    'method_10179' = 'isHorizontal'
    'method_10503' = 'rotate'
    'method_10343' = 'apply'
    'method_11825' = 'of'
    'method_11850' = 'of'
    'method_10230' = 'register'
    'method_43471' = 'translatable'
    'method_27692' = 'formatted'
    'method_47320' = 'icon'
    'method_47321' = 'displayName'
    'method_47317' = 'entries'
    'method_47324' = 'build'
    'method_45421' = 'add'
    'method_40092' = 'of'
    'method_15434' = 'asString'
    'method_23581' = 'getCutout'
    'method_23583' = 'getTranslucent'
    'method_12836' = 'getNamespace'
    'method_9520' = 'getRenderType'
    'method_9549' = 'onPlaced'
    'method_9536' = 'onStateReplaced'
    'method_9517' = 'getDroppedStacks'
    'method_9524' = 'onBreak'
    'method_9606' = 'getRaycastShape'
    'method_9571' = 'getCullingShape'
    'method_11848' = 'of'
    'method_11847' = 'of'
}

# === FIELD REPLACEMENTS ===
$fieldMap = @{
    # Properties
    'field_12525' = 'HORIZONTAL_FACING'
    'field_12526' = 'FACING'
    'field_12527' = 'AXIS'
    'field_12505' = 'WATERLOGGED'
    'field_12500' = 'LIT'
    'field_12490' = 'HALF'
    'field_12517' = 'POWERED'
    
    # Direction
    'field_11043' = 'NORTH'
    'field_11035' = 'SOUTH'
    'field_11034' = 'WEST'
    'field_11039' = 'EAST'
    'field_11033' = 'UP'
    'field_11036' = 'DOWN'
    'field_11062' = 'HORIZONTAL'
    'field_11052' = 'Y'
    'field_11048' = 'X'
    'field_11051' = 'Z'
    
    # BlockRotation
    'field_11464' = 'CLOCKWISE_180'
    'field_11465' = 'CLOCKWISE_90'
    'field_11463' = 'COUNTERCLOCKWISE_90'
    'field_11466' = 'NONE'
    
    # BlockMirror
    'field_11300' = 'FRONT_BACK'
    'field_11301' = 'LEFT_RIGHT'
    'field_11302' = 'NONE'
    
    # Registries
    'field_44687' = 'ITEM_GROUP'
    'field_41175' = 'BLOCK'
    'field_41178' = 'ITEM'
    'field_41197' = 'ITEM'
    'field_41254' = 'BLOCK'
    
    # World
    'field_9236' = 'isClient'
    
    # SoundEvents
    'field_14962' = 'BLOCK_LEVER_CLICK'
    
    # SoundCategory
    'field_15245' = 'BLOCKS'
    
    # ActionResult
    'field_21466' = 'SUCCESS'
    'field_5812' = 'PASS'
    'field_5811' = 'FAIL'
    
    # Formatting
    'field_1077' = 'GRAY'
    'field_1061' = 'GOLD'
    'field_1080' = 'RED'
    
    # ConnectingBlock
    'field_11329' = 'FACING_PROPERTIES'
    
    # Items (MOD_TOOL reference)
    'field_8647' = 'WOODEN_AXE'
    
    # MapColor common colors
    'field_15995' = 'OAK_TAN'
    'field_15994' = 'GOLD'
    'field_15984' = 'LIGHT_BLUE'
    'field_15978' = 'IRON_GRAY'
    'field_15977' = 'BROWN'
    'field_16022' = 'WHITE'
    'field_15991' = 'TERRACOTTA_WHITE'
}

# Process all .java files
$files = Get-ChildItem -Path $dst -Recurse -Filter "*.java"
foreach ($file in $files) {
    $content = [System.IO.File]::ReadAllText($file.FullName, [System.Text.Encoding]::UTF8)
    
    # Step 1: Replace import lines
    foreach ($key in $importMap.Keys) {
        $content = $content.Replace($key, $importMap[$key])
    }
    
    # Step 2: Remove "Could not load" comment blocks (CFR artifact)
    $content = [regex]::Replace($content, '/\*\s*\n\s*\* Decompiled with CFR.*?\*/\s*\n', '')
    
    # Step 3: Replace FabricBlockSettings -> AbstractBlock.Settings
    $content = $content.Replace('FabricBlockSettings.copyOf((AbstractBlock)', 'AbstractBlock.Settings.copy(')
    $content = $content.Replace('FabricBlockSettings.copyOf(', 'AbstractBlock.Settings.copy(')
    $content = $content.Replace('(AbstractBlock.Settings)', '')
    $content = $content.Replace('import net.fabricmc.fabric.api.object.builder.v1.block.FabricBlockSettings;', '// FabricBlockSettings removed - using AbstractBlock.Settings')
    
    # Step 4: Replace FabricItemSettings -> Item.Settings
    $content = $content.Replace('(Item.Settings)new FabricItemSettings()', 'new Item.Settings()')
    $content = $content.Replace('new FabricItemSettings()', 'new Item.Settings()')
    $content = $content.Replace('import net.fabricmc.fabric.api.item.v1.FabricItemSettings;', '// FabricItemSettings removed - using Item.Settings')
    
    # Step 5: Replace inline class references (ordered by specificity)
    foreach ($key in $classMap.Keys) {
        $content = $content.Replace($key, $classMap[$key])
    }
    
    # Step 6: Replace method names
    foreach ($key in $methodMap.Keys) {
        $content = $content.Replace($key, $methodMap[$key])
    }
    
    # Step 7: Replace field names
    foreach ($key in $fieldMap.Keys) {
        $content = $content.Replace($key, $fieldMap[$key])
    }
    
    # Step 8: Fix Identifier constructor (1.21.1 change)
    $content = $content.Replace('new Identifier(', 'Identifier.of(')
    $content = [regex]::Replace($content, '\(Identifier\)Identifier\.of\(', 'Identifier.of(')
    $content = [regex]::Replace($content, '\(Identifier\)new Identifier\(', 'Identifier.of(')
    
    # Step 9: Fix remaining cast patterns from decompiler
    $content = $content.Replace('(Block)', '')
    $content = $content.Replace('(BlockState)', '')
    $content = $content.Replace('(Property)', '')
    $content = $content.Replace('(ItemConvertible)', '')
    $content = $content.Replace('(Comparable)', '')
    $content = $content.Replace('(Boolean)', '')
    $content = $content.Replace('(String)', '')
    $content = $content.Replace('(Direction)', '')
    $content = $content.Replace('(Registry)', '')
    $content = $content.Replace('(RegistryKey)', '')
    $content = $content.Replace('(Object)', '')
    $content = $content.Replace('(Text)', '')
    
    [System.IO.File]::WriteAllText($file.FullName, $content, [System.Text.Encoding]::UTF8)
}

Write-Host "Migration complete! Processed $($files.Count) files."
