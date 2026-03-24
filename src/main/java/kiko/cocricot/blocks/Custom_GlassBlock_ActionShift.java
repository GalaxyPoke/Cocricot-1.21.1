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
 *  net.minecraft.EnumProperty
 *  net.minecraft.Property
 *  net.minecraft.ShapeContext
 *  net.minecraft.BlockHitResult
 *  net.minecraft.block.AbstractBlock.Settings
 *  org.jetbrains.annotations.Nullable
 */
package kiko.cocricot.blocks;

import java.util.List;
import kiko.cocricot.Cocricot;
import kiko.cocricot.blocks.enums.ShiftEnum;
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
import net.minecraft.state.property.EnumProperty;
import net.minecraft.state.property.Property;
import net.minecraft.block.ShapeContext;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.block.AbstractBlock;
import org.jetbrains.annotations.Nullable;

public class Custom_GlassBlock_ActionShift
extends Block {
    public static final EnumProperty<ShiftEnum> SHIFT = EnumProperty.of("shift", ShiftEnum.class);

    public Custom_GlassBlock_ActionShift(AbstractBlock.Settings settings) {
        super(settings);
        this.setDefaultState(this.getDefaultState().with(SHIFT, (ShiftEnum.NONE)));
    }

    public float getAmbientOcclusionLightLevel(BlockState state, BlockView world, BlockPos pos) {
        return 1.0f;
    }

    public boolean isTransparent(BlockState state, BlockView world, BlockPos pos) {
        return true;
    }

    public boolean isSideInvisible(BlockState state, BlockState stateFrom, Direction direction) {
        if (stateFrom.isOf(this)) {
            return true;
        }
        return super.isSideInvisible(state, stateFrom, direction);
    }

    public VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext ctx) {
        ShiftEnum shift = (ShiftEnum)(state.get(SHIFT));
        return switch (shift) {
            default -> Block.createCuboidShape((double)0.0, (double)0.0, (double)0.0, (double)16.0, (double)16.0, (double)16.0);
            case ShiftEnum.NORTH -> Block.createCuboidShape((double)0.0, (double)0.0, (double)14.0, (double)16.0, (double)8.0, (double)16.0);
            case ShiftEnum.SOUTH -> Block.createCuboidShape((double)0.0, (double)0.0, (double)0.0, (double)16.0, (double)8.0, (double)2.0);
            case ShiftEnum.WEST -> Block.createCuboidShape((double)14.0, (double)0.0, (double)0.0, (double)16.0, (double)8.0, (double)16.0);
            case ShiftEnum.EAST -> Block.createCuboidShape((double)0.0, (double)0.0, (double)0.0, (double)2.0, (double)8.0, (double)16.0);
            case ShiftEnum.UP -> Block.createCuboidShape((double)0.0, (double)14.0, (double)0.0, (double)8.0, (double)16.0, (double)16.0);
            case ShiftEnum.DOWN -> Block.createCuboidShape((double)0.0, (double)0.0, (double)0.0, (double)8.0, (double)2.0, (double)16.0);
        };
    }

    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(new Property[]{SHIFT});
    }

    public ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, BlockHitResult hit) {
        ItemStack itemStack = player.getStackInHand(hand);
        if (itemStack.getItem() == Cocricot.MOD_TOOL) {
            Direction clickedFace;
            ShiftEnum currentShift = (ShiftEnum)(state.get(SHIFT));
            ShiftEnum newShift = currentShift != ShiftEnum.NONE ? ShiftEnum.NONE : ((clickedFace = hit.getSide()) == Direction.DOWN ? ShiftEnum.DOWN : (clickedFace == Direction.UP ? ShiftEnum.UP : ShiftEnum.valueOf(clickedFace.name().toUpperCase())));
            BlockState newState = state.with(SHIFT, (newShift));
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

