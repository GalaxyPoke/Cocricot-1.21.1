/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.objects.Object2IntMap
 *  it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap
 *  net.minecraft.BlockView
 *  net.minecraft.Block
 *  net.minecraft.BlockPos
 *  net.minecraft.class_2349
 *  net.minecraft.Direction
 *  net.minecraft.VoxelShapes
 *  net.minecraft.VoxelShape
 *  net.minecraft.BlockState
 *  net.minecraft.Property
 *  net.minecraft.FenceBlock
 *  net.minecraft.ShapeContext
 *  net.minecraft.block.AbstractBlock.Settings
 */
package kiko.cocricot.blocks;
import net.minecraft.state.property.Properties;

import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import kiko.cocricot.blocks.ConnectNSEWBlock;
import net.minecraft.world.BlockView;
import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.FenceGateBlock;
import net.minecraft.util.math.Direction;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.block.BlockState;
import net.minecraft.state.property.Property;
import net.minecraft.block.FenceBlock;
import net.minecraft.block.ShapeContext;
import net.minecraft.block.AbstractBlock;

public class Custom_Fence
extends ConnectNSEWBlock {
    private final VoxelShape[] cullingShapes;
    protected final VoxelShape[] collisionShapes;
    protected final VoxelShape[] boundingShapes;
    private final Object2IntMap<BlockState> SHAPE_INDEX_CACHE = new Object2IntOpenHashMap();

    public Custom_Fence(AbstractBlock.Settings settings) {
        super(settings);
        this.cullingShapes = this.createShapes(2.0f, 1.0f, 16.0f, 6.0f, 15.0f);
        this.collisionShapes = this.createShapes(2.0f, 2.0f, 24.0f, 0.0f, 24.0f);
        this.boundingShapes = this.createShapes(2.0f, 2.0f, 16.0f, 0.0f, 16.0f);
    }

    public VoxelShape getCullingShape(BlockState state, BlockView world, BlockPos pos) {
        return this.cullingShapes[this.getShapeIndex(state)];
    }

    protected VoxelShape[] createShapes(float radius1, float radius2, float height1, float offset2, float height2) {
        float f = 8.0f - radius1;
        float g = 8.0f + radius1;
        float h = 8.0f - radius2;
        float i = 8.0f + radius2;
        VoxelShape voxelShape = Block.createCuboidShape((double)f, (double)0.0, (double)f, (double)g, (double)height1, (double)g);
        VoxelShape voxelShape2 = Block.createCuboidShape((double)h, (double)offset2, (double)0.0, (double)i, (double)height2, (double)i);
        VoxelShape voxelShape3 = Block.createCuboidShape((double)h, (double)offset2, (double)h, (double)i, (double)height2, (double)16.0);
        VoxelShape voxelShape4 = Block.createCuboidShape((double)0.0, (double)offset2, (double)h, (double)i, (double)height2, (double)i);
        VoxelShape voxelShape5 = Block.createCuboidShape((double)h, (double)offset2, (double)h, (double)16.0, (double)height2, (double)i);
        VoxelShape voxelShape6 = VoxelShapes.union(voxelShape2, voxelShape5);
        VoxelShape voxelShape7 = VoxelShapes.union(voxelShape3, voxelShape4);
        VoxelShape[] voxelShapes = new VoxelShape[]{VoxelShapes.fullCube(), voxelShape3, voxelShape4, voxelShape7, voxelShape2, VoxelShapes.union(voxelShape3, voxelShape2), VoxelShapes.union(voxelShape4, voxelShape2), VoxelShapes.union(voxelShape7, voxelShape2), voxelShape5, VoxelShapes.union(voxelShape3, voxelShape5), VoxelShapes.union(voxelShape4, voxelShape5), VoxelShapes.union(voxelShape7, voxelShape5), voxelShape6, VoxelShapes.union(voxelShape3, voxelShape6), VoxelShapes.union(voxelShape4, voxelShape6), VoxelShapes.union(voxelShape7, voxelShape6)};
        for (int j = 0; j < 16; ++j) {
            voxelShapes[j] = VoxelShapes.union(voxelShape, voxelShapes[j]);
        }
        return voxelShapes;
    }

    public boolean isTransparent(BlockState state, BlockView world, BlockPos pos) {
        return true;
    }

    public VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
        return this.boundingShapes[this.getShapeIndex(state)];
    }

    public VoxelShape onPlaced(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
        return this.collisionShapes[this.getShapeIndex(state)];
    }

    private static int getDirectionMask(Direction dir) {
        return 1 << dir.getHorizontal();
    }

    protected int getShapeIndex(BlockState state) {
        return this.SHAPE_INDEX_CACHE.computeIntIfAbsent(state, statex -> {
            int i = 0;
            if ((statex.get(NORTH)).booleanValue()) {
                i |= Custom_Fence.getDirectionMask(Direction.NORTH);
            }
            if ((statex.get(EAST)).booleanValue()) {
                i |= Custom_Fence.getDirectionMask(Direction.WEST);
            }
            if ((statex.get(SOUTH)).booleanValue()) {
                i |= Custom_Fence.getDirectionMask(Direction.SOUTH);
            }
            if ((statex.get(WEST)).booleanValue()) {
                i |= Custom_Fence.getDirectionMask(Direction.EAST);
            }
            return i;
        });
    }

    @Override
    public boolean canConnect(BlockState state, boolean neighborIsFullSquare, Direction dir) {
        Block block = state.getBlock();
        boolean bl = this.canConnectToFence(state);
        boolean bl2 = block instanceof FenceGateBlock && FenceGateBlock.canWallConnect(state, dir);
        return !!state.isAir() && neighborIsFullSquare || bl || bl2;
    }

    private boolean canConnectToFence(BlockState state) {
        return state.contains(Properties.WATERLOGGED) && state.contains(Properties.HORIZONTAL_FACING) == this.getDefaultState().contains(Properties.HORIZONTAL_FACING);
    }
}

