/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.ItemPlacementContext
 *  net.minecraft.BlockView
 *  net.minecraft.WorldAccess
 *  net.minecraft.World
 *  net.minecraft.BlockPos
 *  net.minecraft.Direction
 *  net.minecraft.VoxelShape
 *  net.minecraft.BlockState
 *  net.minecraft.Property
 *  net.minecraft.ShapeContext
 *  net.minecraft.block.AbstractBlock.Settings
 */
package kiko.cocricot.blocks;

import kiko.cocricot.blocks.Custom_ShelfBlock;
import kiko.cocricot.blocks.util.ShapeUtil;
import kiko.cocricot.common.ModTags;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.world.BlockView;
import net.minecraft.world.WorldAccess;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.block.BlockState;
import net.minecraft.state.property.Property;
import net.minecraft.block.ShapeContext;
import net.minecraft.block.AbstractBlock;

public class Custom_ShelfBlock_ShapeVSlab
extends Custom_ShelfBlock {
    public Custom_ShelfBlock_ShapeVSlab(AbstractBlock.Settings settings) {
        super(settings);
    }

    public VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext ctx) {
        Direction direction = state.get(FACING);
        return switch (direction) {
            default -> ShapeUtil.SHAPE_VSLAB_NORTH;
            case Direction.SOUTH -> ShapeUtil.SHAPE_VSLAB_SOUTH;
            case Direction.EAST -> ShapeUtil.SHAPE_VSLAB_WEST;
            case Direction.WEST -> ShapeUtil.SHAPE_VSLAB_EAST;
        };
    }

    @Override
    public BlockState getPlacementState(ItemPlacementContext ctx) {
        World world = ctx.getWorld();
        BlockPos blockpos = ctx.getBlockPos();
        BlockState blockState = super.getPlacementState(ctx);
        return this.calculateBlockState(blockState, world, blockpos).with(FACING, ctx.getHorizontalPlayerFacing().getOpposite());
    }

    @Override
    public BlockState getStateForNeighborUpdate(BlockState state, Direction direction, BlockState neighborState, WorldAccess world, BlockPos pos, BlockPos neighborPos) {
        return this.calculateBlockState(state, world, pos);
    }

    private BlockState calculateBlockState(BlockState state, BlockView world, BlockPos pos) {
        Direction facing = state.get(FACING);
        BlockState topBlockState = world.getBlockState(pos.up());
        BlockState bottomBlockState = world.getBlockState(pos.down());
        BlockState leftBlockState = world.getBlockState(pos.offset(facing.rotateYClockwise()));
        BlockState rightBlockState = world.getBlockState(pos.offset(facing.rotateYCounterclockwise()));
        boolean isTopSame = this.isSameTagAndFacing(topBlockState, state, facing);
        boolean isBottomSame = this.isSameTagAndFacing(bottomBlockState, state, facing);
        boolean isLeftSame = this.isSameTagAndFacing(leftBlockState, state, facing);
        boolean isRightSame = this.isSameTagAndFacing(rightBlockState, state, facing);
        return (((state.with(UP, Boolean.valueOf(isTopSame))).with(DOWN, Boolean.valueOf(isBottomSame))).with(LEFT, Boolean.valueOf(isLeftSame))).with(RIGHT, Boolean.valueOf(isRightSame));
    }

    private boolean isSameTagAndFacing(BlockState blockState, BlockState currentBlockState, Direction facing) {
        return blockState.isIn(ModTags.Blocks.SHELF_BOOK_CLASSIC_VSLAB) && blockState.getProperties().contains(FACING) && blockState.get(FACING) == facing;
    }
}

