/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.ActionResult
 *  net.minecraft.PlayerEntity
 *  net.minecraft.World
 *  net.minecraft.BlockPos
 *  net.minecraft.BlockState
 *  net.minecraft.BooleanProperty
 *  net.minecraft.Property
 *  net.minecraft.SoundEvents
 *  net.minecraft.SoundCategory
 */
package kiko.cocricot.blocks.util;

import net.minecraft.util.ActionResult;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.BlockState;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.state.property.Property;
import net.minecraft.sound.SoundEvents;
import net.minecraft.sound.SoundCategory;

public class HelperUtil {
    public static ActionResult toggleProperty(BlockState state, World world, BlockPos pos, PlayerEntity player, BooleanProperty property) {
        if (!world.isClient) {
            boolean isCurrentlyOn = state.get(property);
            BlockState newState = state.with(property, Boolean.valueOf(!isCurrentlyOn));
            world.setBlockState(pos, newState, 3);
            float pitch = isCurrentlyOn ? 0.5f : 0.6f;
            world.playSound(null, pos, SoundEvents.BLOCK_LEVER_CLICK, SoundCategory.BLOCKS, 0.3f, pitch);
            return ActionResult.SUCCESS;
        }
        return ActionResult.PASS;
    }
}

