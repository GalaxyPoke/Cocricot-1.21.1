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
 *  net.minecraft.util.math.Direction.Axis
 *  net.minecraft.VoxelShape
 *  net.minecraft.BlockState
 *  net.minecraft.state.StateManager.Builder
 *  net.minecraft.EnumProperty
 *  net.minecraft.Property
 *  net.minecraft.ShapeContext
 *  net.minecraft.WorldView
 *  net.minecraft.block.AbstractBlock.Settings
 */
package kiko.cocricot.blocks;

import kiko.cocricot.blocks.AxisBlock;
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
import net.minecraft.state.property.EnumProperty;
import net.minecraft.state.property.Property;
import net.minecraft.block.ShapeContext;
import net.minecraft.world.WorldView;
import net.minecraft.block.AbstractBlock;

public class AxisBlock_ConnectVertical_ShapeSlim
extends AxisBlock {
    public static final EnumProperty<VerticalEnum> VERTICAL = EnumProperty.of("vertical", VerticalEnum.class);
    protected static final VoxelShape Y_AXIS_AABB = Block.createCuboidShape((double)4.0, (double)0.0, (double)4.0, (double)12.0, (double)16.0, (double)12.0);
    protected static final VoxelShape Z_AXIS_AABB = Block.createCuboidShape((double)4.0, (double)4.0, (double)0.0, (double)12.0, (double)12.0, (double)16.0);
    protected static final VoxelShape X_AXIS_AABB = Block.createCuboidShape((double)0.0, (double)4.0, (double)4.0, (double)16.0, (double)12.0, (double)12.0);

    public AxisBlock_ConnectVertical_ShapeSlim(AbstractBlock.Settings settings) {
        super(settings);
        this.setDefaultState((this.getDefaultState().with(AXIS, Direction.Axis.Y)).with(VERTICAL, (VerticalEnum.SINGLE)));
    }

    public VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext ctx) {
        return switch ((Direction.Axis)state.get(AXIS)) {
            default -> X_AXIS_AABB;
            case Direction.Axis.Z -> Z_AXIS_AABB;
            case Direction.Axis.Y -> Y_AXIS_AABB;
        };
    }

    @Override
    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(new Property[]{AXIS, VERTICAL});
    }

    @Override
    public BlockState getPlacementState(ItemPlacementContext ctx) {
        World world = ctx.getWorld();
        BlockPos blockpos = ctx.getBlockPos();
        BlockState blockState = this.getDefaultState().with(AXIS, ctx.getPlayerLookDirection().getAxis());
        if (ctx.getPlayerLookDirection().getAxis() == Direction.Axis.Y) {
            return this.calculateBlockState(blockState, (WorldView)world, blockpos);
        }
        return blockState.with(VERTICAL, (VerticalEnum.MIDDLE));
    }

    public BlockState getStateForNeighborUpdate(BlockState state, Direction direction, BlockState neighborState, WorldAccess world, BlockPos pos, BlockPos neighborPos) {
        return this.calculateBlockState(state, (WorldView)world, pos);
    }

    private BlockState calculateBlockState(BlockState state, WorldView world, BlockPos pos) {
        Block current_block = state.getBlock();
        BlockState above_blockstate = world.getBlockState(pos.up());
        Block above_block = above_blockstate.getBlock();
        BlockState below_blockstate = world.getBlockState(pos.down());
        Block below_block = below_blockstate.getBlock();
        VerticalEnum verticalValue = above_block == current_block && below_block == current_block ? VerticalEnum.MIDDLE : (above_block == current_block && below_block != current_block ? VerticalEnum.LOWER : (above_block != current_block && below_block == current_block ? VerticalEnum.UPPER : VerticalEnum.SINGLE));
        return state.with(VERTICAL, (verticalValue));
    }
}

