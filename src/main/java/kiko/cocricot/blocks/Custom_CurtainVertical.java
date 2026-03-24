/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.ItemPlacementContext
 *  net.minecraft.BlockView
 *  net.minecraft.World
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

import kiko.cocricot.blocks.HorizontalFacingBlock_ConnectVertical_ShapeVSlab;
import kiko.cocricot.blocks.enums.Position3Enum;
import kiko.cocricot.blocks.enums.VerticalEnum;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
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

public class Custom_CurtainVertical
extends HorizontalFacingBlock_ConnectVertical_ShapeVSlab {
    public static final EnumProperty<Position3Enum> POSITION3 = EnumProperty.of("position", Position3Enum.class);

    public Custom_CurtainVertical(AbstractBlock.Settings settings) {
        super(settings);
        this.setDefaultState(((this.getDefaultState().with(FACING, Direction.NORTH)).with(POSITION3, (Position3Enum.SINGLE))).with(VERTICAL, (VerticalEnum.SINGLE)));
    }

    @Override
    public VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext ctx) {
        Direction direction = state.get(FACING);
        return switch (direction) {
            default -> Custom_CurtainVertical.createCuboidShape((double)0.0, (double)0.0, (double)8.0, (double)16.0, (double)16.0, (double)16.0);
            case Direction.SOUTH -> Custom_CurtainVertical.createCuboidShape((double)0.0, (double)0.0, (double)0.0, (double)16.0, (double)16.0, (double)8.0);
            case Direction.EAST -> Custom_CurtainVertical.createCuboidShape((double)8.0, (double)0.0, (double)0.0, (double)16.0, (double)16.0, (double)16.0);
            case Direction.WEST -> Custom_CurtainVertical.createCuboidShape((double)0.0, (double)0.0, (double)0.0, (double)8.0, (double)16.0, (double)16.0);
        };
    }

    @Override
    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(new Property[]{FACING, POSITION3, VERTICAL});
    }

    @Override
    public BlockState getPlacementState(ItemPlacementContext context) {
        Position3Enum position3;
        World world = context.getWorld();
        BlockPos blockpos = context.getBlockPos();
        BlockState blockState = super.getPlacementState(context);
        Direction facing = context.getPlayerLookDirection();
        if (facing == Direction.DOWN || facing == Direction.UP) {
            position3 = Position3Enum.SINGLE;
        } else {
            double relativePos;
            switch (facing) {
                case SOUTH: 
                case NORTH: {
                    relativePos = context.getHitPos().y - Math.floor(context.getHitPos().y);
                    break;
                }
                case EAST: 
                case WEST: {
                    relativePos = context.getHitPos().x - Math.floor(context.getHitPos().x);
                    break;
                }
                default: {
                    relativePos = 0.0;
                }
            }
            position3 = relativePos < 0.3333333333333333 ? (facing == Direction.NORTH || facing == Direction.WEST ? Position3Enum.RIGHT : Position3Enum.LEFT) : (relativePos < 0.6666666666666666 ? Position3Enum.SINGLE : (facing == Direction.NORTH || facing == Direction.WEST ? Position3Enum.LEFT : Position3Enum.RIGHT));
        }
        return (this.calculateBlockState(blockState, world, blockpos).with(FACING, context.getHorizontalPlayerFacing().getOpposite())).with(POSITION3, (position3));
    }

    private BlockState calculateBlockState(BlockState state, World world, BlockPos pos) {
        Direction below_facing;
        Block current_block = state.getBlock();
        Direction facing = state.get(FACING);
        BlockState above_blockstate = world.getBlockState(pos.up());
        Direction above_facing = above_blockstate.isOf(current_block) ? above_blockstate.get(FACING) : null;
        BlockState below_blockstate = world.getBlockState(pos.down());
        Direction Direction2 = below_facing = below_blockstate.isOf(current_block) ? below_blockstate.get(FACING) : null;
        VerticalEnum verticalValue = above_blockstate.isOf(current_block) && below_blockstate.isOf(current_block) && above_facing == facing && below_facing == facing ? VerticalEnum.MIDDLE : (above_blockstate.isOf(current_block) && above_facing == facing ? VerticalEnum.LOWER : (below_blockstate.isOf(current_block) && below_facing == facing ? VerticalEnum.UPPER : VerticalEnum.SINGLE));
        return state.with(VERTICAL, (verticalValue));
    }
}

