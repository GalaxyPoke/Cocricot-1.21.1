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
 *  net.minecraft.WorldAccess
 *  net.minecraft.World
 *  net.minecraft.Block
 *  net.minecraft.BlockPos
 *  net.minecraft.Direction
 *  net.minecraft.Text
 *  net.minecraft.VoxelShape
 *  net.minecraft.BlockState
 *  net.minecraft.state.StateManager.Builder
 *  net.minecraft.BooleanProperty
 *  net.minecraft.Property
 *  net.minecraft.ShapeContext
 *  net.minecraft.BlockHitResult
 *  net.minecraft.block.AbstractBlock.Settings
 *  org.jetbrains.annotations.Nullable
 */
package kiko.cocricot.blocks;

import java.util.List;
import kiko.cocricot.Cocricot;
import kiko.cocricot.blocks.ConnectHorizontalBlock;
import kiko.cocricot.blocks.enums.HorizontalEnum;
import net.minecraft.util.Formatting;
import net.minecraft.util.Hand;
import net.minecraft.util.ActionResult;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.world.BlockView;
import net.minecraft.world.WorldAccess;
import net.minecraft.world.World;
import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.text.Text;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.block.BlockState;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.state.property.Property;
import net.minecraft.block.ShapeContext;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.block.AbstractBlock;
import org.jetbrains.annotations.Nullable;

public class ConnectHorizontalBlock_ActionShift
extends ConnectHorizontalBlock {
    public static final BooleanProperty SHIFT = BooleanProperty.of("shift");

    public ConnectHorizontalBlock_ActionShift(AbstractBlock.Settings settings) {
        super(settings);
        this.setDefaultState(((this.getDefaultState().with(FACING, Direction.NORTH)).with(HORIZONTAL, (HorizontalEnum.SINGLE))).with(SHIFT, Boolean.valueOf(false)));
    }

    @Override
    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(new Property[]{FACING, SHIFT, HORIZONTAL});
    }

    @Override
    public BlockState getPlacementState(ItemPlacementContext ctx) {
        World world = ctx.getWorld();
        BlockPos blockpos = ctx.getBlockPos();
        BlockState blockState = super.getPlacementState(ctx);
        return this.calculateBlockState(blockState, world, blockpos).with(FACING, ctx.getHorizontalPlayerFacing().getOpposite());
    }

    @Override
    public BlockState getStateForNeighborUpdate(BlockState state, Direction direction, BlockState neighborState, WorldAccess world, BlockPos pos, BlockPos neighborPos) {
        return this.calculateBlockState(state, world, pos);
    }

    private BlockState calculateBlockState(BlockState state, BlockView world, BlockPos pos) {
        boolean isRightSameBlockAndFacing;
        Block currentBlock = state.getBlock();
        Direction facing = state.contains(FACING) ? state.get(FACING) : null;
        Boolean shift = state.contains(SHIFT) ? state.get(SHIFT) : null;
        BlockState leftBlockState = world.getBlockState(pos.offset(facing.rotateYCounterclockwise()));
        BlockState rightBlockState = world.getBlockState(pos.offset(facing.rotateYClockwise()));
        boolean isLeftSameBlockAndFacing = leftBlockState.getBlock() == currentBlock && leftBlockState.contains(FACING) && leftBlockState.get(FACING) == facing && leftBlockState.contains(SHIFT) && (leftBlockState.get(SHIFT)).equals(shift);
        boolean bl = isRightSameBlockAndFacing = rightBlockState.getBlock() == currentBlock && rightBlockState.contains(FACING) && rightBlockState.get(FACING) == facing && rightBlockState.contains(SHIFT) && (rightBlockState.get(SHIFT)).equals(shift);
        HorizontalEnum horizontalValue = isLeftSameBlockAndFacing && isRightSameBlockAndFacing ? HorizontalEnum.MIDDLE : (isLeftSameBlockAndFacing ? HorizontalEnum.LEFT : (isRightSameBlockAndFacing ? HorizontalEnum.RIGHT : HorizontalEnum.SINGLE));
        return state.with(HORIZONTAL, (horizontalValue));
    }

    public VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext ctx) {
        Direction direction = state.get(FACING);
        return switch (direction) {
            default -> Block.createCuboidShape((double)0.0, (double)8.0, (double)8.0, (double)16.0, (double)16.0, (double)16.0);
            case Direction.SOUTH -> Block.createCuboidShape((double)0.0, (double)8.0, (double)0.0, (double)16.0, (double)16.0, (double)8.0);
            case Direction.EAST -> Block.createCuboidShape((double)8.0, (double)8.0, (double)0.0, (double)16.0, (double)16.0, (double)16.0);
            case Direction.WEST -> Block.createCuboidShape((double)0.0, (double)8.0, (double)0.0, (double)8.0, (double)16.0, (double)16.0);
        };
    }

    public ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, BlockHitResult hit) {
        ItemStack itemStack = player.getStackInHand(hand);
        if (itemStack.getItem() == Cocricot.MOD_TOOL) {
            boolean isShift = state.get(SHIFT);
            BlockState newState = state.with(SHIFT, Boolean.valueOf(!isShift));
            world.setBlockState(pos, newState, 3);
            return ActionResult.PASS;
        }
        return ActionResult.FAIL;
    }

    public void appendTooltip(ItemStack stack, Item.TooltipContext context, List<Text> tooltip, TooltipType options) {
        tooltip.add(Text.translatable("tooltip.cocricot.action_shift").formatted(Formatting.GRAY));
        super.appendTooltip(stack, context, tooltip, options);
    }
}

