/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.BlockView
 *  net.minecraft.BlockPos
 *  net.minecraft.VoxelShape
 *  net.minecraft.BlockState
 *  net.minecraft.ShapeContext
 *  net.minecraft.block.AbstractBlock.Settings
 */
package kiko.cocricot.blocks;

import kiko.cocricot.blocks.ConnectHorizontalBlock;
import net.minecraft.world.BlockView;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.block.BlockState;
import net.minecraft.block.ShapeContext;
import net.minecraft.block.AbstractBlock;

public class Custom_Sofa_ConnectHorizontal
extends ConnectHorizontalBlock {
    public Custom_Sofa_ConnectHorizontal(AbstractBlock.Settings settings) {
        super(settings);
    }

    public VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext ctx) {
        return Custom_Sofa_ConnectHorizontal.createCuboidShape((double)0.0, (double)0.0, (double)0.0, (double)16.0, (double)9.0, (double)16.0);
    }
}

