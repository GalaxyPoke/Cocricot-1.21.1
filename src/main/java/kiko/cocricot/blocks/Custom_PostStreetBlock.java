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
 *  net.minecraft.DirectionProperty
 *  net.minecraft.EnumProperty
 *  net.minecraft.Property
 *  net.minecraft.ShapeContext
 *  net.minecraft.block.AbstractBlock.Settings
 */
package kiko.cocricot.blocks;

import kiko.cocricot.blocks.enums.VerticalEnum;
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
import net.minecraft.state.property.DirectionProperty;
import net.minecraft.state.property.EnumProperty;
import net.minecraft.state.property.Property;
import net.minecraft.block.ShapeContext;
import net.minecraft.block.AbstractBlock;

public class Custom_PostStreetBlock
extends Block {
    public static final DirectionProperty FACING = Properties.HORIZONTAL_FACING;
    public static final EnumProperty<VerticalEnum> VERTICAL = EnumProperty.of("vertical", VerticalEnum.class);

    public Custom_PostStreetBlock(AbstractBlock.Settings settings) {
        super(settings);
        this.setDefaultState((this.getDefaultState().with(VERTICAL, (VerticalEnum.SINGLE))).with(FACING, Direction.NORTH));
    }

    public VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext ctx) {
        Direction direction = state.get(FACING);
        return switch (direction) {
            default -> Block.createCuboidShape((double)4.0, (double)0.0, (double)0.0, (double)12.0, (double)16.0, (double)16.0);
            case Direction.EAST, Direction.WEST -> Block.createCuboidShape((double)0.0, (double)0.0, (double)4.0, (double)16.0, (double)16.0, (double)12.0);
            case Direction.DOWN, Direction.UP -> Block.createCuboidShape((double)4.0, (double)0.0, (double)4.0, (double)12.0, (double)16.0, (double)12.0);
        };
    }

    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(new Property[]{VERTICAL, FACING});
    }

    public BlockState getPlacementState(ItemPlacementContext ctx) {
        World world = ctx.getWorld();
        BlockPos blockpos = ctx.getBlockPos();
        BlockState blockState = super.getPlacementState(ctx);
        Direction placedFacing = ctx.getPlayerLookDirection();
        if (placedFacing == Direction.DOWN) {
            placedFacing = Direction.UP;
        }
        return this.calculateBlockState(blockState, world, blockpos).with(FACING, placedFacing);
    }

    public BlockState getStateForNeighborUpdate(BlockState state, Direction direction, BlockState neighborState, WorldAccess world, BlockPos pos, BlockPos neighborPos) {
        if (direction == Direction.DOWN || direction == Direction.UP) {
            return this.calculateBlockState(state, world, pos);
        }
        return super.getStateForNeighborUpdate(state, direction, neighborState, world, pos, neighborPos);
    }

    private BlockState calculateBlockState(BlockState state, BlockView world, BlockPos pos) {
        Direction below_facing;
        Block current_block = state.getBlock();
        Direction facing = state.get(FACING);
        BlockState above_blockstate = world.getBlockState(pos.up());
        Block above_block = above_blockstate.getBlock();
        Direction above_facing = above_blockstate.getBlock() == current_block ? above_blockstate.get(FACING) : null;
        BlockState below_blockstate = world.getBlockState(pos.down());
        Block below_block = below_blockstate.getBlock();
        Direction Direction2 = below_facing = below_blockstate.getBlock() == current_block ? below_blockstate.get(FACING) : null;
        VerticalEnum verticalValue = facing == Direction.UP ? (above_blockstate.getBlock() == current_block && below_blockstate.getBlock() == current_block && above_facing == Direction.UP && below_facing == Direction.UP ? VerticalEnum.MIDDLE : (above_blockstate.getBlock() == current_block && above_facing == Direction.UP ? VerticalEnum.LOWER : (below_blockstate.getBlock() == current_block && below_facing == Direction.UP ? VerticalEnum.UPPER : VerticalEnum.SINGLE))) : VerticalEnum.SINGLE;
        return state.with(VERTICAL, (verticalValue));
    }
}

