package micromechanica.util.guidebook;

import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.WorldType;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.gen.structure.template.Template;

import java.util.HashMap;
import java.util.List;

public class BlockAccessLibrary implements IBlockAccess {

    private final IBlockAccess world;
    HashMap<BlockPos, IBlockState> states = new HashMap<>();

    public BlockAccessLibrary(IBlockAccess world, List<Template.BlockInfo> states) {
        this.world = world;

        for (Template.BlockInfo info : states) {
            BlockPos pos = info.pos.add(LibraryRenderer.SHIFT);
            this.states.put(pos, info.blockState);
        }
    }

    //okay so apparently this part is actually important. Sometimes it DOES matter which
    //algorithm you use for looking stuff up and how fast it is
    @Override
    public IBlockState getBlockState(BlockPos pos) {

        return states.get(pos) != null ? states.get(pos) : Blocks.AIR.getDefaultState();
    }

    @Override
    public TileEntity getTileEntity(BlockPos pos) {
        return world.getTileEntity(pos);
    }

    @Override
    public int getCombinedLight(BlockPos pos, int lightValue) {
        return world.getCombinedLight(pos, lightValue);
    }

    @Override
    public boolean isAirBlock(BlockPos pos) {
        return getBlockState(pos).getBlock().isAir(getBlockState(pos), this, pos);
    }

    @Override
    public Biome getBiome(BlockPos pos) {
        return world.getBiome(pos);
    }

    @Override
    public int getStrongPower(BlockPos pos, EnumFacing direction) {
        return world.getStrongPower(pos, direction);
    }

    @Override
    public WorldType getWorldType() {
        return world.getWorldType();
    }

    @Override
    public boolean isSideSolid(BlockPos pos, EnumFacing side, boolean _default) {
        return getBlockState(pos).isSideSolid(this, pos, side);
    }
}
