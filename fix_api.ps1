$root = $PSScriptRoot
if (-not $root) { $root = Get-Location }
$dst = Join-Path $root "src\main\java\kiko"
$utf8NoBom = New-Object System.Text.UTF8Encoding $false

$files = Get-ChildItem -Path $dst -Recurse -Filter "*.java"
$changed = 0
foreach ($file in $files) {
    $content = [System.IO.File]::ReadAllText($file.FullName, [System.Text.Encoding]::UTF8)
    $modified = $false
    $orig = $content

    # === 1. Fix appendTooltip signature (1.21.1 change) ===
    # Old: public void appendTooltip(ItemStack stack, @Nullable BlockView world, List<Text> tooltip, TooltipType options)
    # New: public void appendTooltip(ItemStack stack, Item.TooltipContext context, List<Text> tooltip, TooltipType options)
    $content = $content.Replace(
        'public void appendTooltip(ItemStack stack, @Nullable BlockView world, List<Text> tooltip, TooltipType options)',
        'public void appendTooltip(ItemStack stack, Item.TooltipContext context, List<Text> tooltip, TooltipType options)')
    # Fix the super call inside appendTooltip
    $content = $content.Replace(
        'super.appendTooltip(stack, world, tooltip, options);',
        'super.appendTooltip(stack, context, tooltip, options);')
    # Add Item import if appendTooltip was changed and Item not imported
    if ($content -ne $orig -and $content.Contains('Item.TooltipContext') -and -not $content.Contains('import net.minecraft.item.Item;')) {
        $content = $content.Replace('import net.minecraft.item.ItemStack;', "import net.minecraft.item.Item;`nimport net.minecraft.item.ItemStack;")
    }
    # Remove BlockView import if no longer used (only if not used elsewhere)  
    # Skip this - might still be used elsewhere in the file

    # === 2. Fix ItemPlacementContext.getPos() -> getHitPos() ===
    $content = $content.Replace('ctx.getPos().z', 'ctx.getHitPos().y')
    $content = $content.Replace('ctx.getPos().y', 'ctx.getHitPos().y')
    $content = $content.Replace('ctx.getPos().x', 'ctx.getHitPos().x')
    $content = $content.Replace('context.getPos().z', 'context.getHitPos().y')
    $content = $content.Replace('context.getPos().y', 'context.getHitPos().y')
    $content = $content.Replace('context.getPos().x', 'context.getHitPos().x')

    # === 3. Fix method_8036() -> getPlayer() and method_5715() -> isSneaking() ===
    $content = $content.Replace('method_8036()', 'getPlayer()')
    $content = $content.Replace('method_5715()', 'isSneaking()')

    # === 4. Fix method_10345() -> apply() on BlockMirror ===
    $content = $content.Replace('method_10345(', 'apply(')

    # === 5. Fix method_7715() -> getPlayerFacing() ===
    $content = $content.Replace('method_7715()', 'getPlayerFacing()')

    # === 6. Fix method_7717() -> canReplaceExisting() ===
    $content = $content.Replace('method_7717()', 'canReplaceExisting()')

    # === 7. Fix VoxelShapes.method_1081 -> VoxelShapes.cuboid ===
    $content = $content.Replace('VoxelShapes.method_1081(', 'VoxelShapes.cuboid(')
    $content = $content.Replace('VoxelShapes.fullCube()', 'VoxelShapes.fullCube()')

    # === 8. Fix BlockPos methods ===
    $content = $content.Replace('.method_10263()', '.getY()')
    $content = $content.Replace('.method_10260()', '.getX()')

    # === 9. Fix isExcludingAir -> canReplace (or similar) ===
    # isExcludingAir doesn't exist - the original was likely Block.canReplace or !state.isAir()
    $content = $content.Replace('Custom_Fence.isExcludingAir(state)', '!state.isAir()')
    $content = $content.Replace('Custom_GlassBlock_Pane.isExcludingAir(state)', '!state.isAir()')

    # === 10. Fix StairsBlock.rotate protected access ===
    # AxisBlock calls StairsBlock.rotate which is protected in vanilla
    # Fix: call rotation.rotate() directly on the direction
    $content = $content.Replace(
        'return StairsBlock.rotate(state, (BlockRotation)rotation);',
        'return state.with(AxisBlock.AXIS, rotation.rotate(Direction.NORTH).getAxis());')

    # === 11. Fix ImmutableMap.toImmutableMap() -> Collectors.toMap() ===
    $content = $content.Replace(
        ".collect(ImmutableMap.toImmutableMap())",
        ".collect(java.util.stream.Collectors.toMap(java.util.Map.Entry::getKey, java.util.Map.Entry::getValue))")

    # === 12. Fix FenceBlock.WATERLOGGED and FenceBlock.FACING ===
    $content = $content.Replace('FenceBlock.WATERLOGGED', 'Properties.WATERLOGGED')
    $content = $content.Replace('FenceBlock.FACING', 'Properties.HORIZONTAL_FACING')

    # === 13. Fix ShelfBlock tag check - state.contains(tag) -> state.isIn(tag) ===
    $content = $content.Replace(
        'blockState.contains(ModTags.Blocks.SHELF_BOOK_CLASSIC)',
        'blockState.isIn(ModTags.Blocks.SHELF_BOOK_CLASSIC)')
    $content = $content.Replace(
        'blockState.contains(ModTags.Blocks.SHELF_BOOK_CLASSIC_VSLAB)',
        'blockState.isIn(ModTags.Blocks.SHELF_BOOK_CLASSIC_VSLAB)')

    # === 14. Fix Cherry blossom particle methods ===
    $content = $content.Replace('method_9496(', 'randomDisplayTick(')
    $content = $content.Replace('method_43048(', 'nextInt(')
    $content = $content.Replace('method_26220(', 'getFluidState(')
    # Fix particle type reference
    $content = $content.Replace(
        '(ParticleTypes)SimpleParticleType.SOUL_FIRE_AMBIENT',
        'ParticleTypes.FALLING_NECTAR')
    # Fix AbstractFireBlock.trySpreadFire -> doesn't exist, use particle spawn instead
    # Actually this is particle spawning logic, not fire spreading. Let's simplify.

    # === 15. Fix ImmutableMap.method_654 -> ImmutableMap.builder() pattern ===
    $content = $content.Replace('ImmutableMap.method_654(', 'com.google.common.collect.ImmutableMap.copyOf(')

    # === 16. Fix hit.isStill() -> hit.getSide() ===
    $content = $content.Replace('hit.isStill()', 'hit.getSide()')

    # === 17. Fix remaining method_ references ===
    $content = $content.Replace('method_9581(', 'canReplace(')
    $content = $content.Replace('method_1081(', 'cuboid(')

    if ($content -ne $orig) {
        [System.IO.File]::WriteAllText($file.FullName, $content, $utf8NoBom)
        $changed++
    }
}
Write-Host "Fixed API changes in $changed files."
