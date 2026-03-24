/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.Hand
 *  net.minecraft.ActionResult
 *  net.minecraft.PlayerEntity
 *  net.minecraft.ItemPlacementContext
 *  net.minecraft.BlockView
 *  net.minecraft.World
 *  net.minecraft.Block
 *  net.minecraft.BlockPos
 *  net.minecraft.Direction
 *  net.minecraft.VoxelShape
 *  net.minecraft.BlockState
 *  net.minecraft.state.StateManager.Builder
 *  net.minecraft.BooleanProperty
 *  net.minecraft.Property
 *  net.minecraft.ShapeContext
 *  net.minecraft.BlockHitResult
 *  net.minecraft.block.AbstractBlock.Settings
 */
package kiko.cocricot.blocks;

import kiko.cocricot.blocks.HorizontalFacingBlock_ReplaceDouble;
import kiko.cocricot.blocks.util.HelperUtil;
import kiko.cocricot.blocks.util.ShapeUtil;
import net.minecraft.util.Hand;
import net.minecraft.util.ActionResult;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.block.BlockState;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.state.property.Property;
import net.minecraft.block.ShapeContext;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.block.AbstractBlock;

public class HorizontalFacingBlock_ReplaceDouble_ActionLit_ShapeVSlab
extends HorizontalFacingBlock_ReplaceDouble {
    public static final BooleanProperty LIT = Properties.LIT;

    public HorizontalFacingBlock_ReplaceDouble_ActionLit_ShapeVSlab(AbstractBlock.Settings settings) {
        super(settings);
        this.setDefaultState(((this.getDefaultState().with(FACING, Direction.NORTH)).with(DOUBLE, Boolean.valueOf(false))).with(LIT, Boolean.valueOf(true)));
    }

    @Override
    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(new Property[]{FACING, DOUBLE, LIT});
    }

    @Override
    public VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext ctx) {
        Direction direction = state.get(FACING);
        return switch (direction) {
            default -> ShapeUtil.SHAPE_VSLAB_NORTH;
            case Direction.SOUTH -> ShapeUtil.SHAPE_VSLAB_SOUTH;
            case Direction.EAST -> ShapeUtil.SHAPE_VSLAB_WEST;
            case Direction.WEST -> ShapeUtil.SHAPE_VSLAB_EAST;
        };
    }

    @Override
    public BlockState getPlacementState(ItemPlacementContext ctx) {
        BlockPos blockPos = ctx.getBlockPos();
        BlockState blockState = ctx.getWorld().getBlockState(blockPos);
        if (blockState.isOf(this)) {
            return ((blockState.with(DOUBLE, Boolean.valueOf(true))).with(FACING, ctx.getHorizontalPlayerFacing().getOpposite())).with(LIT, Boolean.valueOf(true));
        }
        return ((this.getDefaultState().with(DOUBLE, Boolean.valueOf(false))).with(FACING, ctx.getHorizontalPlayerFacing().getOpposite())).with(LIT, Boolean.valueOf(true));
    }

    public ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, BlockHitResult hit) {
        return HelperUtil.toggleProperty(state, world, pos, player, LIT);
    }
}

