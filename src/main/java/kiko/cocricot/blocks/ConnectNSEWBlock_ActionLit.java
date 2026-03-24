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
 *  net.minecraft.util.math.Direction.Type
 *  net.minecraft.Text
 *  net.minecraft.BlockState
 *  net.minecraft.state.StateManager.Builder
 *  net.minecraft.BooleanProperty
 *  net.minecraft.Property
 *  net.minecraft.FluidState
 *  net.minecraft.BlockHitResult
 *  net.minecraft.block.AbstractBlock.Settings
 *  org.jetbrains.annotations.Nullable
 */
package kiko.cocricot.blocks;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kiko.cocricot.blocks.ConnectNSEWBlock;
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
import net.minecraft.fluid.FluidState;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.block.AbstractBlock;
import org.jetbrains.annotations.Nullable;

public class ConnectNSEWBlock_ActionLit
extends ConnectNSEWBlock {
    public static final BooleanProperty LIT = Properties.LIT;

    public ConnectNSEWBlock_ActionLit(AbstractBlock.Settings settings) {
        super(settings);
        this.setDefaultState(((((this.getDefaultState().with(NORTH, Boolean.valueOf(false))).with(EAST, Boolean.valueOf(false))).with(SOUTH, Boolean.valueOf(false))).with(WEST, Boolean.valueOf(false))).with(LIT, Boolean.valueOf(true)));
    }

    public float getAmbientOcclusionLightLevel(BlockState state, BlockView world, BlockPos pos) {
        return 1.0f;
    }

    @Override
    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(new Property[]{NORTH, EAST, WEST, SOUTH, LIT});
    }

    @Override
    public BlockState getPlacementState(ItemPlacementContext ctx) {
        World world = ctx.getWorld();
        BlockPos blockPos = ctx.getBlockPos();
        FluidState fluidState = world.getFluidState(blockPos);
        HashMap<Direction, BlockState> surroundingStates = new HashMap<Direction, BlockState>();
        for (Direction dir : Direction.Type.HORIZONTAL) {
            BlockPos neighborPos = blockPos.offset(dir);
            surroundingStates.put(dir, world.getBlockState(neighborPos));
        }
        BlockState resultState = super.getPlacementState(ctx);
        for (Map.Entry<Direction, BlockState> entry : surroundingStates.entrySet()) {
            Direction dir = (Direction) entry.getKey();
            BlockState neighborState = (BlockState) entry.getValue();
            resultState = (resultState.with(FACING_PROPERTIES.get(dir), Boolean.valueOf(this.canConnect(neighborState, neighborState.isSideSolidFullSquare(world, blockPos.offset(dir), dir.getOpposite()), dir.getOpposite())))).with(LIT, Boolean.valueOf(true));
        }
        return resultState;
    }

    public ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, BlockHitResult hit) {
        return HelperUtil.toggleProperty(state, world, pos, player, LIT);
    }

    public void appendTooltip(ItemStack stack, Item.TooltipContext context, List<Text> tooltip, TooltipType options) {
        tooltip.add(Text.translatable("tooltip.cocricot.action_lit").formatted(Formatting.YELLOW));
        super.appendTooltip(stack, context, tooltip, options);
    }
}

