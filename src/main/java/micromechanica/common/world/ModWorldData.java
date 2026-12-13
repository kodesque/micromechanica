package micromechanica.common.world;

import micromechanica.root.Main;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.world.World;
import net.minecraft.world.storage.MapStorage;
import net.minecraft.world.storage.WorldSavedData;

import java.util.ArrayList;
import java.util.UUID;

public class ModWorldData extends WorldSavedData {

    private static final String BEGINNERS_KEY = Main.MODID + "beginners";

    private ArrayList<UUID> beginners = new ArrayList<>();

    public ModWorldData() {
        super(BEGINNERS_KEY);
    }

    public ModWorldData(String name) {
        super(name);
    }

    @Override
    public void readFromNBT(NBTTagCompound nbt) {
        beginners.clear();

        NBTTagList list = nbt.getTagList(BEGINNERS_KEY, 8);

        for (int i = 0; i < list.tagCount(); i++) {
            NBTTagCompound entry = list.getCompoundTagAt(i);
            UUID uuid = entry.getUniqueId("UUID");

            beginners.add(uuid);
        }
    }

    @Override
    public NBTTagCompound writeToNBT(NBTTagCompound nbt) {
        NBTTagList list = new NBTTagList();

        for (UUID uuid : beginners) {
            NBTTagCompound entry = new NBTTagCompound();
            entry.setUniqueId("UUID", uuid);
            list.appendTag(entry);
        }

        nbt.setTag(BEGINNERS_KEY, list);

        return nbt;
    }

    public ArrayList<UUID> getValue() {
        return beginners;
    }

    public void addEntrySmart(UUID entry) {

        if (!doesAlreadyContain(entry)) {
            addEntry(entry);
        }
    }

    public boolean doesAlreadyContain(UUID entry) {

        for (UUID id : beginners) {
            if (id.equals(entry)) {
                return true;
            }
        }

        return false;
    }

    public void addEntry(UUID entry) {
        beginners.add(entry);
        markDirty();
    }

    public void removeEntry(String entry) {
        beginners.remove(entry);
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
