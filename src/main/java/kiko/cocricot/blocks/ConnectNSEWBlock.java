/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.NavigationType
 *  net.minecraft.ImmutableMap
 *  net.minecraft.ItemPlacementContext
 *  net.minecraft.BlockView
 *  net.minecraft.WorldAccess
 *  net.minecraft.World
 *  net.minecraft.Block
 *  net.minecraft.BlockPos
 *  net.minecraft.Direction
 *  net.minecraft.util.math.Direction.Type
 *  net.minecraft.BlockMirror
 *  net.minecraft.ConnectingBlock
 *  net.minecraft.BlockRotation
 *  net.minecraft.BlockState
 *  net.minecraft.state.StateManager.Builder
 *  net.minecraft.BooleanProperty
 *  net.minecraft.Property
 *  net.minecraft.block.AbstractBlock.Settings
 */
package kiko.cocricot.blocks;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.entity.ai.pathing.NavigationType;
import com.google.common.collect.ImmutableMap;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.world.BlockView;
import net.minecraft.world.WorldAccess;
import net.minecraft.world.World;
import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.BlockMirror;
import net.minecraft.block.ConnectingBlock;
import net.minecraft.util.BlockRotation;
import net.minecraft.block.BlockState;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.state.property.Property;
import net.minecraft.block.AbstractBlock;

public class ConnectNSEWBlock
extends Block {
    public static final BooleanProperty NORTH = BooleanProperty.of("north");
    public static final BooleanProperty EAST = BooleanProperty.of("east");
    public static final BooleanProperty SOUTH = BooleanProperty.of("south");
    public static final BooleanProperty WEST = BooleanProperty.of("west");
    protected static final Map<Direction, BooleanProperty> FACING_PROPERTIES = (Map)ConnectingBlock.FACING_PROPERTIES.entrySet().stream().filter(entry -> (entry.getKey()).getAxis().isHorizontal()).collect(java.util.stream.Collectors.toMap(java.util.Map.Entry::getKey, java.util.Map.Entry::getValue));

    public ConnectNSEWBlock(AbstractBlock.Settings settings) {
        super(settings);
        this.setDefaultState((((this.getDefaultState().with(NORTH, Boolean.valueOf(false))).with(EAST, Boolean.valueOf(false))).with(SOUTH, Boolean.valueOf(false))).with(WEST, Boolean.valueOf(false)));
    }

    public boolean isSideInvisible(BlockState state, BlockState stateFrom, Direction direction) {
        return stateFrom.isOf(this) || super.isSideInvisible(state, stateFrom, direction);
    }

    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(new Property[]{NORTH, EAST, WEST, SOUTH});
    }

    public BlockState getPlacementState(ItemPlacementContext ctx) {
        World world = ctx.getWorld();
        BlockPos blockPos = ctx.getBlockPos();
        HashMap<Direction, BlockState> surroundingStates = new HashMap<Direction, BlockState>();
        for (Direction dir : Direction.Type.HORIZONTAL) {
            BlockPos neighborPos = blockPos.offset(dir);
            surroundingStates.put(dir, world.getBlockState(neighborPos));
        }
        BlockState resultState = super.getPlacementState(ctx);
        for (Map.Entry<Direction, BlockState> entry : surroundingStates.entrySet()) {
            Direction dir = (Direction) entry.getKey();
            BlockState neighborState = (BlockState) entry.getValue();
            resultState = resultState.with(FACING_PROPERTIES.get(dir), Boolean.valueOf(this.canConnect(neighborState, neighborState.isSideSolidFullSquare(world, blockPos.offset(dir), dir.getOpposite()), dir.getOpposite())));
        }
        return resultState;
    }

    public BlockState getStateForNeighborUpdate(BlockState state, Direction direction, BlockState neighborState, WorldAccess world, BlockPos pos, BlockPos neighborPos) {
        if (direction.getAxis().isHorizontal()) {
            return state.with(FACING_PROPERTIES.get(direction), Boolean.valueOf(this.canConnect(neighborState, neighborState.isSideSolidFullSquare(world, neighborPos, direction.getOpposite()), direction.getOpposite())));
        }
        return super.getStateForNeighborUpdate(state, direction, neighborState, world, pos, neighborPos);
    }

    public boolean canConnect(BlockState state, boolean neighborIsFullSquare, Direction dir) {
        return state.getBlock().getClass().equals(((this)).getClass());
    }

    public boolean canPathfindThrough(BlockState state, BlockView world, BlockPos pos, NavigationType type) {
        return false;
    }

    public BlockState rotate(BlockState state, BlockRotation rotation) {
        switch (rotation) {
            case CLOCKWISE_180: {
                return (((state.with(NORTH, (state.get(SOUTH)))).with(EAST, (state.get(WEST)))).with(SOUTH, (state.get(NORTH)))).with(WEST, (state.get(EAST)));
            }
            case CLOCKWISE_90: {
                return (((state.with(NORTH, (state.get(EAST)))).with(EAST, (state.get(SOUTH)))).with(SOUTH, (state.get(WEST)))).with(WEST, (state.get(NORTH)));
            }
            case COUNTERCLOCKWISE_90: {
                return (((state.with(NORTH, (state.get(WEST)))).with(EAST, (state.get(NORTH)))).with(SOUTH, (state.get(EAST)))).with(WEST, (state.get(SOUTH)));
            }
        }
        return state;
    }

    public BlockState mirror(BlockState state, BlockMirror mirror) {
        switch (mirror) {
            case FRONT_BACK: {
                return (state.with(NORTH, (state.get(SOUTH)))).with(SOUTH, (state.get(NORTH)));
            }
            case LEFT_RIGHT: {
                return (state.with(EAST, (state.get(WEST)))).with(WEST, (state.get(EAST)));
            }
        }
        return super.mirror(state, mirror);
    }
}

