/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.ItemPlacementContext
 *  net.minecraft.BlockView
 *  net.minecraft.Block
 *  net.minecraft.BlockPos
 *  net.minecraft.Direction
 *  net.minecraft.VoxelShape
 *  net.minecraft.BlockState
 *  net.minecraft.state.StateManager.Builder
 *  net.minecraft.EnumProperty
 *  net.minecraft.Property
 *  net.minecraft.ShapeContext
 *  net.minecraft.block.AbstractBlock.Settings
 */
package kiko.cocricot.blocks;

import java.util.Objects;
import kiko.cocricot.blocks.enums.PositionEnum;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.world.BlockView;
import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.block.BlockState;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.EnumProperty;
import net.minecraft.state.property.Property;
import net.minecraft.block.ShapeContext;
import net.minecraft.block.AbstractBlock;

public class PositionTBBlock
extends Block {
    public static final EnumProperty<PositionEnum> POSITION = EnumProperty.of("position", PositionEnum.class);

    public PositionTBBlock(AbstractBlock.Settings settings) {
        super(settings);
        this.setDefaultState(this.getDefaultState().with(POSITION, (PositionEnum.BOTTOM)));
    }

    public VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
        PositionEnum position = (PositionEnum)(state.get(POSITION));
        if (Objects.requireNonNull(position) == PositionEnum.TOP) {
            return Block.createCuboidShape((double)0.0, (double)8.0, (double)0.0, (double)16.0, (double)16.0, (double)16.0);
        }
        return Block.createCuboidShape((double)0.0, (double)0.0, (double)0.0, (double)16.0, (double)8.0, (double)16.0);
    }

    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(new Property[]{POSITION});
    }

    public BlockState getPlacementState(ItemPlacementContext ctx) {
        BlockPos blockPos = ctx.getBlockPos();
        BlockState blockState2 = this.getDefaultState().with(POSITION, (PositionEnum.BOTTOM));
        Direction direction = ctx.getPlayerLookDirection();
        if (direction == Direction.UP || direction != Direction.DOWN && ctx.getHitPos().y - (double)blockPos.getY() > 0.5) {
            return blockState2.with(POSITION, (PositionEnum.TOP));
        }
        return blockState2;
    }
}

