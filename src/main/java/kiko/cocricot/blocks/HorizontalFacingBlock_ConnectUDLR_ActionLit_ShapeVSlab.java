/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.Formatting
 *  net.minecraft.Hand
 *  net.minecraft.ActionResult
 *  net.minecraft.PlayerEntity
 *  net.minecraft.ItemPlacementContext
 *  net.minecraft.ItemStack
 *  net.minecraft.TooltipType
 *  net.minecraft.BlockView
 *  net.minecraft.World
 *  net.minecraft.Block
 *  net.minecraft.BlockPos
 *  net.minecraft.Direction
 *  net.minecraft.Text
 *  net.minecraft.BlockState
 *  net.minecraft.state.StateManager.Builder
 *  net.minecraft.BooleanProperty
 *  net.minecraft.Property
 *  net.minecraft.BlockHitResult
 *  net.minecraft.block.AbstractBlock.Settings
 *  org.jetbrains.annotations.Nullable
 */
package kiko.cocricot.blocks;

import java.util.List;
import kiko.cocricot.blocks.HorizontalFacingBlock_ConnectUDLR_ShapeVSlab;
import kiko.cocricot.blocks.util.HelperUtil;
import net.minecraft.util.Formatting;
import net.minecraft.util.Hand;
import net.minecraft.util.ActionResult;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.text.Text;
import net.minecraft.block.BlockState;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.state.property.Property;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.block.AbstractBlock;
import org.jetbrains.annotations.Nullable;

public class HorizontalFacingBlock_ConnectUDLR_ActionLit_ShapeVSlab
extends HorizontalFacingBlock_ConnectUDLR_ShapeVSlab {
    public static final BooleanProperty LIT = Properties.LIT;

    public HorizontalFacingBlock_ConnectUDLR_ActionLit_ShapeVSlab(AbstractBlock.Settings settings) {
        super(settings);
        this.setDefaultState((((((this.getDefaultState().with(FACING, Direction.NORTH)).with(UP, Boolean.valueOf(false))).with(DOWN, Boolean.valueOf(false))).with(LEFT, Boolean.valueOf(false))).with(RIGHT, Boolean.valueOf(false))).with(LIT, Boolean.valueOf(true)));
    }

    @Override
    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(new Property[]{UP, DOWN, LEFT, RIGHT, FACING, LIT});
    }

    @Override
    public BlockState getPlacementState(ItemPlacementContext ctx) {
        World world = ctx.getWorld();
        BlockPos blockpos = ctx.getBlockPos();
        BlockState blockState = super.getPlacementState(ctx);
        return (this.calculateBlockState(blockState, world, blockpos).with(FACING, ctx.getHorizontalPlayerFacing().getOpposite())).with(LIT, Boolean.valueOf(true));
    }

    private BlockState calculateBlockState(BlockState state, BlockView world, BlockPos pos) {
        Direction facing = state.get(FACING);
        Block block = state.getBlock();
        BlockState topBlockState = world.getBlockState(pos.up());
        BlockState bottomBlockState = world.getBlockState(pos.down());
        BlockState leftBlockState = world.getBlockState(pos.offset(facing.rotateYClockwise()));
        BlockState rightBlockState = world.getBlockState(pos.offset(facing.rotateYCounterclockwise()));
        boolean isTopSame = this.canConnect(topBlockState, block, facing);
        boolean isBottomSame = this.canConnect(bottomBlockState, block, facing);
        boolean isLeftSame = this.canConnect(leftBlockState, block, facing);
        boolean isRightSame = this.canConnect(rightBlockState, block, facing);
        return (((state.with(UP, Boolean.valueOf(isTopSame))).with(DOWN, Boolean.valueOf(isBottomSame))).with(LEFT, Boolean.valueOf(isLeftSame))).with(RIGHT, Boolean.valueOf(isRightSame));
    }

    private boolean canConnect(BlockState blockState, Block block, Direction facing) {
        return blockState.getBlock() == block && blockState.getProperties().contains(FACING) && blockState.get(FACING) == facing;
    }

    public ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, BlockHitResult hit) {
        return HelperUtil.toggleProperty(state, world, pos, player, LIT);
    }

    public void appendTooltip(ItemStack stack, Item.TooltipContext context, List<Text> tooltip, TooltipType options) {
        tooltip.add(Text.translatable("tooltip.cocricot.action_lit").formatted(Formatting.YELLOW));
        super.appendTooltip(stack, context, tooltip, options);
    }
}

