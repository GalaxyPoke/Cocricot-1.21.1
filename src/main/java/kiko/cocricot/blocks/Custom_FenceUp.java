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
 *  net.minecraft.BooleanProperty
 *  net.minecraft.Property
 *  net.minecraft.FenceBlock
 *  net.minecraft.block.AbstractBlock.Settings
 */
package kiko.cocricot.blocks;
import net.minecraft.state.property.Properties;

import kiko.cocricot.blocks.Custom_Fence;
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
import net.minecraft.block.FenceBlock;
import net.minecraft.block.AbstractBlock;

public class Custom_FenceUp
extends Custom_Fence {
    public static final BooleanProperty UP = BooleanProperty.of("up");

    public Custom_FenceUp(AbstractBlock.Settings settings) {
        super(settings);
        this.setDefaultState(((((this.getDefaultState().with(NORTH, Boolean.valueOf(false))).with(EAST, Boolean.valueOf(false))).with(SOUTH, Boolean.valueOf(false))).with(WEST, Boolean.valueOf(false))).with(UP, Boolean.valueOf(false)));
    }

    @Override
    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(new Property[]{NORTH, EAST, WEST, SOUTH, UP});
    }

    @Override
    public BlockState getPlacementState(ItemPlacementContext ctx) {
        World world = ctx.getWorld();
        BlockPos blockPos = ctx.getBlockPos();
        BlockState state = this.getDefaultState();
        for (Direction dir : Direction.values()) {
            boolean connect;
            BlockPos neighborPos = blockPos.offset(dir);
            BlockState neighborState = world.getBlockState(neighborPos);
            boolean bl = connect = neighborState.contains(Properties.WATERLOGGED) || neighborState.isSideSolidFullSquare(world, neighborPos, dir.getOpposite());
            if (dir == Direction.DOWN) {
                state = state.with(UP, Boolean.valueOf(connect));
                continue;
            }
            if (!dir.getAxis().isHorizontal()) continue;
            state = state.with(FACING_PROPERTIES.get(dir), Boolean.valueOf(connect));
        }
        return state;
    }

    @Override
    public BlockState getStateForNeighborUpdate(BlockState state, Direction direction, BlockState neighborState, WorldAccess world, BlockPos pos, BlockPos neighborPos) {
        boolean connect = neighborState.contains(Properties.WATERLOGGED) || neighborState.isSideSolidFullSquare(world, neighborPos, direction.getOpposite());
        return switch (direction) {
            case Direction.NORTH -> state.with(NORTH, Boolean.valueOf(connect));
            case Direction.WEST -> state.with(EAST, Boolean.valueOf(connect));
            case Direction.SOUTH -> state.with(SOUTH, Boolean.valueOf(connect));
            case Direction.EAST -> state.with(WEST, Boolean.valueOf(connect));
            case Direction.DOWN -> state.with(UP, Boolean.valueOf(connect));
            default -> state;
        };
    }
}

