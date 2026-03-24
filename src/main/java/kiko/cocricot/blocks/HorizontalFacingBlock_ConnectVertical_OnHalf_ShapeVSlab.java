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
 *  net.minecraft.EnumProperty
 *  net.minecraft.Property
 *  net.minecraft.ShapeContext
 *  net.minecraft.block.AbstractBlock.Settings
 *  org.jetbrains.annotations.Nullable
 */
package kiko.cocricot.blocks;

import java.util.List;
import java.util.Objects;
import kiko.cocricot.blocks.HorizontalFacingBlock_10f;
import kiko.cocricot.blocks.enums.VerticalEnum;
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
import net.minecraft.state.property.EnumProperty;
import net.minecraft.state.property.Property;
import net.minecraft.block.ShapeContext;
import net.minecraft.block.AbstractBlock;
import org.jetbrains.annotations.Nullable;

public class HorizontalFacingBlock_ConnectVertical_OnHalf_ShapeVSlab
extends HorizontalFacingBlock_10f {
    public static final BooleanProperty ON = BooleanProperty.of("on");
    public static final EnumProperty<VerticalEnum> VERTICAL = EnumProperty.of("vertical", VerticalEnum.class);

    public HorizontalFacingBlock_ConnectVertical_OnHalf_ShapeVSlab(AbstractBlock.Settings settings) {
        super(settings);
        this.setDefaultState(((this.getDefaultState().with(VERTICAL, (VerticalEnum.SINGLE))).with(ON, Boolean.valueOf(false))).with(FACING, Direction.NORTH));
    }

    public VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext ctx) {
        Direction direction = state.get(FACING);
        return switch (direction) {
            default -> ShapeUtil.SHAPE_VSLAB_NORTH;
            case Direction.SOUTH -> ShapeUtil.SHAPE_VSLAB_SOUTH;
            case Direction.EAST -> ShapeUtil.SHAPE_VSLAB_WEST;
            case Direction.WEST -> ShapeUtil.SHAPE_VSLAB_EAST;
        };
    }

    @Override
    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(new Property[]{VERTICAL, ON, FACING});
    }

    @Override
    public BlockState getPlacementState(ItemPlacementContext ctx) {
        World world = ctx.getWorld();
        BlockPos blockpos = ctx.getBlockPos();
        BlockState blockState = super.getPlacementState(ctx);
        return this.calculateBlockState(Objects.requireNonNull(blockState), world, blockpos).with(FACING, ctx.getHorizontalPlayerFacing().getOpposite());
    }

    public BlockState getStateForNeighborUpdate(BlockState state, Direction direction, BlockState neighborState, WorldAccess world, BlockPos pos, BlockPos neighborPos) {
        return this.calculateBlockState(state, world, pos);
    }

    private BlockState calculateBlockState(BlockState state, WorldAccess world, BlockPos pos) {
        boolean connectedBelow;
        Block currentBlock = state.getBlock();
        BlockState aboveBlockState = world.getBlockState(pos.up());
        BlockState belowBlockState = world.getBlockState(pos.down());
        VoxelShape belowShape = belowBlockState.getCollisionShape(world, pos.down());
        double belowShapeMaxY = belowShape.getMax(Direction.Axis.Y);
        boolean isOn = belowShapeMaxY == 0.5;
        boolean connectedAbove = aboveBlockState.getBlock() == currentBlock;
        boolean bl = connectedBelow = belowBlockState.getBlock() == currentBlock;
        VerticalEnum verticalValue = connectedAbove && connectedBelow ? VerticalEnum.MIDDLE : (connectedAbove ? VerticalEnum.LOWER : (connectedBelow ? VerticalEnum.UPPER : VerticalEnum.SINGLE));
        return (state.with(VERTICAL, (verticalValue))).with(ON, Boolean.valueOf(isOn));
    }

    public void appendTooltip(ItemStack stack, Item.TooltipContext context, List<Text> tooltip, TooltipType options) {
        tooltip.add(Text.translatable("tooltip.cocricot.on_half").formatted(Formatting.GRAY));
        super.appendTooltip(stack, context, tooltip, options);
    }
}

