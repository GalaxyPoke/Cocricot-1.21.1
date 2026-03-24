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
 *  net.minecraft.BooleanProperty
 *  net.minecraft.DirectionProperty
 *  net.minecraft.Property
 *  net.minecraft.block.AbstractBlock.Settings
 */
package kiko.cocricot.blocks;

import kiko.cocricot.blocks.HorizontalFacingBlock;
import kiko.cocricot.common.ModTags;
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
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.state.property.DirectionProperty;
import net.minecraft.state.property.Property;
import net.minecraft.block.AbstractBlock;

public class Custom_ShelfBlock
extends HorizontalFacingBlock {
    public static final DirectionProperty FACING = Properties.HORIZONTAL_FACING;
    public static final BooleanProperty UP = BooleanProperty.of("up");
    public static final BooleanProperty DOWN = BooleanProperty.of("down");
    public static final BooleanProperty LEFT = BooleanProperty.of("left");
    public static final BooleanProperty RIGHT = BooleanProperty.of("right");

    public Custom_ShelfBlock(AbstractBlock.Settings settings) {
        super(settings);
        this.setDefaultState(((((this.getDefaultState().with(FACING, Direction.NORTH)).with(UP, Boolean.valueOf(false))).with(DOWN, Boolean.valueOf(false))).with(LEFT, Boolean.valueOf(false))).with(RIGHT, Boolean.valueOf(false)));
    }

    @Override
    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(new Property[]{FACING, UP, DOWN, LEFT, RIGHT});
    }

    @Override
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
        return blockState.isIn(ModTags.Blocks.SHELF_BOOK_CLASSIC) && blockState.getProperties().contains(FACING) && blockState.get(FACING) == facing;
    }
}

