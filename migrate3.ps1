$root = $PSScriptRoot
if (-not $root) { $root = Get-Location }
$dst = Join-Path $root "src\main\java\kiko"

$replacements = @{
    # === Remaining class imports ===
    'import net.minecraft.class_2778;' = 'import net.minecraft.block.enums.StairShape;'
    'import net.minecraft.class_2760;' = 'import net.minecraft.block.enums.BlockHalf;'
    'import net.minecraft.class_2383;' = 'import net.minecraft.block.HorizontalFacingBlock;'
    'import net.minecraft.class_1309;' = 'import net.minecraft.entity.LivingEntity;'
    'import net.minecraft.class_1297;' = 'import net.minecraft.entity.Entity;'
    'import net.minecraft.class_2750;' = 'import net.minecraft.block.enums.SlabType;'
    
    # === Remaining class names ===
    'class_2778' = 'StairShape'
    'class_2760' = 'BlockHalf'
    'class_2383' = 'HorizontalFacingBlock'
    'class_1309' = 'LivingEntity'
    'class_1297' = 'Entity'
    
    # === Remaining methods ===
    'method_26186' = 'rotate'
    'method_11664' = 'getDefaultState'
    'method_10264' = 'getY'
    'method_10161' = 'getHorizontal'
    'method_1084' = 'union'
    'method_9526' = 'hasSidedTransparency'
    'method_8316' = 'getFluidState'
    'method_9567' = 'onPlaced'
    'method_5735' = 'getHorizontalFacing'
    'method_9576' = 'onBreak'
    'method_7337' = 'isCreative'
    'method_9511' = 'dropStacks'
    'method_6047' = 'getMainHandStack'
    'method_8444' = 'syncWorldEvent'
    'method_9507' = 'getRawIdFromState'
    'method_22352' = 'removeBlock'
    'method_31605' = 'getTopY'
    'method_26215' = 'isReplaceable'
    'method_9556' = 'afterBreak'
    'method_28498' = 'contains'
    'method_10170' = 'rotateYClockwise'
    
    # === StairShape fields ===
    'field_12710' = 'STRAIGHT'
    'field_12708' = 'INNER_LEFT'
    'field_12709' = 'INNER_RIGHT'
    'field_12712' = 'OUTER_LEFT'
    'field_12713' = 'OUTER_RIGHT'
    
    # === BlockHalf fields ===
    'field_12617' = 'BOTTOM'
    'field_12619' = 'TOP'
    
    # === Properties fields ===
    'field_12518' = 'BLOCK_HALF'
    'field_12503' = 'STAIR_SHAPE'
    'field_11177' = 'FACING'
    
    # === Stairs internal fields ===
    'field_10943' = 'BOTTOM_SHAPE'
    'field_10942' = 'TOP_SHAPE' 
    'field_10944' = 'BOTTOM_SHAPE'
    'field_10939' = 'BOTTOM_NORTH_WEST_CORNER_SHAPE'
    
    # === Blocks vanilla ===
    'field_10124' = 'AIR'
    
    # === BedFrame / Entity methods ===
    'method_5998' = 'getStackInHand'
    'method_7909' = 'getItem'
}

$files = Get-ChildItem -Path $dst -Recurse -Filter "*.java"
foreach ($file in $files) {
    $content = [System.IO.File]::ReadAllText($file.FullName, [System.Text.Encoding]::UTF8)
    
    foreach ($key in $replacements.Keys) {
        $content = $content.Replace($key, $replacements[$key])
    }
    
    # Fix VoxelShapes cast artifacts
    $content = $content.Replace('(VoxelShape)', '')
    
    [System.IO.File]::WriteAllText($file.FullName, $content, [System.Text.Encoding]::UTF8)
}

Write-Host "Third pass complete! Processed $($files.Count) files."
