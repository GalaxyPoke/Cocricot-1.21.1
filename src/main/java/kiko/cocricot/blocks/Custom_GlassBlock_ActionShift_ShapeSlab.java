/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.BlockView
 *  net.minecraft.Block
 *  net.minecraft.BlockPos
 *  net.minecraft.VoxelShape
 *  net.minecraft.BlockState
 *  net.minecraft.Property
 *  net.minecraft.ShapeContext
 *  net.minecraft.block.AbstractBlock.Settings
 */
package kiko.cocricot.blocks;

import kiko.cocricot.blocks.Custom_GlassBlock_ActionShift;
import kiko.cocricot.blocks.enums.ShiftEnum;
import net.minecraft.world.BlockView;
import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.block.BlockState;
import net.minecraft.state.property.Property;
import net.minecraft.block.ShapeContext;
import net.minecraft.block.AbstractBlock;

public class Custom_GlassBlock_ActionShift_ShapeSlab
extends Custom_GlassBlock_ActionShift {
    public Custom_GlassBlock_ActionShift_ShapeSlab(AbstractBlock.Settings settings) {
        super(settings);
    }

    @Override
    public VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext ctx) {
        ShiftEnum shift = (ShiftEnum)(state.get(SHIFT));
        return switch (shift) {
            default -> Block.createCuboidShape((double)0.0, (double)0.0, (double)0.0, (double)16.0, (double)8.0, (double)16.0);
            case ShiftEnum.NORTH -> Block.createCuboidShape((double)0.0, (double)0.0, (double)14.0, (double)16.0, (double)8.0, (double)16.0);
            case ShiftEnum.SOUTH -> Block.createCuboidShape((double)0.0, (double)0.0, (double)0.0, (double)16.0, (double)8.0, (double)2.0);
            case ShiftEnum.WEST -> Block.createCuboidShape((double)14.0, (double)0.0, (double)0.0, (double)16.0, (double)8.0, (double)16.0);
            case ShiftEnum.EAST -> Block.createCuboidShape((double)0.0, (double)0.0, (double)0.0, (double)2.0, (double)8.0, (double)16.0);
            case ShiftEnum.UP -> Block.createCuboidShape((double)0.0, (double)14.0, (double)0.0, (double)8.0, (double)16.0, (double)16.0);
            case ShiftEnum.DOWN -> Block.createCuboidShape((double)0.0, (double)0.0, (double)0.0, (double)8.0, (double)2.0, (double)16.0);
        };
    }
}

