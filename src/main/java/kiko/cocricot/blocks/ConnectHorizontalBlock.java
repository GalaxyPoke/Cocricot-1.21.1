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
 *  net.minecraft.BlockState
 *  net.minecraft.state.StateManager.Builder
 *  net.minecraft.Properties
 *  net.minecraft.DirectionProperty
 *  net.minecraft.EnumProperty
 *  net.minecraft.Property
 *  net.minecraft.block.AbstractBlock.Settings
 */
package kiko.cocricot.blocks;

import kiko.cocricot.blocks.enums.HorizontalEnum;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.world.BlockView;
import net.minecraft.world.WorldAccess;
import net.minecraft.world.World;
import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.block.BlockState;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.Properties;
import net.minecraft.state.property.DirectionProperty;
import net.minecraft.state.property.EnumProperty;
import net.minecraft.state.property.Property;
import net.minecraft.block.AbstractBlock;

public class ConnectHorizontalBlock
extends Block {
    public static final DirectionProperty FACING = Properties.HORIZONTAL_FACING;
    public static final EnumProperty<HorizontalEnum> HORIZONTAL = EnumProperty.of("horizontal", HorizontalEnum.class);

    public ConnectHorizontalBlock(AbstractBlock.Settings settings) {
        super(settings);
        this.setDefaultState((this.getDefaultState().with(FACING, Direction.NORTH)).with(HORIZONTAL, (HorizontalEnum.SINGLE)));
    }

    public boolean isSideInvisible(BlockState state, BlockState stateFrom, Direction direction) {
        return stateFrom.isOf(this) || super.isSideInvisible(state, stateFrom, direction);
    }

    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(new Property[]{HORIZONTAL, FACING});
    }

    public BlockState getPlacementState(ItemPlacementContext ctx) {
        World world = ctx.getWorld();
        BlockPos blockpos = ctx.getBlockPos();
        BlockState blockState = super.getPlacementState(ctx);
        return this.calculateBlockState(blockState, world, blockpos).with(FACING, ctx.getHorizontalPlayerFacing().getOpposite());
    }

    public BlockState getStateForNeighborUpdate(BlockState state, Direction direction, BlockState neighborState, WorldAccess world, BlockPos pos, BlockPos neighborPos) {
        return this.calculateBlockState(state, world, pos);
    }

    private BlockState calculateBlockState(BlockState state, BlockView world, BlockPos pos) {
        boolean isRightSameBlockAndFacing;
        Block currentBlock = state.getBlock();
        Direction facing = state.get(FACING);
        BlockState leftBlockState = world.getBlockState(pos.offset(facing.rotateYCounterclockwise()));
        BlockState rightBlockState = world.getBlockState(pos.offset(facing.rotateYClockwise()));
        boolean isLeftSameBlockAndFacing = leftBlockState.getBlock() == currentBlock && leftBlockState.get(FACING) == facing;
        boolean bl = isRightSameBlockAndFacing = rightBlockState.getBlock() == currentBlock && rightBlockState.get(FACING) == facing;
        HorizontalEnum horizontalValue = isLeftSameBlockAndFacing && isRightSameBlockAndFacing ? HorizontalEnum.MIDDLE : (isLeftSameBlockAndFacing ? HorizontalEnum.LEFT : (isRightSameBlockAndFacing ? HorizontalEnum.RIGHT : HorizontalEnum.SINGLE));
        return state.with(HORIZONTAL, (horizontalValue));
    }
}

