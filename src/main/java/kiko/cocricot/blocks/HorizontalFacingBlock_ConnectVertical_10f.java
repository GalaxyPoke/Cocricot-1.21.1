/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.BlockView
 *  net.minecraft.BlockPos
 *  net.minecraft.BlockState
 *  net.minecraft.block.AbstractBlock.Settings
 */
package kiko.cocricot.blocks;

import kiko.cocricot.blocks.HorizontalFacingBlock_ConnectVertical;
import net.minecraft.world.BlockView;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.BlockState;
import net.minecraft.block.AbstractBlock;

public class HorizontalFacingBlock_ConnectVertical_10f
extends HorizontalFacingBlock_ConnectVertical {
    public HorizontalFacingBlock_ConnectVertical_10f(AbstractBlock.Settings settings) {
        super(settings);
    }

    public float getAmbientOcclusionLightLevel(BlockState state, BlockView world, BlockPos pos) {
        return 1.0f;
    }
}

