package micromechanica.blocks;

import micromechanica.common.templates.building.ModBlockSlab;
import net.minecraft.block.Block;
import net.minecraft.block.BlockSlab;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

import javax.annotation.Nullable;
import java.util.List;

public class BlockSlabImaginary extends ModBlockSlab {
    public BlockSlabImaginary(Block parent) {
        super(parent);
    }

    @Override
    @SideOnly(Side.CLIENT)
    public BlockRenderLayer getRenderLayer()
    {
        return BlockRenderLayer.TRANSLUCENT;
    }

    @Override
    public boolean isOpaqueCube(IBlockState state) {
        return false;
    }

    @Override
    public boolean isFullCube(IBlockState state) {
        return false;
    }


    @SideOnly(Side.CLIENT)
    @Override
    public boolean shouldSideBeRendered(IBlockState blockState, IBlockAccess blockAccess, BlockPos pos, EnumFacing side) {
        IBlockState neighborState = blockAccess.getBlockState(pos.offset(side));
        Block neighbor = neighborState.getBlock();

        if (neighbor instanceof BlockImaginary) {
            return false;
        }

        if (neighbor instanceof BlockSlabImaginary) {

            if (side.getAxis().isHorizontal() && neighborState.getValue(HALF).equals(blockState.getValue(HALF))) {
                return false;
            }

            if (side.getAxis().isVertical()){

                return !((neighborState.getValue(HALF) == 2 || neighborState.getValue(HALF) == 1) && blockState.getValue(HALF) == 0);
            }
        }

        return super.shouldSideBeRendered(blockState, blockAccess, pos, side);
    }


    public void addCollisionBoxToList(IBlockState state, World worldIn, BlockPos pos, AxisAlignedBB entityBox, List<AxisAlignedBB> collidingBoxes, @Nullable Entity entityIn, boolean isActualState) {}

    @Override
    public boolean doesSideBlockRendering(IBlockState state, IBlockAccess world, BlockPos pos, EnumFacing face) {
        return false;
    }
}
