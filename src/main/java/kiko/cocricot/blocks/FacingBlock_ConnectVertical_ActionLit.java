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
import java.util.Objects;
import kiko.cocricot.blocks.FacingBlock;
import kiko.cocricot.blocks.enums.VerticalEnum;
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
import net.minecraft.world.WorldAccess;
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

public class FacingBlock_ConnectVertical_ActionLit
extends FacingBlock {
    public static final BooleanProperty LIT = Properties.LIT;
    public static final EnumProperty<VerticalEnum> VERTICAL = EnumProperty.of("vertical", VerticalEnum.class);

    public FacingBlock_ConnectVertical_ActionLit(AbstractBlock.Settings settings) {
        super(settings);
        this.setDefaultState(((this.getDefaultState().with(FACING, Direction.NORTH)).with(LIT, Boolean.valueOf(true))).with(VERTICAL, (VerticalEnum.SINGLE)));
    }

    public float getAmbientOcclusionLightLevel(BlockState state, BlockView world, BlockPos pos) {
        return 1.0f;
    }

    @Override
    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(new Property[]{FACING, LIT, VERTICAL});
    }

    @Override
    public BlockState getPlacementState(ItemPlacementContext ctx) {
        World world = ctx.getWorld();
        BlockPos blockpos = ctx.getBlockPos();
        BlockState blockState = super.getPlacementState(ctx);
        return (this.updateVerticalConnection(Objects.requireNonNull(blockState), world, blockpos).with(FACING, ctx.getPlayerLookDirection())).with(LIT, Boolean.valueOf(true));
    }

    public BlockState getStateForNeighborUpdate(BlockState state, Direction direction, BlockState neighborState, WorldAccess world, BlockPos pos, BlockPos neighborPos) {
        if (direction == Direction.DOWN || direction == Direction.UP) {
            return this.updateVerticalConnection(state, world, pos);
        }
        return super.getStateForNeighborUpdate(state, direction, neighborState, world, pos, neighborPos);
    }

    private BlockState updateVerticalConnection(BlockState state, BlockView world, BlockPos pos) {
        boolean connectedAbove = this.canConnect(world.getBlockState(pos.up()), state.getBlock());
        boolean connectedBelow = this.canConnect(world.getBlockState(pos.down()), state.getBlock());
        state = connectedAbove && connectedBelow ? state.with(VERTICAL, (VerticalEnum.MIDDLE)) : (connectedBelow ? state.with(VERTICAL, (VerticalEnum.UPPER)) : (connectedAbove ? state.with(VERTICAL, (VerticalEnum.LOWER)) : state.with(VERTICAL, (VerticalEnum.SINGLE))));
        return state;
    }

    private boolean canConnect(BlockState neighborState, Block block) {
        return neighborState.getBlock() == block;
    }

    public ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, BlockHitResult hit) {
        return HelperUtil.toggleProperty(state, world, pos, player, LIT);
    }

    public void appendTooltip(ItemStack stack, Item.TooltipContext context, List<Text> tooltip, TooltipType options) {
        tooltip.add(Text.translatable("tooltip.cocricot.action_lit").formatted(Formatting.GRAY));
        super.appendTooltip(stack, context, tooltip, options);
    }
}

