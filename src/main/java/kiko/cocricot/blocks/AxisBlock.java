/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.ItemPlacementContext
 *  net.minecraft.Block
 *  net.minecraft.util.math.Direction.Axis
 *  net.minecraft.StairsBlock
 *  net.minecraft.BlockRotation
 *  net.minecraft.BlockState
 *  net.minecraft.state.StateManager.Builder
 *  net.minecraft.Properties
 *  net.minecraft.EnumProperty
 *  net.minecraft.Property
 *  net.minecraft.block.AbstractBlock.Settings
 */
package kiko.cocricot.blocks;

import net.minecraft.item.ItemPlacementContext;
import net.minecraft.block.Block;
import net.minecraft.util.math.Direction;
import net.minecraft.block.StairsBlock;
import net.minecraft.util.BlockRotation;
import net.minecraft.block.BlockState;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.Properties;
import net.minecraft.state.property.EnumProperty;
import net.minecraft.state.property.Property;
import net.minecraft.block.AbstractBlock;

public class AxisBlock
extends Block {
    public static final EnumProperty<Direction.Axis> AXIS = Properties.AXIS;

    public AxisBlock(AbstractBlock.Settings settings) {
        super(settings);
        this.setDefaultState(this.getDefaultState().with(AXIS, Direction.Axis.Y));
    }

    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(new Property[]{AXIS});
    }

    public BlockState rotate(BlockState state, BlockRotation rotation) {
        return state.with(AxisBlock.AXIS, rotation.rotate(Direction.NORTH).getAxis());
    }

    public static BlockState changeRotation(BlockState state, BlockRotation rotation) {
        switch (rotation) {
            case CLOCKWISE_90: 
            case COUNTERCLOCKWISE_90: {
                switch ((Direction.Axis)state.get(AXIS)) {
                    case X: {
                        return state.with(AXIS, Direction.Axis.Z);
                    }
                    case Z: {
                        return state.with(AXIS, Direction.Axis.X);
                    }
                }
                return state;
            }
        }
        return state;
    }

    public BlockState getPlacementState(ItemPlacementContext ctx) {
        return this.getDefaultState().with(AXIS, ctx.getPlayerLookDirection().getAxis());
    }
}

