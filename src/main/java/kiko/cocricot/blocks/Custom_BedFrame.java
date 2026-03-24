/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.Entity
 *  net.minecraft.LivingEntity
 *  net.minecraft.PlayerEntity
 *  net.minecraft.ItemPlacementContext
 *  net.minecraft.ItemStack
 *  net.minecraft.BlockView
 *  net.minecraft.World
 *  net.minecraft.Blocks
 *  net.minecraft.Block
 *  net.minecraft.BlockPos
 *  net.minecraft.Direction
 *  net.minecraft.BlockMirror
 *  net.minecraft.BlockRotation
 *  net.minecraft.BlockEntity
 *  net.minecraft.BlockState
 *  net.minecraft.state.StateManager.Builder
 *  net.minecraft.Properties
 *  net.minecraft.DirectionProperty
 *  net.minecraft.EnumProperty
 *  net.minecraft.Property
 *  net.minecraft.WorldView
 *  net.minecraft.block.AbstractBlock.Settings
 *  org.jetbrains.annotations.Nullable
 */
package kiko.cocricot.blocks;

import kiko.cocricot.blocks.enums.BedFrameEnum;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.item.ItemStack;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import net.minecraft.block.Blocks;
import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.BlockMirror;
import net.minecraft.util.BlockRotation;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.BlockState;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.Properties;
import net.minecraft.state.property.DirectionProperty;
import net.minecraft.state.property.EnumProperty;
import net.minecraft.state.property.Property;
import net.minecraft.world.WorldView;
import net.minecraft.block.AbstractBlock;
import org.jetbrains.annotations.Nullable;

public class Custom_BedFrame
extends Block {
    public static final DirectionProperty FACING = Properties.HORIZONTAL_FACING;
    public static final EnumProperty<BedFrameEnum> PART = EnumProperty.of("part", BedFrameEnum.class);

    public Custom_BedFrame(AbstractBlock.Settings settings) {
        super(settings);
        this.setDefaultState((this.getDefaultState().with(FACING, Direction.NORTH)).with(PART, (BedFrameEnum.CENTER)));
    }

    public float getAmbientOcclusionLightLevel(BlockState state, BlockView world, BlockPos pos) {
        return 1.0f;
    }

    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(new Property[]{PART, FACING});
    }

    public BlockState getPlacementState(ItemPlacementContext ctx) {
        Direction direction = ctx.getHorizontalPlayerFacing().getOpposite();
        BlockPos pos = ctx.getBlockPos();
        if (this.canPlaceAt((WorldView)ctx.getWorld(), pos, direction)) {
            return this.getDefaultState().with(FACING, direction);
        }
        return null;
    }

    private boolean canPlaceAt(WorldView world, BlockPos pos, Direction facing) {
        return pos.getY() < world.getTopY() - 1 && world.getBlockState(pos).isReplaceable() && world.getBlockState(pos.offset(facing)).isReplaceable() && world.getBlockState(pos.offset(facing.getOpposite())).isReplaceable() && world.getBlockState(pos.offset(facing).offset(facing.rotateYCounterclockwise())).isReplaceable() && world.getBlockState(pos.offset(facing.getOpposite()).offset(facing.rotateYCounterclockwise())).isReplaceable();
    }

    private void setBlockAt(World world, BlockPos pos, Direction facing, BedFrameEnum part) {
        if (part != BedFrameEnum.CENTER) {
            world.setBlockState(pos, (this.getDefaultState().with(PART, (part))).with(FACING, facing), 3);
        }
    }

    public void onPlaced(World world, BlockPos pos, BlockState state, LivingEntity placer, ItemStack itemStack) {
        Direction facing = placer.getHorizontalFacing().getOpposite();
        this.setBlockAt(world, pos.offset(facing), facing, BedFrameEnum.FRONT);
        this.setBlockAt(world, pos.offset(facing.getOpposite()), facing, BedFrameEnum.BACK);
        this.setBlockAt(world, pos.offset(facing).offset(facing.rotateYCounterclockwise()), facing, BedFrameEnum.FRONTR);
        this.setBlockAt(world, pos.offset(facing.getOpposite()).offset(facing.rotateYCounterclockwise()), facing, BedFrameEnum.BACKR);
        this.setBlockAt(world, pos, facing, BedFrameEnum.CENTER);
    }

    public BlockState onBreak(World world, BlockPos pos, BlockState state, PlayerEntity player) {
        if (!world.isClient) {
            if (player.isCreative()) {
                Custom_BedFrame.onBreakInCreative(world, pos, state, player);
            } else {
                Custom_BedFrame.dropStacks(state, world, pos, null, (Entity)player, (ItemStack)player.getMainHandStack());
            }
        }
        return super.onBreak(world, pos, state, player);
    }

    public void afterBreak(World world, PlayerEntity player, BlockPos pos, BlockState state, @Nullable BlockEntity blockEntity, ItemStack tool) {
        super.afterBreak(world, player, pos, Blocks.AIR.getDefaultState(), blockEntity, tool);
    }

    protected static void onBreakInCreative(World world, BlockPos pos, BlockState state, PlayerEntity player) {
        Direction facing = state.get(FACING);
        BedFrameEnum part = (BedFrameEnum)(state.get(PART));
        BlockPos centerPos = Custom_BedFrame.getCenterPos(pos, facing, part);
        Custom_BedFrame.destroyBlocks(world, centerPos, facing);
        world.syncWorldEvent(player, 2001, pos, Block.getRawIdFromState(state));
    }

    private static BlockPos getCenterPos(BlockPos pos, Direction facing, BedFrameEnum part) {
        return switch (part) {
            case BedFrameEnum.FRONT -> pos.offset(facing.getOpposite());
            case BedFrameEnum.BACK -> pos.offset(facing);
            case BedFrameEnum.FRONTR -> pos.offset(facing.getOpposite()).offset(facing.rotateYClockwise());
            case BedFrameEnum.BACKR -> pos.offset(facing).offset(facing.rotateYClockwise());
            default -> pos;
        };
    }

    private static void destroyBlocks(World world, BlockPos centerPos, Direction facing) {
        world.removeBlock(centerPos, false);
        world.removeBlock(centerPos.offset(facing), false);
        world.removeBlock(centerPos.offset(facing.getOpposite()), false);
        world.removeBlock(centerPos.offset(facing).offset(facing.rotateYCounterclockwise()), false);
        world.removeBlock(centerPos.offset(facing.getOpposite()).offset(facing.rotateYCounterclockwise()), false);
    }

    public BlockState rotate(BlockState state, BlockRotation rotation) {
        return state.with(FACING, rotation.rotate(state.get(FACING)));
    }

    public BlockState mirror(BlockState state, BlockMirror mirror) {
        if (mirror == BlockMirror.NONE) {
            return state;
        }
        return state.with(FACING, mirror.apply(state.get(FACING)));
    }
}

