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
 *  net.minecraft.util.math.Direction.Type
 *  net.minecraft.Text
 *  net.minecraft.VoxelShapes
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

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kiko.cocricot.Cocricot;
import kiko.cocricot.blocks.ConnectNSEWBlock;
import kiko.cocricot.blocks.util.ShapeUtil;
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
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.block.BlockState;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.state.property.Property;
import net.minecraft.block.ShapeContext;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.block.AbstractBlock;
import org.jetbrains.annotations.Nullable;

public class Custom_Carpet_ConnectNSEW
extends ConnectNSEWBlock {
    public static final BooleanProperty ON = BooleanProperty.of("on");

    public Custom_Carpet_ConnectNSEW(AbstractBlock.Settings settings) {
        super(settings);
        this.setDefaultState(((((this.getDefaultState().with(NORTH, Boolean.valueOf(false))).with(SOUTH, Boolean.valueOf(false))).with(EAST, Boolean.valueOf(false))).with(WEST, Boolean.valueOf(false))).with(ON, Boolean.valueOf(false)));
    }

    public VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext ctx) {
        if ((state.get(ON)).booleanValue()) {
            return VoxelShapes.empty();
        }
        return ShapeUtil.SHAPE_CARPET;
    }

    public float getAmbientOcclusionLightLevel(BlockState state, BlockView world, BlockPos pos) {
        return 1.0f;
    }

    @Override
    public boolean isSideInvisible(BlockState state, BlockState stateFrom, Direction direction) {
        return false;
    }

    @Override
    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(new Property[]{ON, NORTH, SOUTH, WEST, EAST});
    }

    public ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, BlockHitResult hit) {
        ItemStack itemStack = player.getStackInHand(hand);
        if (itemStack.getItem() == Cocricot.MOD_TOOL) {
            boolean isShift = state.get(ON);
            BlockState newState = state.with(ON, Boolean.valueOf(!isShift));
            world.setBlockState(pos, newState, 3);
            return ActionResult.PASS;
        }
        return ActionResult.FAIL;
    }

    @Override
    public BlockState getPlacementState(ItemPlacementContext ctx) {
        World world = ctx.getWorld();
        BlockPos blockPos = ctx.getBlockPos();
        HashMap<Direction, BlockState> surroundingStates = new HashMap<Direction, BlockState>();
        for (Direction dir : Direction.Type.HORIZONTAL) {
            BlockPos neighborPos = blockPos.offset(dir);
            surroundingStates.put(dir, world.getBlockState(neighborPos));
        }
        BlockState resultState = super.getPlacementState(ctx);
        if (ctx.getPlayer() != null && ctx.getPlayer().isSneaking()) {
            resultState = resultState.with(ON, Boolean.valueOf(true));
        }
        for (Map.Entry<Direction, BlockState> entry : surroundingStates.entrySet()) {
            Direction dir = (Direction) entry.getKey();
            BlockState neighborState = (BlockState) entry.getValue();
            resultState = resultState.with(FACING_PROPERTIES.get(dir), Boolean.valueOf(this.canConnect2(neighborState, resultState)));
        }
        return resultState;
    }

    @Override
    public BlockState getStateForNeighborUpdate(BlockState state, Direction direction, BlockState neighborState, WorldAccess world, BlockPos pos, BlockPos neighborPos) {
        if (direction.getAxis().isHorizontal()) {
            return state.with(FACING_PROPERTIES.get(direction), Boolean.valueOf(this.canConnect2(neighborState, state)));
        }
        return super.getStateForNeighborUpdate(state, direction, neighborState, world, pos, neighborPos);
    }

    public boolean canConnect2(BlockState neighborState, BlockState currentState) {
        if (neighborState.getBlock() == currentState.getBlock() && neighborState.contains(ON) && currentState.contains(ON)) {
            return (neighborState.get(ON)).equals(currentState.get(ON));
        }
        return false;
    }

    public void appendTooltip(ItemStack stack, Item.TooltipContext context, List<Text> tooltip, TooltipType options) {
        tooltip.add(Text.translatable("tooltip.cocricot.carpet").formatted(Formatting.GRAY));
        tooltip.add(Text.translatable("tooltip.cocricot.carpet2").formatted(Formatting.GRAY));
        super.appendTooltip(stack, context, tooltip, options);
    }
}

