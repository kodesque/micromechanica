package micromechanica.util.underlay.templates;

import micromechanica.util.underlay.tiles.TileSyncDaemon;
import micromechanica.util.underlay.tiles.TileDataContainer;
import micromechanica.util.underlay.tiles.TileDataManager;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.ITickable;

public abstract class ModTileEntityBase extends TileEntity implements ITickable {

    protected ModTileEntityBase() {}

    @Override
    public void update() {
        if (this.world == null || this.world.isRemote) return;

        if (this.world.getTotalWorldTime() % 20 == 0) {
            TileSyncDaemon.refresh(this);
        }
    }

    @Override
    public NBTTagCompound writeToNBT(NBTTagCompound compound) {
        super.writeToNBT(compound);
        return TileDataManager.serializeData(this, compound);
    }

    @Override
    public void readFromNBT(NBTTagCompound compound) {
        super.readFromNBT(compound);
        TileDataManager.deserializeData(this, compound);
    }

    @Override
    public void onChunkUnload() {
        super.onChunkUnload();
        TileSyncDaemon.dataSnapshots.remove(this);
    }

    @Override
    public void invalidate() {
        super.invalidate();
        TileSyncDaemon.dataSnapshots.remove(this);
    }

    public abstract TileDataContainer getContainer();

}
