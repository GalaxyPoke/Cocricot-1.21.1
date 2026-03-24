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
 *  net.minecraft.Text
 *  net.minecraft.VoxelShape
 *  net.minecraft.BlockState
 *  net.minecraft.state.StateManager.Builder
 *  net.minecraft.EnumProperty
 *  net.minecraft.Property
 *  net.minecraft.ShapeContext
 *  net.minecraft.block.AbstractBlock.Settings
 *  org.jetbrains.annotations.Nullable
 */
package kiko.cocricot.blocks;

import java.util.List;
import java.util.Objects;
import kiko.cocricot.blocks.ConnectHorizontalBlock;
import kiko.cocricot.blocks.Custom_Sofa_ConnectHorizontal;
import kiko.cocricot.blocks.Custom_Sofa_ConnectHorizontalB;
import kiko.cocricot.blocks.Custom_Sofa_Slipper;
import kiko.cocricot.blocks.HorizontalFacingBlock;
import kiko.cocricot.blocks.enums.HorizontalEnum;
import kiko.cocricot.blocks.enums.SofaEnum;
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
import net.minecraft.state.property.EnumProperty;
import net.minecraft.state.property.Property;
import net.minecraft.block.ShapeContext;
import net.minecraft.block.AbstractBlock;
import org.jetbrains.annotations.Nullable;

public class HorizontalFacingBlock_OnSofa_ShapeHalfBottom
extends HorizontalFacingBlock {
    public static final EnumProperty<SofaEnum> SOFA = EnumProperty.of("sofa", SofaEnum.class);

    public HorizontalFacingBlock_OnSofa_ShapeHalfBottom(AbstractBlock.Settings settings) {
        super(settings);
        this.setDefaultState((this.getDefaultState().with(FACING, Direction.NORTH)).with(SOFA, (SofaEnum.NONE)));
    }

    public VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext ctx) {
        return ShapeUtil.SHAPE_HALFBOTTOM;
    }

    @Override
    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(new Property[]{FACING, SOFA});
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
        BlockState belowBlockState = world.getBlockState(pos.down());
        Block belowBlock = belowBlockState.getBlock();
        Class<?> belowBlockClass = belowBlock.getClass();
        SofaEnum sofaValue = null;
        if (belowBlockClass == Custom_Sofa_Slipper.class) {
            sofaValue = SofaEnum.SLIPPER;
        } else if (belowBlockClass == Custom_Sofa_ConnectHorizontal.class) {
            sofaValue = this.getSofaValue(belowBlockState, SofaEnum.SINGLE_B, SofaEnum.LEFT_B, SofaEnum.BOTH_B, SofaEnum.RIGHT_B);
        } else if (belowBlockClass == Custom_Sofa_ConnectHorizontalB.class) {
            sofaValue = this.getSofaValue(belowBlockState, SofaEnum.SINGLE_A, SofaEnum.LEFT_A, SofaEnum.BOTH_A, SofaEnum.RIGHT_A);
        }
        if (sofaValue != null) {
            return state.with(SOFA, (sofaValue));
        }
        return state.with(SOFA, (SofaEnum.NONE));
    }

    private SofaEnum getSofaValue(BlockState blockState, SofaEnum singleValue, SofaEnum leftValue, SofaEnum middleValue, SofaEnum rightValue) {
        HorizontalEnum horizontalProperty;
        if (blockState.getProperties().contains(ConnectHorizontalBlock.HORIZONTAL) && (horizontalProperty = (HorizontalEnum)(blockState.get(ConnectHorizontalBlock.HORIZONTAL))) != null) {
            return switch (horizontalProperty) {
                default -> throw new IncompatibleClassChangeError();
                case HorizontalEnum.SINGLE -> singleValue;
                case HorizontalEnum.LEFT -> leftValue;
                case HorizontalEnum.MIDDLE -> middleValue;
                case HorizontalEnum.RIGHT -> rightValue;
            };
        }
        return null;
    }

    public void appendTooltip(ItemStack stack, Item.TooltipContext context, List<Text> tooltip, TooltipType options) {
        tooltip.add(Text.translatable("tooltip.cocricot.on_sofa").formatted(Formatting.GRAY));
        super.appendTooltip(stack, context, tooltip, options);
    }
}

