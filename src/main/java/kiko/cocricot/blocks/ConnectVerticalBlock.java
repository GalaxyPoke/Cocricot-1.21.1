/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.ItemPlacementContext
 *  net.minecraft.BlockView
 *  net.minecraft.WorldAccess
 *  net.minecraft.World
 *  net.minecraft.Block
 *  net.minecraft.BlockPos
 *  net.minecraft.Direction
 *  net.minecraft.BlockState
 *  net.minecraft.state.StateManager.Builder
 *  net.minecraft.EnumProperty
 *  net.minecraft.Property
 *  net.minecraft.block.AbstractBlock.Settings
 */
package kiko.cocricot.blocks;

import java.util.Objects;
import kiko.cocricot.blocks.enums.VerticalEnum;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.world.BlockView;
import net.minecraft.world.WorldAccess;
import net.minecraft.world.World;
import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.block.BlockState;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.EnumProperty;
import net.minecraft.state.property.Property;
import net.minecraft.block.AbstractBlock;

public class ConnectVerticalBlock
extends Block {
    public static final EnumProperty<VerticalEnum> VERTICAL = EnumProperty.of("vertical", VerticalEnum.class);

    public ConnectVerticalBlock(AbstractBlock.Settings settings) {
        super(settings);
        this.setDefaultState(this.getDefaultState().with(VERTICAL, (VerticalEnum.SINGLE)));
    }

    public boolean isSideInvisible(BlockState state, BlockState stateFrom, Direction direction) {
        return stateFrom.isOf(this) || super.isSideInvisible(state, stateFrom, direction);
    }

    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(new Property[]{VERTICAL});
    }

    public BlockState getPlacementState(ItemPlacementContext ctx) {
        World world = ctx.getWorld();
        BlockPos blockpos = ctx.getBlockPos();
        BlockState blockState = super.getPlacementState(ctx);
        return this.updateVerticalConnection(Objects.requireNonNull(blockState), world, blockpos);
    }

    public BlockState getStateForNeighborUpdate(BlockState state, Direction direction, BlockState neighborState, WorldAccess world, BlockPos pos, BlockPos neighborPos) {
        if (direction == Direction.DOWN || direction == Direction.UP) {
            return this.updateVerticalConnection(state, world, pos);
        }
        return super.getStateForNeighborUpdate(state, direction, neighborState, world, pos, neighborPos);
    }

    private BlockState updateVerticalConnection(BlockState state, BlockView world, BlockPos pos) {
        boolean connectedAbove = this.canConnect(world.getBlockState(pos.up()), state.getBlock());
        boolean connectedBelow = this.canConnect(world.getBlockState(pos.down()), state.getBlock());
        state = connectedAbove && connectedBelow ? state.with(VERTICAL, (VerticalEnum.MIDDLE)) : (connectedBelow ? state.with(VERTICAL, (VerticalEnum.UPPER)) : (connectedAbove ? state.with(VERTICAL, (VerticalEnum.LOWER)) : state.with(VERTICAL, (VerticalEnum.SINGLE))));
        return state;
    }

    private boolean canConnect(BlockState neighborState, Block block) {
        return neighborState.getBlock() == block;
    }
}

