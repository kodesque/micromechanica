package micromechanica.common.world;

import micromechanica.root.Main;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.world.World;
import net.minecraft.world.storage.MapStorage;
import net.minecraft.world.storage.WorldSavedData;

import java.util.ArrayList;
import java.util.UUID;

public class ModWorldData extends WorldSavedData {

    private static final String BEGINNERS_KEY = Main.MODID + "beginners";

    private ArrayList<UUID> begginers = new ArrayList<>();

    public ModWorldData() {
        super(BEGINNERS_KEY);
    }

    public ModWorldData(String name) {
        super(name);
    }

    @Override
    public void readFromNBT(NBTTagCompound nbt) {
        begginers.clear();

        NBTTagList list = nbt.getTagList(BEGINNERS_KEY, 8);

        for (int i = 0; i < list.tagCount(); i++) {
            NBTTagCompound entry = list.getCompoundTagAt(i);
            UUID uuid = entry.getUniqueId("UUID");

            begginers.add(uuid);
        }
    }

    @Override
    public NBTTagCompound writeToNBT(NBTTagCompound nbt) {
        NBTTagList list = new NBTTagList();

        for (UUID uuid : begginers) {
            NBTTagCompound entry = new NBTTagCompound();
            entry.setUniqueId("UUID", uuid);
            list.appendTag(entry);
        }

        nbt.setTag(BEGINNERS_KEY, list);

        return nbt;
    }

    public ArrayList<UUID> getValue() {
        return begginers;
    }

    public void addEntrySmart(UUID entry) {

        if (!doesAlreadyContain(entry)) {
            addEntry(entry);
        }
    }

    public boolean doesAlreadyContain(UUID entry) {

        for (UUID id : begginers) {
            if (id.equals(entry)) {
                return true;
            }
        }

        return false;
    }

    public void addEntry(UUID entry) {
        begginers.add(entry);
        markDirty();
    }

    public void removeEntry(String entry) {
        begginers.remove(entry);
        markDirty();
    }

    public static ModWorldData get(World world) {
        MapStorage storage = world.getMapStorage();

        ModWorldData data = (ModWorldData) storage.getOrLoadData(
                ModWorldData.class, BEGINNERS_KEY
        );

        if (data == null) {
            data = new ModWorldData();
            storage.setData(BEGINNERS_KEY, data);
        }

        return data;
    }

}
