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

import kiko.cocricot.blocks.FacingBlock;
import net.minecraft.world.BlockView;
import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.block.BlockState;
import net.minecraft.state.property.Property;
import net.minecraft.block.ShapeContext;
import net.minecraft.block.AbstractBlock;

public class Custom_PostSignBlock
extends FacingBlock {
    public Custom_PostSignBlock(AbstractBlock.Settings settings) {
        super(settings);
    }

    public VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext ctx) {
        Direction direction = state.get(FACING);
        return switch (direction) {
            default -> Block.createCuboidShape((double)4.0, (double)0.0, (double)0.0, (double)12.0, (double)16.0, (double)16.0);
            case Direction.EAST, Direction.WEST -> Block.createCuboidShape((double)0.0, (double)0.0, (double)4.0, (double)16.0, (double)16.0, (double)12.0);
            case Direction.DOWN, Direction.UP -> Block.createCuboidShape((double)4.0, (double)0.0, (double)4.0, (double)12.0, (double)16.0, (double)12.0);
        };
    }
}

