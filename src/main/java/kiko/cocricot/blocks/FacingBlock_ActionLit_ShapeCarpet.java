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

import kiko.cocricot.blocks.FacingBlock_ActionLit;
import kiko.cocricot.blocks.util.ShapeUtil;
import net.minecraft.world.BlockView;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.block.BlockState;
import net.minecraft.state.property.Property;
import net.minecraft.block.ShapeContext;
import net.minecraft.block.AbstractBlock;

public class FacingBlock_ActionLit_ShapeCarpet
extends FacingBlock_ActionLit {
    public FacingBlock_ActionLit_ShapeCarpet(AbstractBlock.Settings settings) {
        super(settings);
    }

    public VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext ctx) {
        Direction direction = state.get(FACING);
        return switch (direction) {
            default -> FacingBlock_ActionLit_ShapeCarpet.createCuboidShape((double)0.0, (double)0.0, (double)14.0, (double)16.0, (double)16.0, (double)16.0);
            case Direction.SOUTH -> FacingBlock_ActionLit_ShapeCarpet.createCuboidShape((double)0.0, (double)0.0, (double)0.0, (double)16.0, (double)16.0, (double)2.0);
            case Direction.EAST -> FacingBlock_ActionLit_ShapeCarpet.createCuboidShape((double)14.0, (double)0.0, (double)0.0, (double)16.0, (double)16.0, (double)16.0);
            case Direction.WEST -> FacingBlock_ActionLit_ShapeCarpet.createCuboidShape((double)0.0, (double)0.0, (double)0.0, (double)2.0, (double)16.0, (double)16.0);
            case Direction.DOWN -> ShapeUtil.SHAPE_CARPET;
            case Direction.UP -> FacingBlock_ActionLit_ShapeCarpet.createCuboidShape((double)0.0, (double)14.0, (double)0.0, (double)16.0, (double)16.0, (double)16.0);
        };
    }
}

