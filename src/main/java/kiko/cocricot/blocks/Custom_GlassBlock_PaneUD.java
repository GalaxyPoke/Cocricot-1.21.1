/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 *  net.minecraft.ImmutableMap
 *  net.minecraft.ItemPlacementContext
 *  net.minecraft.BlockView
 *  net.minecraft.WorldAccess
 *  net.minecraft.World
 *  net.minecraft.Block
 *  net.minecraft.BlockPos
 *  net.minecraft.Direction
 *  net.minecraft.BlockState
 *  net.minecraft.state.StateManager.Builder
 *  net.minecraft.BooleanProperty
 *  net.minecraft.Property
 *  net.minecraft.block.AbstractBlock.Settings
 */
package kiko.cocricot.blocks;

import com.google.common.collect.Maps;
import java.util.Map;
import kiko.cocricot.blocks.Custom_GlassBlock_Pane;
import com.google.common.collect.ImmutableMap;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.world.BlockView;
import net.minecraft.world.WorldAccess;
import net.minecraft.world.World;
import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.block.BlockState;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.state.property.Property;
import net.minecraft.block.AbstractBlock;

public class Custom_GlassBlock_PaneUD
extends Custom_GlassBlock_Pane {
    public static final BooleanProperty UP = BooleanProperty.of("up");
    public static final BooleanProperty DOWN = BooleanProperty.of("down");
    protected static final Map<Direction, BooleanProperty> FACING_PROPERTIES;
    static {
        java.util.EnumMap<Direction, BooleanProperty> map = new java.util.EnumMap<>(Direction.class);
        map.put(Direction.NORTH, NORTH);
        map.put(Direction.WEST, EAST);
        map.put(Direction.SOUTH, SOUTH);
        map.put(Direction.EAST, WEST);
        map.put(Direction.DOWN, UP);
        map.put(Direction.UP, DOWN);
        FACING_PROPERTIES = java.util.Collections.unmodifiableMap(map);
    }

    public Custom_GlassBlock_PaneUD(AbstractBlock.Settings settings) {
        super(settings);
        this.setDefaultState((((((this.getDefaultState().with(NORTH, Boolean.valueOf(false))).with(EAST, Boolean.valueOf(false))).with(SOUTH, Boolean.valueOf(false))).with(WEST, Boolean.valueOf(false))).with(UP, Boolean.valueOf(false))).with(DOWN, Boolean.valueOf(false)));
    }

    @Override
    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(new Property[]{NORTH, EAST, WEST, SOUTH, UP, DOWN});
    }

    @Override
    public BlockState getPlacementState(ItemPlacementContext ctx) {
        World world = ctx.getWorld();
        BlockPos pos = ctx.getBlockPos();
        BlockState state = super.getPlacementState(ctx);
        for (Direction direction : Direction.values()) {
            BlockPos neighborPos = pos.offset(direction);
            BlockState neighborState = world.getBlockState(neighborPos);
            if (direction.getAxis().isHorizontal()) {
                state = state.with(FACING_PROPERTIES.get(direction), Boolean.valueOf(this.connectsTo(neighborState, neighborState.isSideSolidFullSquare(world, neighborPos, direction.getOpposite()))));
                continue;
            }
            if (direction != Direction.DOWN && direction != Direction.UP) continue;
            state = state.with(FACING_PROPERTIES.get(direction), Boolean.valueOf(neighborState.isOf(this)));
        }
        return state;
    }

    @Override
    public BlockState getStateForNeighborUpdate(BlockState state, Direction direction, BlockState neighborState, WorldAccess world, BlockPos pos, BlockPos neighborPos) {
        if (direction.getAxis().isHorizontal()) {
            return state.with(FACING_PROPERTIES.get(direction), Boolean.valueOf(this.connectsTo(neighborState, neighborState.isSideSolidFullSquare(world, neighborPos, direction.getOpposite()))));
        }
        if (direction == Direction.DOWN || direction == Direction.UP) {
            return state.with(FACING_PROPERTIES.get(direction), Boolean.valueOf(neighborState.isOf(this)));
        }
        return super.getStateForNeighborUpdate(state, direction, neighborState, world, pos, neighborPos);
    }
}

