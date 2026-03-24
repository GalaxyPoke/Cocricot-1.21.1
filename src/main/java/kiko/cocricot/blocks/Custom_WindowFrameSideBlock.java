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
 *  net.minecraft.VoxelShapes
 *  net.minecraft.VoxelShape
 *  net.minecraft.BlockState
 *  net.minecraft.state.StateManager.Builder
 *  net.minecraft.Properties
 *  net.minecraft.BooleanProperty
 *  net.minecraft.DirectionProperty
 *  net.minecraft.EnumProperty
 *  net.minecraft.Property
 *  net.minecraft.FenceBlock
 *  net.minecraft.ShapeContext
 *  net.minecraft.block.AbstractBlock.Settings
 */
package kiko.cocricot.blocks;

import java.util.Objects;
import kiko.cocricot.blocks.enums.Position3Enum;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.world.BlockView;
import net.minecraft.world.WorldAccess;
import net.minecraft.world.World;
import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.block.BlockState;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.Properties;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.state.property.DirectionProperty;
import net.minecraft.state.property.EnumProperty;
import net.minecraft.state.property.Property;
import net.minecraft.block.FenceBlock;
import net.minecraft.block.ShapeContext;
import net.minecraft.block.AbstractBlock;

public class Custom_WindowFrameSideBlock
extends Block {
    public static final DirectionProperty FACING = Properties.HORIZONTAL_FACING;
    public static final EnumProperty<Position3Enum> POSITION3 = EnumProperty.of("position", Position3Enum.class);
    public static final BooleanProperty FENCE = BooleanProperty.of("fence");

    public Custom_WindowFrameSideBlock(AbstractBlock.Settings settings) {
        super(settings);
        this.setDefaultState(((this.getDefaultState().with(FACING, Direction.NORTH)).with(POSITION3, (Position3Enum.SINGLE))).with(FENCE, Boolean.valueOf(false)));
    }

    public VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext ctx) {
        VoxelShape shape = VoxelShapes.empty();
        Direction direction = state.get(FACING);
        Position3Enum position3 = (Position3Enum)(state.get(POSITION3));
        switch (direction) {
            case WEST: {
                shape = switch (position3) {
                    default -> throw new IncompatibleClassChangeError();
                    case Position3Enum.LEFT -> Block.createCuboidShape((double)0.0, (double)0.0, (double)12.8, (double)3.2, (double)16.0, (double)16.0);
                    case Position3Enum.SINGLE -> Block.createCuboidShape((double)0.0, (double)0.0, (double)6.4, (double)3.2, (double)16.0, (double)9.6);
                    case Position3Enum.RIGHT -> Block.createCuboidShape((double)0.0, (double)0.0, (double)0.0, (double)3.2, (double)16.0, (double)3.2);
                };
                break;
            }
            case EAST: {
                shape = switch (position3) {
                    default -> throw new IncompatibleClassChangeError();
                    case Position3Enum.LEFT -> Block.createCuboidShape((double)12.8, (double)0.0, (double)0.0, (double)16.0, (double)16.0, (double)3.2);
                    case Position3Enum.SINGLE -> Block.createCuboidShape((double)12.8, (double)0.0, (double)6.4, (double)16.0, (double)16.0, (double)9.6);
                    case Position3Enum.RIGHT -> Block.createCuboidShape((double)12.8, (double)0.0, (double)12.8, (double)16.0, (double)16.0, (double)16.0);
                };
                break;
            }
            case SOUTH: {
                shape = switch (position3) {
                    default -> throw new IncompatibleClassChangeError();
                    case Position3Enum.LEFT -> Block.createCuboidShape((double)0.0, (double)0.0, (double)0.0, (double)3.2, (double)16.0, (double)3.2);
                    case Position3Enum.SINGLE -> Block.createCuboidShape((double)6.4, (double)0.0, (double)0.0, (double)9.6, (double)16.0, (double)3.2);
                    case Position3Enum.RIGHT -> Block.createCuboidShape((double)12.8, (double)0.0, (double)0.0, (double)16.0, (double)16.0, (double)3.2);
                };
                break;
            }
            case NORTH: {
                shape = switch (position3) {
                    case Position3Enum.LEFT -> Block.createCuboidShape((double)12.8, (double)0.0, (double)12.8, (double)16.0, (double)16.0, (double)16.0);
                    default -> Block.createCuboidShape((double)6.4, (double)0.0, (double)12.8, (double)9.6, (double)16.0, (double)16.0);
                    case Position3Enum.RIGHT -> Block.createCuboidShape((double)0.0, (double)0.0, (double)12.8, (double)3.2, (double)16.0, (double)16.0);
                };
            }
        }
        return shape;
    }

    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(new Property[]{FACING, POSITION3, FENCE});
    }

    public BlockState getPlacementState(ItemPlacementContext context) {
        World world = context.getWorld();
        BlockPos pos = context.getBlockPos();
        BlockState blockState = super.getPlacementState(context);
        Direction facing = context.getPlayerLookDirection();
        if (facing == Direction.DOWN || facing == Direction.UP) {
            facing = context.getHorizontalPlayerFacing().getOpposite();
        }
        double relativePos = 0.0;
        switch (facing) {
            case SOUTH: 
            case NORTH: {
                relativePos = context.getHitPos().y - (double)context.getBlockPos().getY();
                break;
            }
            case WEST: 
            case EAST: {
                relativePos = context.getHitPos().x - (double)context.getBlockPos().getX();
            }
        }
        Position3Enum position3 = relativePos < 0.3333333333333333 ? (facing == Direction.NORTH || facing == Direction.WEST ? Position3Enum.RIGHT : Position3Enum.LEFT) : (relativePos < 0.6666666666666666 ? Position3Enum.SINGLE : (facing == Direction.NORTH || facing == Direction.WEST ? Position3Enum.LEFT : Position3Enum.RIGHT));
        return (this.isOnFence(Objects.requireNonNull(blockState), world, pos).with(FACING, facing)).with(POSITION3, (position3));
    }

    public BlockState getStateForNeighborUpdate(BlockState state, Direction direction, BlockState neighbourState, WorldAccess world, BlockPos pos, BlockPos neighbourPos) {
        return this.isOnFence(state, world, pos);
    }

    private BlockState isOnFence(BlockState state, WorldAccess world, BlockPos pos) {
        BlockState downBlockState = world.getBlockState(pos.down());
        boolean onFence = downBlockState.contains(Properties.WATERLOGGED);
        return state.with(FENCE, Boolean.valueOf(onFence));
    }
}

