/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.Formatting
 *  net.minecraft.ItemPlacementContext
 *  net.minecraft.ItemStack
 *  net.minecraft.TooltipType
 *  net.minecraft.BlockView
 *  net.minecraft.WorldAccess
 *  net.minecraft.World
 *  net.minecraft.Block
 *  net.minecraft.BlockPos
 *  net.minecraft.Direction
 *  net.minecraft.util.math.Direction.Axis
 *  net.minecraft.Text
 *  net.minecraft.VoxelShape
 *  net.minecraft.BlockState
 *  net.minecraft.state.StateManager.Builder
 *  net.minecraft.BooleanProperty
 *  net.minecraft.Property
 *  net.minecraft.ShapeContext
 *  net.minecraft.block.AbstractBlock.Settings
 *  org.jetbrains.annotations.Nullable
 */
package kiko.cocricot.blocks;

import java.util.List;
import java.util.Objects;
import kiko.cocricot.blocks.Block_ReplaceDouble;
import kiko.cocricot.blocks.util.ShapeUtil;
import net.minecraft.util.Formatting;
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
import net.minecraft.block.AbstractBlock;
import org.jetbrains.annotations.Nullable;

public class Block_ReplaceDouble_OnHalf
extends Block_ReplaceDouble {
    public static final BooleanProperty ON = BooleanProperty.of("on");

    public Block_ReplaceDouble_OnHalf(AbstractBlock.Settings settings) {
        super(settings);
        this.setDefaultState((this.getDefaultState().with(DOUBLE, Boolean.valueOf(false))).with(ON, Boolean.valueOf(false)));
    }

    @Override
    public float getAmbientOcclusionLightLevel(BlockState state, BlockView world, BlockPos pos) {
        return 1.0f;
    }

    @Override
    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(new Property[]{DOUBLE, ON});
    }

    @Override
    public VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext ctx) {
        return ShapeUtil.SHAPE_HALFBOTTOM;
    }

    @Override
    public BlockState getPlacementState(ItemPlacementContext ctx) {
        BlockPos blockPos = ctx.getBlockPos();
        World world = ctx.getWorld();
        BlockState existingState = world.getBlockState(blockPos);
        BlockState superState = super.getPlacementState(ctx);
        BlockState calculatedState = this.calculateBlockState(Objects.requireNonNull(superState), world, blockPos);
        if (existingState.isOf(this)) {
            calculatedState = calculatedState.with(DOUBLE, Boolean.valueOf(true));
        }
        return calculatedState;
    }

    public BlockState getStateForNeighborUpdate(BlockState state, Direction direction, BlockState neighborState, WorldAccess world, BlockPos pos, BlockPos neighborPos) {
        return this.calculateBlockState(state, world, pos);
    }

    private BlockState calculateBlockState(BlockState state, WorldAccess world, BlockPos pos) {
        BlockState belowBlockState = world.getBlockState(pos.down());
        VoxelShape belowShape = belowBlockState.getCollisionShape(world, pos.down());
        double belowShapeMaxY = belowShape.getMax(Direction.Axis.Y);
        boolean isOn = belowShapeMaxY == 0.5;
        return (state.with(ON, Boolean.valueOf(isOn))).with(DOUBLE, (state.get(DOUBLE)));
    }

    @Override
    public boolean canReplace(BlockState state, ItemPlacementContext context) {
        Boolean doubleType = state.get(DOUBLE);
        if (doubleType.booleanValue() || !context.getStack().isOf(this.asItem())) {
            return false;
        }
        return super.canReplace(state, context);
    }

    @Override
    public void appendTooltip(ItemStack stack, Item.TooltipContext context, List<Text> tooltip, TooltipType options) {
        tooltip.add(Text.translatable("tooltip.cocricot.on_half").formatted(Formatting.GRAY));
        super.appendTooltip(stack, context, tooltip, options);
    }
}

