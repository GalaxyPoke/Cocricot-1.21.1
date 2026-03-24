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
 *  net.minecraft.BlockState
 *  net.minecraft.state.StateManager.Builder
 *  net.minecraft.EnumProperty
 *  net.minecraft.Property
 *  net.minecraft.BlockHitResult
 *  net.minecraft.block.AbstractBlock.Settings
 *  org.jetbrains.annotations.Nullable
 */
package kiko.cocricot.blocks;

import java.util.List;
import kiko.cocricot.Cocricot;
import kiko.cocricot.blocks.HorizontalFacingBlock_10f;
import kiko.cocricot.blocks.enums.BathtubEnum;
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
import net.minecraft.block.BlockState;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.EnumProperty;
import net.minecraft.state.property.Property;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.block.AbstractBlock;
import org.jetbrains.annotations.Nullable;

public class Custom_Bathtub
extends HorizontalFacingBlock_10f {
    public static final EnumProperty<BathtubEnum> TYPE = EnumProperty.of("type", BathtubEnum.class);

    public Custom_Bathtub(AbstractBlock.Settings settings) {
        super(settings);
        this.setDefaultState((this.getDefaultState().with(FACING, Direction.NORTH)).with(TYPE, (BathtubEnum.EMPTY)));
    }

    @Override
    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(new Property[]{TYPE, FACING});
    }

    public ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, BlockHitResult hit) {
        ItemStack itemStack = player.getStackInHand(hand);
        if (itemStack.getItem() == Cocricot.MOD_TOOL) {
            BathtubEnum bathState = (BathtubEnum)(state.get(TYPE));
            BathtubEnum newBathState = switch (bathState) {
                case BathtubEnum.EMPTY -> BathtubEnum.WATER;
                case BathtubEnum.WATER -> BathtubEnum.ROSE;
                default -> BathtubEnum.EMPTY;
            };
            BlockState newState = state.with(TYPE, (newBathState));
            world.setBlockState(pos, newState, 3);
            return ActionResult.PASS;
        }
        return ActionResult.FAIL;
    }

    public void appendTooltip(ItemStack stack, Item.TooltipContext context, List<Text> tooltip, TooltipType options) {
        tooltip.add(Text.translatable("tooltip.cocricot.action_click_tool").formatted(Formatting.GRAY));
        super.appendTooltip(stack, context, tooltip, options);
    }
}

