/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.NavigationType
 *  net.minecraft.ItemPlacementContext
 *  net.minecraft.BlockView
 *  net.minecraft.Block
 *  net.minecraft.BlockPos
 *  net.minecraft.Direction
 *  net.minecraft.BlockMirror
 *  net.minecraft.BlockRotation
 *  net.minecraft.VoxelShape
 *  net.minecraft.BlockState
 *  net.minecraft.state.StateManager.Builder
 *  net.minecraft.EnumProperty
 *  net.minecraft.Property
 *  net.minecraft.ShapeContext
 *  net.minecraft.block.AbstractBlock.Settings
 */
package kiko.cocricot.blocks;

import kiko.cocricot.blocks.enums.DDirectionEnum;
import kiko.cocricot.blocks.util.ShapeUtil;
import net.minecraft.entity.ai.pathing.NavigationType;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.world.BlockView;
import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.BlockMirror;
import net.minecraft.util.BlockRotation;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.block.BlockState;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.EnumProperty;
import net.minecraft.state.property.Property;
import net.minecraft.block.ShapeContext;
import net.minecraft.block.AbstractBlock;

public class FacingBlockDDirection_ShapeVSlab
extends Block {
    public static final EnumProperty<DDirectionEnum> FACING = EnumProperty.of("facing", DDirectionEnum.class);

    public FacingBlockDDirection_ShapeVSlab(AbstractBlock.Settings settings) {
        super(settings);
        this.setDefaultState(this.getDefaultState().with(FACING, (DDirectionEnum.NORTH)));
    }

    public VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext ctx) {
        DDirectionEnum direction = (DDirectionEnum)(state.get(FACING));
        return switch (direction) {
            default -> ShapeUtil.SHAPE_VSLAB_NORTH;
            case DDirectionEnum.SOUTH -> ShapeUtil.SHAPE_VSLAB_SOUTH;
            case DDirectionEnum.WEST -> ShapeUtil.SHAPE_VSLAB_WEST;
            case DDirectionEnum.EAST -> ShapeUtil.SHAPE_VSLAB_EAST;
            case DDirectionEnum.UP_NORTH, DDirectionEnum.UP_SOUTH, DDirectionEnum.UP_WEST, DDirectionEnum.UP_EAST -> ShapeUtil.SHAPE_HALFBOTTOM;
        };
    }

    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(new Property[]{FACING});
    }

    public BlockState getPlacementState(ItemPlacementContext ctx) {
        Direction clickedFace = ctx.getPlayerLookDirection();
        Direction playerFacing = ctx.getHorizontalPlayerFacing();
        if (clickedFace == Direction.DOWN || clickedFace == Direction.UP) {
            return switch (playerFacing) {
                case Direction.WEST -> this.getDefaultState().with(FACING, (DDirectionEnum.UP_EAST));
                case Direction.SOUTH -> this.getDefaultState().with(FACING, (DDirectionEnum.UP_SOUTH));
                case Direction.EAST -> this.getDefaultState().with(FACING, (DDirectionEnum.UP_WEST));
                default -> this.getDefaultState().with(FACING, (DDirectionEnum.UP_NORTH));
            };
        }
        return this.getDefaultState().with(FACING, (DDirectionEnum.valueOf(clickedFace.name())));
    }

    public BlockState rotate(BlockState state, BlockRotation rotation) {
        DDirectionEnum facing = (DDirectionEnum)(state.get(FACING));
        return switch (facing) {
            case DDirectionEnum.UP_NORTH -> {
                switch (rotation) {
                    case COUNTERCLOCKWISE_90: {
                        yield state.with(FACING, (DDirectionEnum.UP_EAST));
                    }
                    case CLOCKWISE_180: {
                        yield state.with(FACING, (DDirectionEnum.UP_SOUTH));
                    }
                    case CLOCKWISE_90: {
                        yield state.with(FACING, (DDirectionEnum.UP_WEST));
                    }
                }
                yield state;
            }
            case DDirectionEnum.UP_EAST -> {
                switch (rotation) {
                    case COUNTERCLOCKWISE_90: {
                        yield state.with(FACING, (DDirectionEnum.UP_SOUTH));
                    }
                    case CLOCKWISE_180: {
                        yield state.with(FACING, (DDirectionEnum.UP_WEST));
                    }
                    case CLOCKWISE_90: {
                        yield state.with(FACING, (DDirectionEnum.UP_NORTH));
                    }
                }
                yield state;
            }
            case DDirectionEnum.UP_SOUTH -> {
                switch (rotation) {
                    case COUNTERCLOCKWISE_90: {
                        yield state.with(FACING, (DDirectionEnum.UP_WEST));
                    }
                    case CLOCKWISE_180: {
                        yield state.with(FACING, (DDirectionEnum.UP_NORTH));
                    }
                    case CLOCKWISE_90: {
                        yield state.with(FACING, (DDirectionEnum.UP_EAST));
                    }
                }
                yield state;
            }
            case DDirectionEnum.UP_WEST -> {
                switch (rotation) {
                    case COUNTERCLOCKWISE_90: {
                        yield state.with(FACING, (DDirectionEnum.UP_NORTH));
                    }
                    case CLOCKWISE_180: {
                        yield state.with(FACING, (DDirectionEnum.UP_EAST));
                    }
                    case CLOCKWISE_90: {
                        yield state.with(FACING, (DDirectionEnum.UP_SOUTH));
                    }
                }
                yield state;
            }
            case DDirectionEnum.NORTH -> {
                switch (rotation) {
                    case COUNTERCLOCKWISE_90: {
                        yield state.with(FACING, (DDirectionEnum.EAST));
                    }
                    case CLOCKWISE_180: {
                        yield state.with(FACING, (DDirectionEnum.SOUTH));
                    }
                    case CLOCKWISE_90: {
                        yield state.with(FACING, (DDirectionEnum.WEST));
                    }
                }
                yield state;
            }
            case DDirectionEnum.EAST -> {
                switch (rotation) {
                    case COUNTERCLOCKWISE_90: {
                        yield state.with(FACING, (DDirectionEnum.SOUTH));
                    }
                    case CLOCKWISE_180: {
                        yield state.with(FACING, (DDirectionEnum.WEST));
                    }
                    case CLOCKWISE_90: {
                        yield state.with(FACING, (DDirectionEnum.NORTH));
                    }
                }
                yield state;
            }
            case DDirectionEnum.SOUTH -> {
                switch (rotation) {
                    case COUNTERCLOCKWISE_90: {
                        yield state.with(FACING, (DDirectionEnum.WEST));
                    }
                    case CLOCKWISE_180: {
                        yield state.with(FACING, (DDirectionEnum.NORTH));
                    }
                    case CLOCKWISE_90: {
                        yield state.with(FACING, (DDirectionEnum.EAST));
                    }
                }
                yield state;
            }
            case DDirectionEnum.WEST -> {
                switch (rotation) {
                    case COUNTERCLOCKWISE_90: {
                        yield state.with(FACING, (DDirectionEnum.NORTH));
                    }
                    case CLOCKWISE_180: {
                        yield state.with(FACING, (DDirectionEnum.EAST));
                    }
                    case CLOCKWISE_90: {
                        yield state.with(FACING, (DDirectionEnum.SOUTH));
                    }
                }
                yield state;
            }
            default -> state;
        };
    }

    public BlockState mirror(BlockState state, BlockMirror mirror) {
        DDirectionEnum facing = (DDirectionEnum)(state.get(FACING));
        return state.with(FACING, (facing.getOpposite()));
    }

    public boolean canPathfindThrough(BlockState state, BlockView world, BlockPos pos, NavigationType type) {
        return false;
    }
}

