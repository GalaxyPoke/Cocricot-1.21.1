/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.ItemPlacementContext
 *  net.minecraft.BlockView
 *  net.minecraft.WorldAccess
 *  net.minecraft.World
 *  net.minecraft.Block
 *  net.minecraft.BlockPos
 *  net.minecraft.Direction
 *  net.minecraft.ConnectingBlock
 *  net.minecraft.BlockState
 *  net.minecraft.state.StateManager.Builder
 *  net.minecraft.BooleanProperty
 *  net.minecraft.Property
 *  net.minecraft.block.AbstractBlock.Settings
 */
package kiko.cocricot.blocks;

import kiko.cocricot.blocks.ConnectHorizontalBlock;
import kiko.cocricot.blocks.enums.HorizontalEnum;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.world.BlockView;
import net.minecraft.world.WorldAccess;
import net.minecraft.world.World;
import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.block.ConnectingBlock;
import net.minecraft.block.BlockState;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.state.property.Property;
import net.minecraft.block.AbstractBlock;

public class ConnectHorizontalBlock_ConnectUD
extends ConnectHorizontalBlock {
    public static final BooleanProperty UP = ConnectingBlock.UP;
    public static final BooleanProperty DOWN = ConnectingBlock.DOWN;

    public ConnectHorizontalBlock_ConnectUD(AbstractBlock.Settings settings) {
        super(settings);
        this.setDefaultState((((this.getDefaultState().with(FACING, Direction.NORTH)).with(HORIZONTAL, (HorizontalEnum.SINGLE))).with(UP, Boolean.valueOf(false))).with(DOWN, Boolean.valueOf(false)));
    }

    @Override
    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(new Property[]{HORIZONTAL, FACING, UP, DOWN});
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
        boolean isRightSameBlock;
        Block currentBlock = state.getBlock();
        Direction facing = state.get(FACING);
        BlockState leftBlockState = world.getBlockState(pos.offset(facing.rotateYCounterclockwise()));
        BlockState rightBlockState = world.getBlockState(pos.offset(facing.rotateYClockwise()));
        BlockState upBlockState = world.getBlockState(pos.up());
        BlockState downBlockState = world.getBlockState(pos.down());
        boolean isUpSameBlock = upBlockState.getBlock() == currentBlock && upBlockState.get(FACING) == facing;
        boolean isDownSameBlock = downBlockState.getBlock() == currentBlock && downBlockState.get(FACING) == facing;
        boolean isLeftSameBlock = leftBlockState.getBlock() == currentBlock && leftBlockState.get(FACING) == facing;
        boolean bl = isRightSameBlock = rightBlockState.getBlock() == currentBlock && rightBlockState.get(FACING) == facing;
        HorizontalEnum horizontalValue = isLeftSameBlock && isRightSameBlock ? HorizontalEnum.MIDDLE : (isLeftSameBlock ? HorizontalEnum.LEFT : (isRightSameBlock ? HorizontalEnum.RIGHT : HorizontalEnum.SINGLE));
        return ((state.with(HORIZONTAL, (horizontalValue))).with(UP, Boolean.valueOf(isUpSameBlock))).with(DOWN, Boolean.valueOf(isDownSameBlock));
    }
}

