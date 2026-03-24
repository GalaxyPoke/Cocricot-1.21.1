/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.BlockView
 *  net.minecraft.Block
 *  net.minecraft.BlockPos
 *  net.minecraft.Direction
 *  net.minecraft.VoxelShape
 *  net.minecraft.BlockState
 *  net.minecraft.Property
 *  net.minecraft.ShapeContext
 *  net.minecraft.block.AbstractBlock.Settings
 */
package kiko.cocricot.blocks;

import kiko.cocricot.blocks.HorizontalFacingBlock_ActionShift;
import net.minecraft.world.BlockView;
import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.block.BlockState;
import net.minecraft.state.property.Property;
import net.minecraft.block.ShapeContext;
import net.minecraft.block.AbstractBlock;

public class Custom_GlassBlock_HorizontalFacing_ActionShift
extends HorizontalFacingBlock_ActionShift {
    public Custom_GlassBlock_HorizontalFacing_ActionShift(AbstractBlock.Settings settings) {
        super(settings);
    }

    public float getAmbientOcclusionLightLevel(BlockState state, BlockView world, BlockPos pos) {
        return 1.0f;
    }

    public boolean isTransparent(BlockState state, BlockView world, BlockPos pos) {
        return true;
    }

    public boolean isSideInvisible(BlockState state, BlockState stateFrom, Direction direction) {
        if (stateFrom.isOf(this)) {
            return true;
        }
        return super.isSideInvisible(state, stateFrom, direction);
    }

    @Override
    public VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext ctx) {
        boolean isShift = state.get(SHIFT);
        Direction facing = state.get(FACING);
        if (isShift) {
            return switch (facing) {
                case Direction.SOUTH -> Custom_GlassBlock_HorizontalFacing_ActionShift.createCuboidShape((double)0.0, (double)0.0, (double)0.0, (double)16.0, (double)8.0, (double)2.0);
                case Direction.WEST -> Custom_GlassBlock_HorizontalFacing_ActionShift.createCuboidShape((double)0.0, (double)0.0, (double)0.0, (double)2.0, (double)8.0, (double)16.0);
                case Direction.EAST -> Custom_GlassBlock_HorizontalFacing_ActionShift.createCuboidShape((double)14.0, (double)0.0, (double)0.0, (double)16.0, (double)8.0, (double)16.0);
                default -> Custom_GlassBlock_HorizontalFacing_ActionShift.createCuboidShape((double)0.0, (double)0.0, (double)14.0, (double)16.0, (double)8.0, (double)16.0);
            };
        }
        return Custom_GlassBlock_HorizontalFacing_ActionShift.createCuboidShape((double)0.0, (double)0.0, (double)0.0, (double)16.0, (double)16.0, (double)16.0);
    }
}

