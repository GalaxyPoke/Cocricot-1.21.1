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
 *  net.minecraft.BooleanProperty
 *  net.minecraft.Property
 *  net.minecraft.block.AbstractBlock.Settings
 */
package kiko.cocricot.blocks;

import kiko.cocricot.blocks.ConnectHorizontalBlock_10f;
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
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.state.property.Property;
import net.minecraft.block.AbstractBlock;

public class Custom_Pergola
extends ConnectHorizontalBlock_10f {
    public static final BooleanProperty ON = BooleanProperty.of("on");

    public Custom_Pergola(AbstractBlock.Settings settings) {
        super(settings);
        this.setDefaultState(((this.getDefaultState().with(FACING, Direction.NORTH)).with(HORIZONTAL, (HorizontalEnum.SINGLE))).with(ON, Boolean.valueOf(false)));
    }

    @Override
    public float getAmbientOcclusionLightLevel(BlockState state, BlockView world, BlockPos pos) {
        return 1.0f;
    }

    @Override
    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(new Property[]{HORIZONTAL, FACING, ON});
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
        boolean isFrontSameBlockAndFacing;
        Block current_block = state.getBlock();
        Direction facing = state.get(FACING);
        BlockState left_blockstate = world.getBlockState(pos.offset(facing.rotateYCounterclockwise()));
        Block left_block = left_blockstate.getBlock();
        boolean isLeftSameBlock = left_block == current_block;
        BlockState right_blockstate = world.getBlockState(pos.offset(facing.rotateYClockwise()));
        Block right_block = right_blockstate.getBlock();
        boolean isRightSameBlock = right_block == current_block;
        BlockState front_blockstate = world.getBlockState(pos.offset(facing));
        Block front_block = front_blockstate.getBlock();
        boolean bl = isFrontSameBlockAndFacing = front_block == current_block && front_blockstate.get(FACING) == facing;
        HorizontalEnum horizontalValue = isLeftSameBlock && isRightSameBlock ? HorizontalEnum.MIDDLE : (isLeftSameBlock ? HorizontalEnum.RIGHT : (isRightSameBlock ? HorizontalEnum.LEFT : HorizontalEnum.SINGLE));
        boolean onValue = isFrontSameBlockAndFacing;
        return (state.with(HORIZONTAL, (horizontalValue))).with(ON, Boolean.valueOf(onValue));
    }
}

