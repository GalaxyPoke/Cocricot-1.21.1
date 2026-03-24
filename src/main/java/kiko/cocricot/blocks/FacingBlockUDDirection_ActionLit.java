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
 *  net.minecraft.EnumProperty
 *  net.minecraft.Property
 *  net.minecraft.BlockHitResult
 *  net.minecraft.block.AbstractBlock.Settings
 *  org.jetbrains.annotations.Nullable
 */
package kiko.cocricot.blocks;

import java.util.List;
import kiko.cocricot.blocks.FacingBlockUDDirection_10f;
import kiko.cocricot.blocks.enums.UDDirectionEnum;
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
import net.minecraft.state.property.EnumProperty;
import net.minecraft.state.property.Property;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.block.AbstractBlock;
import org.jetbrains.annotations.Nullable;

public class FacingBlockUDDirection_ActionLit
extends FacingBlockUDDirection_10f {
    public static final BooleanProperty LIT = Properties.LIT;

    public FacingBlockUDDirection_ActionLit(AbstractBlock.Settings settings) {
        super(settings);
        this.setDefaultState((this.getDefaultState().with(FACING, (UDDirectionEnum.NORTH))).with(LIT, Boolean.valueOf(true)));
    }

    @Override
    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(new Property[]{FACING, LIT});
    }

    @Override
    public BlockState getPlacementState(ItemPlacementContext ctx) {
        Direction clickedFace = ctx.getPlayerLookDirection();
        Direction playerFacing = ctx.getHorizontalPlayerFacing();
        if (clickedFace == Direction.DOWN) {
            return switch (playerFacing) {
                case Direction.WEST -> (this.getDefaultState().with(FACING, (UDDirectionEnum.UP_EAST))).with(LIT, Boolean.valueOf(true));
                case Direction.SOUTH -> (this.getDefaultState().with(FACING, (UDDirectionEnum.UP_SOUTH))).with(LIT, Boolean.valueOf(true));
                case Direction.EAST -> (this.getDefaultState().with(FACING, (UDDirectionEnum.UP_WEST))).with(LIT, Boolean.valueOf(true));
                default -> (this.getDefaultState().with(FACING, (UDDirectionEnum.UP_NORTH))).with(LIT, Boolean.valueOf(true));
            };
        }
        if (clickedFace == Direction.UP) {
            return switch (playerFacing) {
                case Direction.WEST -> (this.getDefaultState().with(FACING, (UDDirectionEnum.DOWN_EAST))).with(LIT, Boolean.valueOf(true));
                case Direction.SOUTH -> (this.getDefaultState().with(FACING, (UDDirectionEnum.DOWN_SOUTH))).with(LIT, Boolean.valueOf(true));
                case Direction.EAST -> (this.getDefaultState().with(FACING, (UDDirectionEnum.DOWN_WEST))).with(LIT, Boolean.valueOf(true));
                default -> (this.getDefaultState().with(FACING, (UDDirectionEnum.DOWN_NORTH))).with(LIT, Boolean.valueOf(true));
            };
        }
        return (this.getDefaultState().with(FACING, (UDDirectionEnum.valueOf(clickedFace.name())))).with(LIT, Boolean.valueOf(true));
    }

    public ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, BlockHitResult hit) {
        return HelperUtil.toggleProperty(state, world, pos, player, LIT);
    }

    public void appendTooltip(ItemStack stack, Item.TooltipContext context, List<Text> tooltip, TooltipType options) {
        tooltip.add(Text.translatable("tooltip.cocricot.action_lit").formatted(Formatting.GRAY));
        super.appendTooltip(stack, context, tooltip, options);
    }
}

