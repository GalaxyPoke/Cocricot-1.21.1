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

import kiko.cocricot.blocks.HorizontalFacingBlock;
import net.minecraft.world.BlockView;
import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.block.BlockState;
import net.minecraft.state.property.Property;
import net.minecraft.block.ShapeContext;
import net.minecraft.block.AbstractBlock;

public class HorizontalFacingBlock_ShapeAwningFringe
extends HorizontalFacingBlock {
    public HorizontalFacingBlock_ShapeAwningFringe(AbstractBlock.Settings settings) {
        super(settings);
        this.setDefaultState(this.getDefaultState().with(FACING, Direction.NORTH));
    }

    public VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext ctx) {
        Direction direction = state.get(FACING);
        switch (direction) {
            default: {
                return Block.createCuboidShape((double)0.0, (double)0.0, (double)8.0, (double)16.0, (double)8.0, (double)16.0);
            }
            case SOUTH: {
                return Block.createCuboidShape((double)0.0, (double)0.0, (double)0.0, (double)16.0, (double)8.0, (double)8.0);
            }
            case EAST: {
                return Block.createCuboidShape((double)8.0, (double)0.0, (double)0.0, (double)16.0, (double)8.0, (double)16.0);
            }
            case WEST: 
        }
        return Block.createCuboidShape((double)0.0, (double)0.0, (double)0.0, (double)8.0, (double)8.0, (double)16.0);
    }
}

