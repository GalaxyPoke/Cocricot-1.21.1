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
 *  net.minecraft.VoxelShape
 *  net.minecraft.BlockState
 *  net.minecraft.state.StateManager.Builder
 *  net.minecraft.Properties
 *  net.minecraft.BooleanProperty
 *  net.minecraft.DirectionProperty
 *  net.minecraft.Property
 *  net.minecraft.ShapeContext
 *  net.minecraft.block.AbstractBlock.Settings
 */
package kiko.cocricot.blocks;

import kiko.cocricot.blocks.util.ShapeUtil;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.world.BlockView;
import net.minecraft.world.WorldAccess;
import net.minecraft.world.World;
import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.block.BlockState;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.Properties;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.state.property.DirectionProperty;
import net.minecraft.state.property.Property;
import net.minecraft.block.ShapeContext;
import net.minecraft.block.AbstractBlock;

public class HorizontalFacingBlock_ConnectUDLR_ShapeVSlab
extends Block {
    public static final DirectionProperty FACING = Properties.HORIZONTAL_FACING;
    public static final BooleanProperty UP = BooleanProperty.of("up");
    public static final BooleanProperty DOWN = BooleanProperty.of("down");
    public static final BooleanProperty LEFT = BooleanProperty.of("left");
    public static final BooleanProperty RIGHT = BooleanProperty.of("right");

    public HorizontalFacingBlock_ConnectUDLR_ShapeVSlab(AbstractBlock.Settings settings) {
        super(settings);
        this.setDefaultState(((((this.getDefaultState().with(FACING, Direction.NORTH)).with(UP, Boolean.valueOf(false))).with(DOWN, Boolean.valueOf(false))).with(LEFT, Boolean.valueOf(false))).with(RIGHT, Boolean.valueOf(false)));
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

    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(new Property[]{UP, DOWN, LEFT, RIGHT, FACING});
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
        Direction facing = state.get(FACING);
        Block block = state.getBlock();
        BlockState topBlockState = world.getBlockState(pos.up());
        BlockState bottomBlockState = world.getBlockState(pos.down());
        BlockState leftBlockState = world.getBlockState(pos.offset(facing.rotateYClockwise()));
        BlockState rightBlockState = world.getBlockState(pos.offset(facing.rotateYCounterclockwise()));
        boolean isTopSame = this.canConnect(topBlockState, block, facing);
        boolean isBottomSame = this.canConnect(bottomBlockState, block, facing);
        boolean isLeftSame = this.canConnect(leftBlockState, block, facing);
        boolean isRightSame = this.canConnect(rightBlockState, block, facing);
        return (((state.with(UP, Boolean.valueOf(isTopSame))).with(DOWN, Boolean.valueOf(isBottomSame))).with(LEFT, Boolean.valueOf(isLeftSame))).with(RIGHT, Boolean.valueOf(isRightSame));
    }

    private boolean canConnect(BlockState blockState, Block block, Direction facing) {
        return blockState.getBlock() == block && blockState.getProperties().contains(FACING) && blockState.get(FACING) == facing;
    }
}

