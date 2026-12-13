package micromechanica.common.templates.building;


import micromechanica.common.templates.ModBlockBase;
import net.minecraft.block.Block;
import net.minecraft.block.BlockSlab;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

import java.util.Random;

public abstract class ModBlockSlab extends ModBlockBase {

    public static final PropertyInteger HALF = PropertyInteger.create("half", 0, 2);

    protected static final AxisAlignedBB AABB_BOTTOM_HALF = new AxisAlignedBB(0.0D, 0.0D, 0.0D, 1.0D, 0.5D, 1.0D);

    protected static final AxisAlignedBB AABB_TOP_HALF = new AxisAlignedBB(0.0D, 0.5D, 0.0D, 1.0D, 1.0D, 1.0D);

    private final Block parent;

    public ModBlockSlab(Block parent) {
        super("slab_" + parent.getRegistryName().getPath(), parent.getMaterial(parent.getDefaultState()));

        this.parent = parent;
    }

    public Block getParent() {
        return parent;
    }

    @Override
    public AxisAlignedBB getBoundingBox(IBlockState state, IBlockAccess source, BlockPos pos) {
        int half = state.getValue(HALF);

        switch (half) {
            case 0:
                return AABB_BOTTOM_HALF;
            case 1:
                return AABB_TOP_HALF;
            default:
                return FULL_BLOCK_AABB;
        }
    }

    @Override
    public boolean isTopSolid(IBlockState state) {
        return state.getValue(HALF) != 0;
    }

    @Override
    public BlockFaceShape getBlockFaceShape(IBlockAccess worldIn, IBlockState state, BlockPos pos, EnumFacing face) {
        int half = state.getValue(HALF);

        if (half == 2) {
            return BlockFaceShape.SOLID;
        }

        if (half == 1 && face == EnumFacing.UP) {
            return BlockFaceShape.SOLID;
        }

        if (half == 0 && face == EnumFacing.DOWN) {
            return BlockFaceShape.SOLID;
        }

        return BlockFaceShape.UNDEFINED;
    }

    @Override
    public boolean isOpaqueCube(IBlockState state) {
        return state.getValue(HALF) == 2;
    }

    @Override
    public boolean isFullCube(IBlockState state) {
        return state.getValue(HALF) == 2;
    }

    @Override
    public boolean doesSideBlockRendering(IBlockState state, IBlockAccess world, BlockPos pos, EnumFacing face) {
        if (net.minecraftforge.common.ForgeModContainer.disableStairSlabCulling) {
            return super.doesSideBlockRendering(state, world, pos, face);
        }

        int half = state.getValue(HALF);

        if (half == 2) {
            return true;
        }

        return (half == 1 && face == EnumFacing.UP) || (half == 0 && face == EnumFacing.DOWN);
    }

    @Override
    public boolean onBlockActivated(World world, BlockPos pos, IBlockState state, EntityPlayer player, EnumHand hand, EnumFacing side, float hitX, float hitY, float hitZ) {
        ItemStack stack = player.getHeldItem(hand);

        if (stack.getItem() != Item.getItemFromBlock(this)) {
            return false;
        }

        int half = state.getValue(HALF);

        boolean merge = (half == 0 && side == EnumFacing.UP) || (half == 1 && side == EnumFacing.DOWN);

        if (!merge) {
            return false;
        }

        if (!world.isRemote) {
            world.setBlockState(pos, state.withProperty(HALF, 2), 3);

            if (!player.capabilities.isCreativeMode) {
                stack.shrink(1);
            }
        }

        return true;
    }

    @Override
    public IBlockState getStateForPlacement(World worldIn, BlockPos pos, EnumFacing facing, float hitX, float hitY, float hitZ, int meta, EntityLivingBase placer) {

        IBlockState state = getDefaultState();

        int half = facing != EnumFacing.DOWN && (facing == EnumFacing.UP || hitY <= 0.5D) ? 0 : 1;

        return state.withProperty(HALF, half);
    }

    @Override
    public int quantityDropped(Random random) {
        return 1;
    }

    @Override
    @SideOnly(Side.CLIENT)
    public boolean shouldSideBeRendered(IBlockState blockState, IBlockAccess blockAccess, BlockPos pos, EnumFacing side) {
        if (blockState.getValue(HALF) == 2) {
            return super.shouldSideBeRendered(blockState, blockAccess, pos, side);
        }

        if (side != EnumFacing.UP && side != EnumFacing.DOWN
                && !super.shouldSideBeRendered(blockState, blockAccess, pos, side)) {
            return false;
        }

        return super.shouldSideBeRendered(blockState, blockAccess, pos, side);
    }

    @Override
    protected BlockStateContainer createBlockState() {
        return new BlockStateContainer(this, HALF);
    }

    @Override
    public IBlockState getStateFromMeta(int meta) {
        return getDefaultState().withProperty(HALF, meta & 3);
    }

    @Override
    public int getMetaFromState(IBlockState state) {
        return state.getValue(HALF);
    }
}

