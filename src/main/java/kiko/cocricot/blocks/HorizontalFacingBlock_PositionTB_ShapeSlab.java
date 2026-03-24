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

import kiko.cocricot.blocks.HorizontalFacingBlock;
import kiko.cocricot.blocks.enums.PositionEnum;
import kiko.cocricot.blocks.util.ShapeUtil;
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

public class HorizontalFacingBlock_PositionTB_ShapeSlab
extends HorizontalFacingBlock {
    public static final EnumProperty<PositionEnum> POSITION = EnumProperty.of("position", PositionEnum.class);

    public HorizontalFacingBlock_PositionTB_ShapeSlab(AbstractBlock.Settings settings) {
        super(settings);
        this.setDefaultState((this.getDefaultState().with(POSITION, (PositionEnum.BOTTOM))).with(FACING, Direction.NORTH));
    }

    public VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext ctx) {
        if (state.get(POSITION) == PositionEnum.BOTTOM) {
            return ShapeUtil.SHAPE_HALFBOTTOM;
        }
        return ShapeUtil.SHAPE_HALFTOP;
    }

    @Override
    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(new Property[]{POSITION, FACING});
    }

    @Override
    public BlockState getPlacementState(ItemPlacementContext ctx) {
        BlockPos blockPos = ctx.getBlockPos();
        Direction blockFacing = ctx.getHorizontalPlayerFacing().getOpposite();
        Direction facing = switch (blockFacing) {
            case Direction.SOUTH -> Direction.SOUTH;
            case Direction.WEST -> Direction.WEST;
            case Direction.EAST -> Direction.EAST;
            default -> Direction.NORTH;
        };
        BlockState defaultState = this.getDefaultState().with(POSITION, (PositionEnum.BOTTOM));
        return !(blockFacing == Direction.UP || blockFacing != Direction.DOWN && ctx.getHitPos().y - (double)blockPos.getY() > 0.5) ? defaultState.with(FACING, facing) : (defaultState.with(POSITION, (PositionEnum.TOP))).with(FACING, facing);
    }
}

