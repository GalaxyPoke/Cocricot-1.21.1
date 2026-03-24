/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.Formatting
 *  net.minecraft.ItemPlacementContext
 *  net.minecraft.ItemStack
 *  net.minecraft.TooltipType
 *  net.minecraft.BlockView
 *  net.minecraft.BlockPos
 *  net.minecraft.Direction
 *  net.minecraft.Text
 *  net.minecraft.VoxelShapes
 *  net.minecraft.VoxelShape
 *  net.minecraft.BlockState
 *  net.minecraft.Property
 *  net.minecraft.ShapeContext
 *  net.minecraft.block.AbstractBlock.Settings
 *  org.jetbrains.annotations.Nullable
 */
package kiko.cocricot.blocks;

import java.util.List;
import kiko.cocricot.blocks.PositionTBBlock;
import kiko.cocricot.blocks.enums.PositionEnum;
import net.minecraft.util.Formatting;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.world.BlockView;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.text.Text;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.block.BlockState;
import net.minecraft.state.property.Property;
import net.minecraft.block.ShapeContext;
import net.minecraft.block.AbstractBlock;
import org.jetbrains.annotations.Nullable;

public class PositionTBBlock_Reverse
extends PositionTBBlock {
    public PositionTBBlock_Reverse(AbstractBlock.Settings settings) {
        super(settings);
    }

    public float getAmbientOcclusionLightLevel(BlockState state, BlockView world, BlockPos pos) {
        return 1.0f;
    }

    @Override
    public VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
        return VoxelShapes.empty();
    }

    @Override
    public BlockState getPlacementState(ItemPlacementContext ctx) {
        boolean isShiftKeyDown;
        BlockPos blockPos = ctx.getBlockPos();
        BlockState defaultState = this.getDefaultState().with(POSITION, (PositionEnum.BOTTOM));
        Direction clickedFace = ctx.getPlayerLookDirection();
        boolean bl = isShiftKeyDown = ctx.getPlayer() != null && ctx.getPlayer().isSneaking();
        if (!(clickedFace == Direction.UP || clickedFace != Direction.DOWN && ctx.getHitPos().y - (double)blockPos.getY() > 0.5)) {
            return isShiftKeyDown ? defaultState.with(POSITION, (PositionEnum.TOP)) : defaultState;
        }
        return isShiftKeyDown ? defaultState : defaultState.with(POSITION, (PositionEnum.TOP));
    }

    public void appendTooltip(ItemStack stack, Item.TooltipContext context, List<Text> tooltip, TooltipType options) {
        tooltip.add(Text.translatable("tooltip.cocricot.reverse").formatted(Formatting.GRAY));
        super.appendTooltip(stack, context, tooltip, options);
    }
}

