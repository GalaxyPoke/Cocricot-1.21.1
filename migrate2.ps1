$ErrorActionPreference = "Stop"
$root = $PSScriptRoot
if (-not $root) { $root = Get-Location }
$dst = Join-Path $root "src\main\java\kiko"

# === SECOND PASS: Additional mappings ===

$additionalImports = @{
    'import net.minecraft.class_2465;' = 'import net.minecraft.block.StairsBlock;'
    'import net.minecraft.class_4538;' = 'import net.minecraft.world.WorldView;'
    'import net.minecraft.class_2404;' = 'import net.minecraft.block.SlabBlock;'
    'import net.minecraft.class_5945;' = 'import net.minecraft.block.AbstractFireBlock;'
    'import net.minecraft.class_5819;' = 'import net.minecraft.util.math.random.Random;'
    'import net.minecraft.class_2394;' = 'import net.minecraft.particle.ParticleTypes;'
    'import net.minecraft.class_2398;' = 'import net.minecraft.particle.SimpleParticleType;'
    'import net.minecraft.class_3481;' = 'import net.minecraft.block.FenceBlock;'
    'import net.minecraft.class_2750;' = 'import net.minecraft.block.enums.SlabType;'
    'import net.minecraft.class_243;' = 'import net.minecraft.util.math.Vec3d;'
    'import net.minecraft.class_2586;' = 'import net.minecraft.block.entity.BlockEntity;'
    'import net.minecraft.class_2487;' = 'import net.minecraft.block.BlockEntityProvider;'
}

$additionalClasses = [ordered]@{
    'class_4538' = 'WorldView'
    'class_2465' = 'StairsBlock'
    'class_2404' = 'SlabBlock'
    'class_5945' = 'AbstractFireBlock'
    'class_5819' = 'Random'
    'class_2394' = 'ParticleTypes'
    'class_2398' = 'SimpleParticleType'
    'class_3481' = 'FenceBlock'
    'class_2750' = 'SlabType'
    'class_243' = 'Vec3d'
    'class_2586' = 'BlockEntity'
    'class_2487' = 'BlockEntityProvider'
}

$additionalMethods = @{
    'method_36377' = 'rotate'
    'method_9616' = 'canReplace'
    'method_8041' = 'getStack'
    'method_31574' = 'isOf'
    'method_8389' = 'asItem'
    'method_10160' = 'rotateYCounterclockwise'
    'method_10170' = 'rotateYClockwise'
    'method_28498' = 'contains'
    'method_5998' = 'getStackInHand'
    'method_7909' = 'getItem'
    'method_26164' = 'contains'
    'method_17698' = 'getPos'
    'method_11662' = 'getStates'
    'method_9556' = 'afterBreak'
    'method_49099' = 'trySpreadFire'
    'method_664' = 'toImmutableMap'
    'method_9543' = 'dropStack'
    'method_9505' = 'hasRandomTicks'
    'method_9514' = 'randomTick'
    'method_19344' = 'getFluidState'
    'method_9501' = 'scheduledTick'
    'method_9580' = 'onBlockAdded'
    'method_9536' = 'onStateReplaced'
    'method_9517' = 'getDroppedStacks'
    'method_9524' = 'onBreak'
    'method_9549' = 'onPlaced'
    'method_17780' = 'isStill'
}

$additionalFields = @{
    # Properties
    'field_12496' = 'AXIS'
    'field_12505' = 'WATERLOGGED'
    'field_12500' = 'LIT'
    
    # ConnectingBlock  
    'field_11327' = 'UP'
    'field_11330' = 'DOWN'
    
    # Formatting colors
    'field_1065' = 'YELLOW'
    'field_1068' = 'WHITE'
    'field_1054' = 'DARK_RED'
    
    # Blocks
    'field_10124' = 'AIR'
    'field_10503' = 'OAK_LEAVES'
    'field_10566' = 'RED_WOOL'
    'field_10431' = 'OAK_PLANKS'
    'field_10415' = 'FLOWER_POT'
    'field_10085' = 'IRON_BLOCK'
    'field_10446' = 'WHITE_WOOL'
    'field_10161' = 'IRON_BARS'
    'field_10314' = 'RED_CONCRETE'
    'field_10170' = 'GREEN_WOOL'
    'field_10146' = 'BLACK_WOOL'
    'field_10113' = 'OAK_PLANKS'
    'field_10359' = 'HAY_BLOCK'
    
    # Vec3d
    'field_1352' = 'y'
    'field_1350' = 'x'
    'field_1351' = 'z'
    
    # Block internal fields
    'field_10647' = 'stateManager'
    
    # Stairs/Slab fields
    'field_10938' = 'FACING'
    'field_10945' = 'DOUBLE'
    'field_10941' = 'TYPE'
    'field_12586' = 'DOUBLE'
    
    # FenceBlock properties
    'field_16584' = 'WATERLOGGED'
    'field_17619' = 'FACING'
    
    # Items (vanilla)
    'field_17507' = 'OAK_SAPLING'
    'field_17503' = 'SPRUCE_SAPLING'
    'field_17505' = 'BIRCH_SAPLING'
    'field_37511' = 'CHERRY_SAPLING'
    'field_28648' = 'AZALEA'
    'field_17506' = 'JUNGLE_SAPLING'
    'field_17508' = 'ACACIA_SAPLING'
    'field_17504' = 'DARK_OAK_SAPLING'
    'field_17523' = 'OAK_LEAVES'
    'field_28657' = 'AZALEA_LEAVES'
    'field_28658' = 'FLOWERING_AZALEA_LEAVES'
    'field_8270' = 'VINE'
    'field_28654' = 'GLOW_LICHEN'
    'field_28653' = 'MOSS_CARPET'
    'field_17524' = 'FERN'
    'field_28650' = 'HANGING_ROOTS'
    'field_28649' = 'SPORE_BLOSSOM'
    'field_28651' = 'MOSS_BLOCK'
    'field_28409' = 'LILY_PAD'
    'field_42694' = 'PINK_PETALS'
    'field_8858' = 'SAND'
    'field_17518' = 'DANDELION'
    'field_17519' = 'POPPY'
    'field_17522' = 'BLUE_ORCHID'
    
    # SoundEvents additional
    'field_43379' = 'SOUL_FIRE_AMBIENT'
    
    # Direction.Type
    'field_11062' = 'HORIZONTAL'
}

# Process all .java files
$files = Get-ChildItem -Path $dst -Recurse -Filter "*.java"
foreach ($file in $files) {
    $content = [System.IO.File]::ReadAllText($file.FullName, [System.Text.Encoding]::UTF8)
    
    # Additional imports
    foreach ($key in $additionalImports.Keys) {
        $content = $content.Replace($key, $additionalImports[$key])
    }
    
    # Additional class replacements
    foreach ($key in $additionalClasses.Keys) {
        $content = $content.Replace($key, $additionalClasses[$key])
    }
    
    # Additional methods
    foreach ($key in $additionalMethods.Keys) {
        $content = $content.Replace($key, $additionalMethods[$key])
    }
    
    # Additional fields
    foreach ($key in $additionalFields.Keys) {
        $content = $content.Replace($key, $additionalFields[$key])
    }
    
    # Fix remaining cast artifacts from decompiler
    $content = $content.Replace('(ItemPlacementContext)', '')
    $content = $content.Replace('(WorldAccess)', '')
    $content = $content.Replace('(BlockView)', '')
    $content = $content.Replace('(World)', '')
    $content = $content.Replace('(BlockPos)', '')
    $content = $content.Replace('(Hand)', '')
    $content = $content.Replace('(BlockHitResult)', '')
    $content = $content.Replace('(PlayerEntity)', '')
    
    # Fix AbstractBlock.Settings in comments
    $content = $content.Replace('net.minecraft.AbstractBlock$class_2251', 'net.minecraft.block.AbstractBlock.Settings')
    $content = $content.Replace('net.minecraft.StateManager$class_2690', 'net.minecraft.state.StateManager.Builder')
    $content = $content.Replace('net.minecraft.Direction$class_2351', 'net.minecraft.util.math.Direction.Axis')
    $content = $content.Replace('net.minecraft.Direction$class_2353', 'net.minecraft.util.math.Direction.Type')
    $content = $content.Replace('net.minecraft.Item$class_1793', 'net.minecraft.item.Item.Settings')
    
    [System.IO.File]::WriteAllText($file.FullName, $content, [System.Text.Encoding]::UTF8)
}

Write-Host "Second pass complete! Processed $($files.Count) files."
