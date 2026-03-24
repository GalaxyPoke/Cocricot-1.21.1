/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.Direction
 *  net.minecraft.BlockState
 *  net.minecraft.block.AbstractBlock.Settings
 */
package kiko.cocricot.blocks;

import kiko.cocricot.blocks.Custom_Fence;
import net.minecraft.util.math.Direction;
import net.minecraft.block.BlockState;
import net.minecraft.block.AbstractBlock;

public class Custom_Fence_ConnectSameBlock
extends Custom_Fence {
    public Custom_Fence_ConnectSameBlock(AbstractBlock.Settings settings) {
        super(settings);
    }

    @Override
    public boolean canConnect(BlockState state, boolean neighborIsFullSquare, Direction dir) {
        return state.getBlock().getClass().equals(((this)).getClass());
    }
}

