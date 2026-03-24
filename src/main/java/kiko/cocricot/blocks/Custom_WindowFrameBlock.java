/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.ItemPlacementContext
 *  net.minecraft.BlockView
 *  net.minecraft.WorldAccess
 *  net.minecraft.Block
 *  net.minecraft.BlockPos
 *  net.minecraft.Direction
 *  net.minecraft.util.math.Direction.Axis
 *  net.minecraft.BlockMirror
 *  net.minecraft.BlockRotation
 *  net.minecraft.VoxelShapes
 *  net.minecraft.VoxelShape
 *  net.minecraft.BlockState
 *  net.minecraft.state.StateManager.Builder
 *  net.minecraft.Properties
 *  net.minecraft.DirectionProperty
 *  net.minecraft.EnumProperty
 *  net.minecraft.Property
 *  net.minecraft.StairShape
 *  net.minecraft.FluidState
 *  net.minecraft.ShapeContext
 *  net.minecraft.block.AbstractBlock.Settings
 */
package kiko.cocricot.blocks;

import kiko.cocricot.blocks.enums.PositionEnum;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.world.BlockView;
import net.minecraft.world.WorldAccess;
import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.BlockMirror;
import net.minecraft.util.BlockRotation;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.block.BlockState;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.Properties;
import net.minecraft.state.property.DirectionProperty;
import net.minecraft.state.property.EnumProperty;
import net.minecraft.state.property.Property;
import net.minecraft.block.enums.StairShape;
import net.minecraft.fluid.FluidState;
import net.minecraft.block.ShapeContext;
import net.minecraft.block.AbstractBlock;

public class Custom_WindowFrameBlock
extends Block {
    public static final DirectionProperty FACING = Properties.HORIZONTAL_FACING;
    public static final EnumProperty<PositionEnum> HALF = EnumProperty.of("half", PositionEnum.class);
    public static final EnumProperty<StairShape> SHAPE = Properties.STAIR_SHAPE;

    public Custom_WindowFrameBlock(AbstractBlock.Settings settings) {
        super(settings);
        this.setDefaultState(((this.getDefaultState().with(FACING, Direction.NORTH)).with(HALF, (PositionEnum.BOTTOM))).with(SHAPE, StairShape.STRAIGHT));
    }

    public boolean isSideInvisible(BlockState state, BlockState stateFrom, Direction direction) {
        return stateFrom.isOf(this) || super.isSideInvisible(state, stateFrom, direction);
    }

    public VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext ctx) {
        VoxelShape voxelShape = VoxelShapes.empty();
        switch ((StairShape)state.get(SHAPE)) {
            case STRAIGHT: 
            case OUTER_LEFT: 
            case OUTER_RIGHT: {
                switch (state.get(FACING)) {
                    case NORTH: {
                        voxelShape = switch ((PositionEnum)(state.get(HALF))) {
                            default -> throw new IncompatibleClassChangeError();
                            case PositionEnum.TOP -> Block.createCuboidShape((double)0.0, (double)8.0, (double)11.2, (double)16.0, (double)16.0, (double)16.0);
                            case PositionEnum.BOTTOM -> Block.createCuboidShape((double)0.0, (double)0.0, (double)11.2, (double)16.0, (double)8.0, (double)16.0);
                        };
                        break;
                    }
                    case SOUTH: {
                        voxelShape = switch ((PositionEnum)(state.get(HALF))) {
                            default -> throw new IncompatibleClassChangeError();
                            case PositionEnum.TOP -> Block.createCuboidShape((double)0.0, (double)8.0, (double)0.0, (double)16.0, (double)16.0, (double)4.8);
                            case PositionEnum.BOTTOM -> Block.createCuboidShape((double)0.0, (double)0.0, (double)0.0, (double)16.0, (double)8.0, (double)4.8);
                        };
                        break;
                    }
                    case EAST: {
                        voxelShape = switch ((PositionEnum)(state.get(HALF))) {
                            default -> throw new IncompatibleClassChangeError();
                            case PositionEnum.TOP -> Block.createCuboidShape((double)11.2, (double)8.0, (double)0.0, (double)16.0, (double)16.0, (double)16.0);
                            case PositionEnum.BOTTOM -> Block.createCuboidShape((double)11.2, (double)0.0, (double)0.0, (double)16.0, (double)8.0, (double)16.0);
                        };
                        break;
                    }
                    case WEST: {
                        voxelShape = switch ((PositionEnum)(state.get(HALF))) {
                            default -> throw new IncompatibleClassChangeError();
                            case PositionEnum.TOP -> Block.createCuboidShape((double)0.0, (double)8.0, (double)0.0, (double)4.8, (double)16.0, (double)16.0);
                            case PositionEnum.BOTTOM -> Block.createCuboidShape((double)0.0, (double)0.0, (double)0.0, (double)4.8, (double)8.0, (double)16.0);
                        };
                    }
                }
                break;
            }
            case INNER_RIGHT: 
            case INNER_LEFT: {
                if (state.get(SHAPE) == StairShape.INNER_RIGHT && state.get(FACING) == Direction.EAST || state.get(SHAPE) == StairShape.INNER_LEFT && state.get(FACING) == Direction.NORTH) {
                    voxelShape = switch ((PositionEnum)(state.get(HALF))) {
                        default -> throw new IncompatibleClassChangeError();
                        case PositionEnum.TOP -> Block.createCuboidShape((double)11.2, (double)8.0, (double)11.2, (double)16.0, (double)16.0, (double)16.0);
                        case PositionEnum.BOTTOM -> Block.createCuboidShape((double)11.2, (double)0.0, (double)11.2, (double)16.0, (double)8.0, (double)16.0);
                    };
                    break;
                }
                if (state.get(SHAPE) == StairShape.INNER_RIGHT && state.get(FACING) == Direction.NORTH || state.get(SHAPE) == StairShape.INNER_LEFT && state.get(FACING) == Direction.WEST) {
                    voxelShape = switch ((PositionEnum)(state.get(HALF))) {
                        default -> throw new IncompatibleClassChangeError();
                        case PositionEnum.TOP -> Block.createCuboidShape((double)0.0, (double)8.0, (double)11.2, (double)4.8, (double)16.0, (double)16.0);
                        case PositionEnum.BOTTOM -> Block.createCuboidShape((double)0.0, (double)0.0, (double)11.2, (double)4.8, (double)8.0, (double)16.0);
                    };
                    break;
                }
                if (state.get(SHAPE) == StairShape.INNER_RIGHT && state.get(FACING) == Direction.WEST || state.get(SHAPE) == StairShape.INNER_LEFT && state.get(FACING) == Direction.SOUTH) {
                    voxelShape = switch ((PositionEnum)(state.get(HALF))) {
                        default -> throw new IncompatibleClassChangeError();
                        case PositionEnum.TOP -> Block.createCuboidShape((double)0.0, (double)8.0, (double)0.0, (double)4.8, (double)16.0, (double)4.8);
                        case PositionEnum.BOTTOM -> Block.createCuboidShape((double)0.0, (double)0.0, (double)0.0, (double)4.8, (double)8.0, (double)4.8);
                    };
                    break;
                }
                if ((state.get(SHAPE) != StairShape.INNER_RIGHT || state.get(FACING) != Direction.SOUTH) && (state.get(SHAPE) != StairShape.INNER_LEFT || state.get(FACING) != Direction.EAST)) break;
                voxelShape = switch ((PositionEnum)(state.get(HALF))) {
                    default -> throw new IncompatibleClassChangeError();
                    case PositionEnum.TOP -> Block.createCuboidShape((double)11.2, (double)8.0, (double)0.0, (double)16.0, (double)16.0, (double)4.8);
                    case PositionEnum.BOTTOM -> Block.createCuboidShape((double)11.2, (double)0.0, (double)0.0, (double)16.0, (double)8.0, (double)4.8);
                };
            }
        }
        return voxelShape;
    }

    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(new Property[]{FACING, HALF, SHAPE});
    }

    public BlockState getPlacementState(ItemPlacementContext ctx) {
        Direction direction = ctx.getPlayerLookDirection();
        BlockPos blockPos = ctx.getBlockPos();
        FluidState fluidState = ctx.getWorld().getFluidState(blockPos);
        BlockState blockState = (this.getDefaultState().with(FACING, ctx.getHorizontalPlayerFacing().getOpposite())).with(HALF, ((!(direction == Direction.UP || direction != Direction.DOWN && ctx.getHitPos().y - (double)blockPos.getY() > 0.5) ? PositionEnum.BOTTOM : PositionEnum.TOP)));
        return blockState.with(SHAPE, Custom_WindowFrameBlock.getStairShape(blockState, ctx.getWorld(), blockPos));
    }

    public BlockState getStateForNeighborUpdate(BlockState state, Direction direction, BlockState neighborState, WorldAccess world, BlockPos pos, BlockPos neighborPos) {
        return direction.getAxis().isHorizontal() ? state.with(SHAPE, Custom_WindowFrameBlock.getStairShape(state, world, pos)) : super.getStateForNeighborUpdate(state, direction, neighborState, world, pos, neighborPos);
    }

    private static StairShape getStairShape(BlockState state, BlockView world, BlockPos pos) {
        Direction direction3;
        Direction direction2;
        Direction direction = state.get(FACING);
        BlockState blockState = world.getBlockState(pos.offset(direction));
        if (Custom_WindowFrameBlock.isSameClass(blockState) && state.get(HALF) == blockState.get(HALF) && (direction2 = blockState.get(FACING)).getAxis() != (state.get(FACING)).getAxis() && Custom_WindowFrameBlock.isDifferentOrientation(state, world, pos, direction2.getOpposite())) {
            if (direction2 == direction.rotateYCounterclockwise()) {
                return StairShape.OUTER_LEFT;
            }
            return StairShape.OUTER_RIGHT;
        }
        BlockState blockState2 = world.getBlockState(pos.offset(direction.getOpposite()));
        if (Custom_WindowFrameBlock.isSameClass(blockState2) && state.get(HALF) == blockState2.get(HALF) && (direction3 = blockState2.get(FACING)).getAxis() != (state.get(FACING)).getAxis() && Custom_WindowFrameBlock.isDifferentOrientation(state, world, pos, direction3)) {
            if (direction3 == direction.rotateYCounterclockwise()) {
                return StairShape.INNER_LEFT;
            }
            return StairShape.INNER_RIGHT;
        }
        return StairShape.STRAIGHT;
    }

    private static boolean isDifferentOrientation(BlockState state, BlockView world, BlockPos pos, Direction dir) {
        BlockState blockState = world.getBlockState(pos.offset(dir));
        return !Custom_WindowFrameBlock.isSameClass(blockState) || blockState.get(FACING) != state.get(FACING) || blockState.get(HALF) != state.get(HALF);
    }

    private static boolean isSameClass(BlockState state) {
        return state.getBlock() instanceof Custom_WindowFrameBlock;
    }

    public BlockState rotate(BlockState state, BlockRotation rotation) {
        return state.with(FACING, rotation.rotate(state.get(FACING)));
    }

    public BlockState mirror(BlockState state, BlockMirror mirror) {
        Direction direction = state.get(FACING);
        StairShape stairShape = (StairShape)state.get(SHAPE);
        switch (mirror) {
            case FRONT_BACK: {
                if (direction.getAxis() != Direction.Axis.Z) break;
                switch (stairShape) {
                    case OUTER_LEFT: {
                        return state.rotate(BlockRotation.CLOCKWISE_180).with(SHAPE, StairShape.OUTER_RIGHT);
                    }
                    case OUTER_RIGHT: {
                        return state.rotate(BlockRotation.CLOCKWISE_180).with(SHAPE, StairShape.OUTER_LEFT);
                    }
                    case INNER_LEFT: {
                        return state.rotate(BlockRotation.CLOCKWISE_180).with(SHAPE, StairShape.INNER_RIGHT);
                    }
                    case INNER_RIGHT: {
                        return state.rotate(BlockRotation.CLOCKWISE_180).with(SHAPE, StairShape.INNER_LEFT);
                    }
                }
                return state.rotate(BlockRotation.CLOCKWISE_180);
            }
            case LEFT_RIGHT: {
                if (direction.getAxis() != Direction.Axis.X) break;
                switch (stairShape) {
                    case OUTER_LEFT: {
                        return state.rotate(BlockRotation.CLOCKWISE_180).with(SHAPE, StairShape.OUTER_LEFT);
                    }
                    case OUTER_RIGHT: {
                        return state.rotate(BlockRotation.CLOCKWISE_180).with(SHAPE, StairShape.OUTER_RIGHT);
                    }
                    case INNER_LEFT: {
                        return state.rotate(BlockRotation.CLOCKWISE_180).with(SHAPE, StairShape.INNER_RIGHT);
                    }
                    case INNER_RIGHT: {
                        return state.rotate(BlockRotation.CLOCKWISE_180).with(SHAPE, StairShape.INNER_LEFT);
                    }
                    case STRAIGHT: {
                        return state.rotate(BlockRotation.CLOCKWISE_180);
                    }
                }
            }
        }
        return super.mirror(state, mirror);
    }
}

