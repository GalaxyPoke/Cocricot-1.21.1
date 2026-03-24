package kiko.cocricot.blocks;

import net.minecraft.world.BlockView;
import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.block.BlockState;
import net.minecraft.block.enums.SlabType;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.state.property.DirectionProperty;
import net.minecraft.state.property.EnumProperty;
import net.minecraft.state.property.Property;
import net.minecraft.state.StateManager;
import net.minecraft.block.ShapeContext;
import net.minecraft.block.AbstractBlock;
import net.minecraft.state.property.Properties;

public class Custom_SlideDoorBlock
extends Block {
    public static final DirectionProperty FACING = Properties.HORIZONTAL_FACING;
    public static final BooleanProperty DOUBLE = BooleanProperty.of("double");
    public static final EnumProperty<SlabType> TYPE = Properties.SLAB_TYPE;

    protected static final VoxelShape SOUTH_SLIDE_SHAPE = Block.createCuboidShape(13.0, 0.0, 0.0, 16.0, 16.0, 3.0);
    protected static final VoxelShape NORTH_SLIDE_SHAPE = Block.createCuboidShape(0.0, 0.0, 13.0, 3.0, 16.0, 16.0);
    protected static final VoxelShape WEST_SLIDE_SHAPE = Block.createCuboidShape(13.0, 0.0, 13.0, 16.0, 16.0, 16.0);
    protected static final VoxelShape EAST_SLIDE_SHAPE = Block.createCuboidShape(0.0, 0.0, 0.0, 3.0, 16.0, 3.0);
    protected static final VoxelShape BOTTOM_SHAPE = Block.createCuboidShape(0.0, 0.0, 0.0, 16.0, 16.0, 3.0);
    protected static final VoxelShape TOP_SHAPE = Block.createCuboidShape(0.0, 0.0, 13.0, 16.0, 16.0, 16.0);
    protected static final VoxelShape BOTTOM_NORTH_WEST_CORNER_SHAPE = Block.createCuboidShape(0.0, 0.0, 0.0, 3.0, 16.0, 16.0);

    public Custom_SlideDoorBlock(AbstractBlock.Settings settings) {
        super(settings);
    }

    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(new Property[]{FACING, DOUBLE, TYPE});
    }

    public VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
        Direction direction = state.get(FACING);
        boolean flag = state.get(DOUBLE) == false;
        boolean flag1 = state.get(TYPE) == SlabType.DOUBLE;
        return switch (direction) {
            default -> {
                if (flag) {
                    yield BOTTOM_SHAPE;
                }
                if (flag1) {
                    yield EAST_SLIDE_SHAPE;
                }
                yield NORTH_SLIDE_SHAPE;
            }
            case SOUTH -> {
                if (flag) {
                    yield TOP_SHAPE;
                }
                if (flag1) {
                    yield SOUTH_SLIDE_SHAPE;
                }
                yield EAST_SLIDE_SHAPE;
            }
            case EAST -> {
                if (flag) {
                    yield BOTTOM_SHAPE;
                }
                if (flag1) {
                    yield WEST_SLIDE_SHAPE;
                }
                yield SOUTH_SLIDE_SHAPE;
            }
            case NORTH -> flag ? BOTTOM_NORTH_WEST_CORNER_SHAPE : (flag1 ? NORTH_SLIDE_SHAPE : WEST_SLIDE_SHAPE);
        };
    }
}

