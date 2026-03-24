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
 *  net.minecraft.BlockState
 *  net.minecraft.state.StateManager.Builder
 *  net.minecraft.EnumProperty
 *  net.minecraft.Property
 *  net.minecraft.block.AbstractBlock.Settings
 */
package kiko.cocricot.blocks;

import kiko.cocricot.blocks.enums.UDDirectionEnum;
import net.minecraft.entity.ai.pathing.NavigationType;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.world.BlockView;
import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.BlockMirror;
import net.minecraft.util.BlockRotation;
import net.minecraft.block.BlockState;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.EnumProperty;
import net.minecraft.state.property.Property;
import net.minecraft.block.AbstractBlock;

public class FacingBlockUDDirection_10f
extends Block {
    public static final EnumProperty<UDDirectionEnum> FACING = EnumProperty.of("facing", UDDirectionEnum.class);

    public FacingBlockUDDirection_10f(AbstractBlock.Settings settings) {
        super(settings);
        this.setDefaultState(this.getDefaultState().with(FACING, (UDDirectionEnum.NORTH)));
    }

    public float getAmbientOcclusionLightLevel(BlockState state, BlockView world, BlockPos pos) {
        return 1.0f;
    }

    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(new Property[]{FACING});
    }

    public BlockState getPlacementState(ItemPlacementContext ctx) {
        Direction clickedFace = ctx.getPlayerLookDirection();
        Direction playerFacing = ctx.getHorizontalPlayerFacing();
        if (clickedFace == Direction.DOWN) {
            return switch (playerFacing) {
                case Direction.WEST -> this.getDefaultState().with(FACING, (UDDirectionEnum.UP_EAST));
                case Direction.SOUTH -> this.getDefaultState().with(FACING, (UDDirectionEnum.UP_SOUTH));
                case Direction.EAST -> this.getDefaultState().with(FACING, (UDDirectionEnum.UP_WEST));
                default -> this.getDefaultState().with(FACING, (UDDirectionEnum.UP_NORTH));
            };
        }
        if (clickedFace == Direction.UP) {
            return switch (playerFacing) {
                case Direction.WEST -> this.getDefaultState().with(FACING, (UDDirectionEnum.DOWN_EAST));
                case Direction.SOUTH -> this.getDefaultState().with(FACING, (UDDirectionEnum.DOWN_SOUTH));
                case Direction.EAST -> this.getDefaultState().with(FACING, (UDDirectionEnum.DOWN_WEST));
                default -> this.getDefaultState().with(FACING, (UDDirectionEnum.DOWN_NORTH));
            };
        }
        return this.getDefaultState().with(FACING, (UDDirectionEnum.valueOf(clickedFace.name())));
    }

    public BlockState rotate(BlockState state, BlockRotation rotation) {
        UDDirectionEnum facing = (UDDirectionEnum)(state.get(FACING));
        return switch (facing) {
            case UDDirectionEnum.UP_NORTH -> {
                switch (rotation) {
                    case COUNTERCLOCKWISE_90: {
                        yield state.with(FACING, (UDDirectionEnum.UP_EAST));
                    }
                    case CLOCKWISE_180: {
                        yield state.with(FACING, (UDDirectionEnum.UP_SOUTH));
                    }
                    case CLOCKWISE_90: {
                        yield state.with(FACING, (UDDirectionEnum.UP_WEST));
                    }
                }
                yield state;
            }
            case UDDirectionEnum.UP_EAST -> {
                switch (rotation) {
                    case COUNTERCLOCKWISE_90: {
                        yield state.with(FACING, (UDDirectionEnum.UP_SOUTH));
                    }
                    case CLOCKWISE_180: {
                        yield state.with(FACING, (UDDirectionEnum.UP_WEST));
                    }
                    case CLOCKWISE_90: {
                        yield state.with(FACING, (UDDirectionEnum.UP_NORTH));
                    }
                }
                yield state;
            }
            case UDDirectionEnum.UP_SOUTH -> {
                switch (rotation) {
                    case COUNTERCLOCKWISE_90: {
                        yield state.with(FACING, (UDDirectionEnum.UP_WEST));
                    }
                    case CLOCKWISE_180: {
                        yield state.with(FACING, (UDDirectionEnum.UP_NORTH));
                    }
                    case CLOCKWISE_90: {
                        yield state.with(FACING, (UDDirectionEnum.UP_EAST));
                    }
                }
                yield state;
            }
            case UDDirectionEnum.UP_WEST -> {
                switch (rotation) {
                    case COUNTERCLOCKWISE_90: {
                        yield state.with(FACING, (UDDirectionEnum.UP_NORTH));
                    }
                    case CLOCKWISE_180: {
                        yield state.with(FACING, (UDDirectionEnum.UP_EAST));
                    }
                    case CLOCKWISE_90: {
                        yield state.with(FACING, (UDDirectionEnum.UP_SOUTH));
                    }
                }
                yield state;
            }
            case UDDirectionEnum.DOWN_NORTH -> {
                switch (rotation) {
                    case COUNTERCLOCKWISE_90: {
                        yield state.with(FACING, (UDDirectionEnum.DOWN_EAST));
                    }
                    case CLOCKWISE_180: {
                        yield state.with(FACING, (UDDirectionEnum.DOWN_SOUTH));
                    }
                    case CLOCKWISE_90: {
                        yield state.with(FACING, (UDDirectionEnum.DOWN_WEST));
                    }
                }
                yield state;
            }
            case UDDirectionEnum.DOWN_EAST -> {
                switch (rotation) {
                    case COUNTERCLOCKWISE_90: {
                        yield state.with(FACING, (UDDirectionEnum.DOWN_SOUTH));
                    }
                    case CLOCKWISE_180: {
                        yield state.with(FACING, (UDDirectionEnum.DOWN_WEST));
                    }
                    case CLOCKWISE_90: {
                        yield state.with(FACING, (UDDirectionEnum.DOWN_NORTH));
                    }
                }
                yield state;
            }
            case UDDirectionEnum.DOWN_SOUTH -> {
                switch (rotation) {
                    case COUNTERCLOCKWISE_90: {
                        yield state.with(FACING, (UDDirectionEnum.DOWN_WEST));
                    }
                    case CLOCKWISE_180: {
                        yield state.with(FACING, (UDDirectionEnum.DOWN_NORTH));
                    }
                    case CLOCKWISE_90: {
                        yield state.with(FACING, (UDDirectionEnum.DOWN_EAST));
                    }
                }
                yield state;
            }
            case UDDirectionEnum.DOWN_WEST -> {
                switch (rotation) {
                    case COUNTERCLOCKWISE_90: {
                        yield state.with(FACING, (UDDirectionEnum.DOWN_NORTH));
                    }
                    case CLOCKWISE_180: {
                        yield state.with(FACING, (UDDirectionEnum.DOWN_EAST));
                    }
                    case CLOCKWISE_90: {
                        yield state.with(FACING, (UDDirectionEnum.DOWN_SOUTH));
                    }
                }
                yield state;
            }
            case UDDirectionEnum.NORTH -> {
                switch (rotation) {
                    case COUNTERCLOCKWISE_90: {
                        yield state.with(FACING, (UDDirectionEnum.EAST));
                    }
                    case CLOCKWISE_180: {
                        yield state.with(FACING, (UDDirectionEnum.SOUTH));
                    }
                    case CLOCKWISE_90: {
                        yield state.with(FACING, (UDDirectionEnum.WEST));
                    }
                }
                yield state;
            }
            case UDDirectionEnum.EAST -> {
                switch (rotation) {
                    case COUNTERCLOCKWISE_90: {
                        yield state.with(FACING, (UDDirectionEnum.SOUTH));
                    }
                    case CLOCKWISE_180: {
                        yield state.with(FACING, (UDDirectionEnum.WEST));
                    }
                    case CLOCKWISE_90: {
                        yield state.with(FACING, (UDDirectionEnum.NORTH));
                    }
                }
                yield state;
            }
            case UDDirectionEnum.SOUTH -> {
                switch (rotation) {
                    case COUNTERCLOCKWISE_90: {
                        yield state.with(FACING, (UDDirectionEnum.WEST));
                    }
                    case CLOCKWISE_180: {
                        yield state.with(FACING, (UDDirectionEnum.NORTH));
                    }
                    case CLOCKWISE_90: {
                        yield state.with(FACING, (UDDirectionEnum.EAST));
                    }
                }
                yield state;
            }
            case UDDirectionEnum.WEST -> {
                switch (rotation) {
                    case COUNTERCLOCKWISE_90: {
                        yield state.with(FACING, (UDDirectionEnum.NORTH));
                    }
                    case CLOCKWISE_180: {
                        yield state.with(FACING, (UDDirectionEnum.EAST));
                    }
                    case CLOCKWISE_90: {
                        yield state.with(FACING, (UDDirectionEnum.SOUTH));
                    }
                }
                yield state;
            }
            default -> state;
        };
    }

    public BlockState mirror(BlockState state, BlockMirror mirror) {
        UDDirectionEnum facing = (UDDirectionEnum)(state.get(FACING));
        return state.with(FACING, (facing.getOpposite()));
    }

    public boolean canPathfindThrough(BlockState state, BlockView world, BlockPos pos, NavigationType type) {
        return false;
    }
}

