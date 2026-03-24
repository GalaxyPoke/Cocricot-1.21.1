/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.BlockView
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
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.block.BlockState;
import net.minecraft.state.property.Property;
import net.minecraft.block.ShapeContext;
import net.minecraft.block.AbstractBlock;

public class HorizontalFacingBlock_ShapeCounterTable
extends HorizontalFacingBlock {
    public HorizontalFacingBlock_ShapeCounterTable(AbstractBlock.Settings settings) {
        super(settings);
        this.setDefaultState(this.getDefaultState().with(FACING, Direction.NORTH));
    }

    public VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext ctx) {
        Direction direction = state.get(FACING);
        return switch (direction) {
            default -> HorizontalFacingBlock_ShapeCounterTable.createCuboidShape((double)0.0, (double)0.0, (double)8.0, (double)16.0, (double)2.0, (double)16.0);
            case Direction.SOUTH -> HorizontalFacingBlock_ShapeCounterTable.createCuboidShape((double)0.0, (double)0.0, (double)0.0, (double)16.0, (double)2.0, (double)8.0);
            case Direction.EAST -> HorizontalFacingBlock_ShapeCounterTable.createCuboidShape((double)8.0, (double)0.0, (double)0.0, (double)16.0, (double)2.0, (double)16.0);
            case Direction.WEST -> HorizontalFacingBlock_ShapeCounterTable.createCuboidShape((double)0.0, (double)0.0, (double)0.0, (double)8.0, (double)2.0, (double)16.0);
        };
    }
}

