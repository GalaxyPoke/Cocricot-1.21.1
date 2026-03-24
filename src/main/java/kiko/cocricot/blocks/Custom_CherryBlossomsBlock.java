/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.BlockView
 *  net.minecraft.World
 *  net.minecraft.BlockPos
 *  net.minecraft.Direction
 *  net.minecraft.ParticleTypes
 *  net.minecraft.SimpleParticleType
 *  net.minecraft.VoxelShape
 *  net.minecraft.BlockState
 *  net.minecraft.block.AbstractBlock.Settings
 *  net.minecraft.Random
 *  net.minecraft.AbstractFireBlock
 */
package kiko.cocricot.blocks;

import kiko.cocricot.blocks.ConnectNSEWBlock_08f;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.particle.SimpleParticleType;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.block.BlockState;
import net.minecraft.block.AbstractBlock;
import net.minecraft.util.math.random.Random;
import net.minecraft.block.AbstractFireBlock;

public class Custom_CherryBlossomsBlock
extends ConnectNSEWBlock_08f {
    public Custom_CherryBlossomsBlock(AbstractBlock.Settings settings) {
        super(settings);
    }

    public void randomDisplayTick(BlockState state, World world, BlockPos pos, Random random) {
        super.randomDisplayTick(state, world, pos, random);
        if (random.nextInt(10) != 0) {
            return;
        }
        BlockPos blockPos = pos.down();
        BlockState blockState = world.getBlockState(blockPos);
        if (blockState.isSolidBlock(world, blockPos)) {
            return;
        }
        double d = (double)pos.getX() + random.nextDouble();
        double e = (double)pos.getY() - 0.05;
        double f = (double)pos.getZ() + random.nextDouble();
        world.addParticle(ParticleTypes.FALLING_NECTAR, d, e, f, 0.0, 0.0, 0.0);
    }
}

