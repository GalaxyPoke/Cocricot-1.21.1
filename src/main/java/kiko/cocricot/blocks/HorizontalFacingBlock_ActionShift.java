/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.Formatting
 *  net.minecraft.Hand
 *  net.minecraft.ActionResult
 *  net.minecraft.PlayerEntity
 *  net.minecraft.ItemStack
 *  net.minecraft.TooltipType
 *  net.minecraft.BlockView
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
import kiko.cocricot.blocks.HorizontalFacingBlock;
import net.minecraft.util.Formatting;
import net.minecraft.util.Hand;
import net.minecraft.util.ActionResult;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.world.BlockView;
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

public class HorizontalFacingBlock_ActionShift
extends HorizontalFacingBlock {
    public static final BooleanProperty SHIFT = BooleanProperty.of("shift");

    public HorizontalFacingBlock_ActionShift(AbstractBlock.Settings settings) {
        super(settings);
        this.setDefaultState((this.getDefaultState().with(FACING, Direction.NORTH)).with(SHIFT, Boolean.valueOf(false)));
    }

    @Override
    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(new Property[]{FACING, SHIFT});
    }

    public VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext ctx) {
        boolean isShift = state.get(SHIFT);
        Direction facing = state.get(FACING);
        if (isShift) {
            return switch (facing) {
                case Direction.SOUTH -> HorizontalFacingBlock_ActionShift.createCuboidShape((double)0.0, (double)0.0, (double)0.0, (double)16.0, (double)8.0, (double)2.0);
                case Direction.WEST -> HorizontalFacingBlock_ActionShift.createCuboidShape((double)0.0, (double)0.0, (double)0.0, (double)2.0, (double)8.0, (double)16.0);
                case Direction.EAST -> HorizontalFacingBlock_ActionShift.createCuboidShape((double)14.0, (double)0.0, (double)0.0, (double)16.0, (double)8.0, (double)16.0);
                default -> HorizontalFacingBlock_ActionShift.createCuboidShape((double)0.0, (double)0.0, (double)14.0, (double)16.0, (double)8.0, (double)16.0);
            };
        }
        return HorizontalFacingBlock_ActionShift.createCuboidShape((double)0.0, (double)0.0, (double)0.0, (double)16.0, (double)16.0, (double)16.0);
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

