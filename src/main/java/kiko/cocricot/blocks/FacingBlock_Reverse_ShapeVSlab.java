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

import kiko.cocricot.blocks.FacingBlock_Reverse_ShapePlate;
import kiko.cocricot.blocks.util.ShapeUtil;
import net.minecraft.world.BlockView;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.block.BlockState;
import net.minecraft.state.property.Property;
import net.minecraft.block.ShapeContext;
import net.minecraft.block.AbstractBlock;

public class FacingBlock_Reverse_ShapeVSlab
extends FacingBlock_Reverse_ShapePlate {
    public FacingBlock_Reverse_ShapeVSlab(AbstractBlock.Settings settings) {
        super(settings);
    }

    @Override
    public VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext ctx) {
        Direction direction = state.get(FACING);
        return switch (direction) {
            default -> ShapeUtil.SHAPE_VSLAB_NORTH;
            case Direction.SOUTH -> ShapeUtil.SHAPE_VSLAB_SOUTH;
            case Direction.EAST -> ShapeUtil.SHAPE_VSLAB_WEST;
            case Direction.WEST -> ShapeUtil.SHAPE_VSLAB_EAST;
            case Direction.DOWN -> ShapeUtil.SHAPE_HALFBOTTOM;
            case Direction.UP -> ShapeUtil.SHAPE_HALFTOP;
        };
    }
}

