/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.Block
 *  net.minecraft.VoxelShape
 */
package kiko.cocricot.blocks.util;

import net.minecraft.block.Block;
import net.minecraft.util.shape.VoxelShape;

public class ShapeUtil {
    public static final VoxelShape SHAPE_SMALL = Block.createCuboidShape((double)3.0, (double)0.0, (double)3.0, (double)13.0, (double)8.0, (double)13.0);
    public static final VoxelShape SHAPE_SLIM = Block.createCuboidShape((double)1.0, (double)0.0, (double)1.0, (double)15.0, (double)16.0, (double)15.0);
    public static final VoxelShape SHAPE_CARPET = Block.createCuboidShape((double)0.0, (double)0.0, (double)0.0, (double)16.0, (double)2.0, (double)16.0);
    public static final VoxelShape SHAPE_HALFTOP = Block.createCuboidShape((double)0.0, (double)8.0, (double)0.0, (double)16.0, (double)16.0, (double)16.0);
    public static final VoxelShape SHAPE_HALFBOTTOM = Block.createCuboidShape((double)0.0, (double)0.0, (double)0.0, (double)16.0, (double)8.0, (double)16.0);
    public static final VoxelShape SHAPE_VSLAB_NORTH = Block.createCuboidShape((double)0.0, (double)0.0, (double)8.0, (double)16.0, (double)16.0, (double)16.0);
    public static final VoxelShape SHAPE_VSLAB_SOUTH = Block.createCuboidShape((double)0.0, (double)0.0, (double)0.0, (double)16.0, (double)16.0, (double)8.0);
    public static final VoxelShape SHAPE_VSLAB_WEST = Block.createCuboidShape((double)8.0, (double)0.0, (double)0.0, (double)16.0, (double)16.0, (double)16.0);
    public static final VoxelShape SHAPE_VSLAB_EAST = Block.createCuboidShape((double)0.0, (double)0.0, (double)0.0, (double)8.0, (double)16.0, (double)16.0);
}

