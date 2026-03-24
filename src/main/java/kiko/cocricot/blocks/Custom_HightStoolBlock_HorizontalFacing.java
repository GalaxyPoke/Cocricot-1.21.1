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
 *  net.minecraft.Properties
 *  net.minecraft.DirectionProperty
 *  net.minecraft.Property
 *  net.minecraft.block.AbstractBlock.Settings
 */
package kiko.cocricot.blocks;

import java.util.Objects;
import kiko.cocricot.blocks.Custom_HightStoolBlock;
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
import net.minecraft.state.property.Property;
import net.minecraft.block.AbstractBlock;

public class Custom_HightStoolBlock_HorizontalFacing
extends Custom_HightStoolBlock {
    public static final DirectionProperty FACING = Properties.HORIZONTAL_FACING;

    public Custom_HightStoolBlock_HorizontalFacing(AbstractBlock.Settings settings) {
        super(settings);
        this.setDefaultState((this.getDefaultState().with(ON, Boolean.valueOf(false))).with(FACING, Direction.NORTH));
    }

    @Override
    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(new Property[]{ON, FACING});
    }

    @Override
    public BlockState getPlacementState(ItemPlacementContext ctx) {
        World world = ctx.getWorld();
        BlockPos blockpos = ctx.getBlockPos();
        BlockState blockState = super.getPlacementState(ctx);
        return this.calculateBlockState(Objects.requireNonNull(blockState), world, blockpos).with(FACING, ctx.getHorizontalPlayerFacing().getOpposite());
    }

    private BlockState calculateBlockState(BlockState state, WorldAccess world, BlockPos pos) {
        VoxelShape belowShape = world.getBlockState(pos.down()).getCollisionShape(world, pos.down());
        double belowShapeMaxY = belowShape.getMax(Direction.Axis.Y);
        boolean isOn = belowShapeMaxY == 0.5;
        return state.with(ON, Boolean.valueOf(isOn));
    }
}

