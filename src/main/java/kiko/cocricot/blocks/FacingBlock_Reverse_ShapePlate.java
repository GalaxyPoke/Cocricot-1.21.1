/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.Formatting
 *  net.minecraft.ItemPlacementContext
 *  net.minecraft.ItemStack
 *  net.minecraft.TooltipType
 *  net.minecraft.BlockView
 *  net.minecraft.Block
 *  net.minecraft.BlockPos
 *  net.minecraft.Direction
 *  net.minecraft.Text
 *  net.minecraft.VoxelShape
 *  net.minecraft.BlockState
 *  net.minecraft.Property
 *  net.minecraft.ShapeContext
 *  net.minecraft.block.AbstractBlock.Settings
 *  org.jetbrains.annotations.Nullable
 */
package kiko.cocricot.blocks;

import java.util.List;
import kiko.cocricot.blocks.FacingBlock;
import net.minecraft.util.Formatting;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.world.BlockView;
import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.text.Text;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.block.BlockState;
import net.minecraft.state.property.Property;
import net.minecraft.block.ShapeContext;
import net.minecraft.block.AbstractBlock;
import org.jetbrains.annotations.Nullable;

public class FacingBlock_Reverse_ShapePlate
extends FacingBlock {
    public FacingBlock_Reverse_ShapePlate(AbstractBlock.Settings settings) {
        super(settings);
    }

    public VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext ctx) {
        Direction direction = state.get(FACING);
        return switch (direction) {
            default -> Block.createCuboidShape((double)0.0, (double)0.0, (double)12.0, (double)16.0, (double)16.0, (double)16.0);
            case Direction.SOUTH -> Block.createCuboidShape((double)0.0, (double)0.0, (double)0.0, (double)16.0, (double)16.0, (double)4.0);
            case Direction.EAST -> Block.createCuboidShape((double)12.0, (double)0.0, (double)0.0, (double)16.0, (double)16.0, (double)16.0);
            case Direction.WEST -> Block.createCuboidShape((double)0.0, (double)0.0, (double)0.0, (double)4.0, (double)16.0, (double)16.0);
            case Direction.DOWN -> Block.createCuboidShape((double)0.0, (double)0.0, (double)0.0, (double)16.0, (double)4.0, (double)16.0);
            case Direction.UP -> Block.createCuboidShape((double)0.0, (double)12.0, (double)0.0, (double)16.0, (double)16.0, (double)16.0);
        };
    }

    @Override
    public BlockState getPlacementState(ItemPlacementContext ctx) {
        Direction facing = ctx.getPlayerLookDirection();
        boolean isSneaking = ctx.getPlayer() != null && ctx.getPlayer().isSneaking();
        Direction playerHorizontalFacing = ctx.getHorizontalPlayerFacing().getOpposite();
        if (facing.getAxis().isHorizontal()) {
            if (isSneaking) {
                return this.getDefaultState().with(FACING, (ctx.getHitPos().y - (double)ctx.getBlockPos().getY() > 0.5 ? Direction.UP : Direction.DOWN));
            }
            return this.getDefaultState().with(FACING, playerHorizontalFacing);
        }
        if (facing == Direction.DOWN || facing == Direction.UP) {
            if (isSneaking) {
                return this.getDefaultState().with(FACING, playerHorizontalFacing);
            }
            return this.getDefaultState().with(FACING, facing);
        }
        return this.getDefaultState().with(FACING, Direction.NORTH);
    }

    public void appendTooltip(ItemStack stack, Item.TooltipContext context, List<Text> tooltip, TooltipType options) {
        tooltip.add(Text.translatable("tooltip.cocricot.reverse_plate").formatted(Formatting.GRAY));
        super.appendTooltip(stack, context, tooltip, options);
    }
}

