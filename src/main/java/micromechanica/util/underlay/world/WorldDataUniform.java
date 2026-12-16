package micromechanica.util.underlay.world;

import micromechanica.root.Main;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.world.World;
import net.minecraft.world.storage.MapStorage;
import net.minecraft.world.storage.WorldSavedData;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class WorldDataUniform extends WorldSavedData {

    private static final String DATA_KEY = Main.MODID + ".uniform";

    public enum DataKey {
        BEGINNERS
    }

    private Map<DataKey, Object> modWorldData = new HashMap<>();

    public WorldDataUniform() {
        super(DATA_KEY);
    }

    public WorldDataUniform(String name) {
        super(name);
    }

    @Override
    public void readFromNBT(NBTTagCompound nbt) {
        modWorldData.clear();

        NBTTagCompound entries = nbt.getCompoundTag(DATA_KEY);

        for (String key : entries.getKeySet()) {
            DataKey dataKey;

            try {
                dataKey = DataKey.valueOf(key);
            } catch (IllegalArgumentException e) {
                continue;
            }

            NBTTagCompound entry = entries.getCompoundTag(key);
            String type = entry.getString("Type");

            switch (type) {
                case "String":
                    modWorldData.put(dataKey, entry.getString("Value"));
                    break;

                case "Integer":
                    modWorldData.put(dataKey, entry.getInteger("Value"));
                    break;

                case "Boolean":
                    modWorldData.put(dataKey, entry.getBoolean("Value"));
                    break;

                case "Long":
                    modWorldData.put(dataKey, entry.getLong("Value"));
                    break;

                case "UUID":
                    modWorldData.put(dataKey, entry.getUniqueId("Value"));
                    break;

                case "ArrayList":
                    ArrayList<Object> list = new ArrayList<>();
                    NBTTagList nbtList = entry.getTagList("Value", 10);

                    for (int i = 0; i < nbtList.tagCount(); i++) {
                        NBTTagCompound element = nbtList.getCompoundTagAt(i);

                        switch (element.getString("Type")) {
                            case "UUID":
                                list.add(element.getUniqueId("Value"));
                                break;
                            case "String":
                                list.add(element.getString("Value"));
                                break;
                            case "Integer":
                                list.add(element.getInteger("Value"));
                                break;
                        }
                    }

                    modWorldData.put(dataKey, list);
                    break;
            }
        }
    }

    @Override
    public NBTTagCompound writeToNBT(NBTTagCompound nbt) {
        NBTTagCompound entries = new NBTTagCompound();

        for (Map.Entry<DataKey, Object> entry : modWorldData.entrySet()) {
            NBTTagCompound tag = new NBTTagCompound();
            Object value = entry.getValue();

            if (value instanceof String) {
                tag.setString("Type", "String");
                tag.setString("Value", (String) value);

            } else if (value instanceof Integer) {
                tag.setString("Type", "Integer");
                tag.setInteger("Value", (Integer) value);

            } else if (value instanceof Boolean) {
                tag.setString("Type", "Boolean");
                tag.setBoolean("Value", (Boolean) value);

            } else if (value instanceof Long) {
                tag.setString("Type", "Long");
                tag.setLong("Value", (Long) value);

            } else if (value instanceof UUID) {
                tag.setString("Type", "UUID");
                tag.setUniqueId("Value", (UUID) value);

            } else if (value instanceof ArrayList) {
                tag.setString("Type", "ArrayList");

                NBTTagList list = new NBTTagList();

                for (Object element : (ArrayList<?>) value) {
                    NBTTagCompound elementTag = new NBTTagCompound();

                    if (element instanceof UUID) {
                        elementTag.setString("Type", "UUID");
                        elementTag.setUniqueId("Value", (UUID) element);

                    } else if (element instanceof String) {
                        elementTag.setString("Type", "String");
                        elementTag.setString("Value", (String) element);

                    } else if (element instanceof Integer) {
                        elementTag.setString("Type", "Integer");
                        elementTag.setInteger("Value", (Integer) element);
                    }

                    list.appendTag(elementTag);
                }

                tag.setTag("Value", list);
            } else {
                continue;
            }

            entries.setTag(entry.getKey().name(), tag);
        }

        nbt.setTag(DATA_KEY, entries);

        return nbt;
    }

    public void setValue(DataKey key, Object value) {
        modWorldData.put(key, value);
        markDirty();
    }

    public Object getValue(DataKey key) {
        return modWorldData.get(key);
    }

    public void removeValue(DataKey key) {
        modWorldData.remove(key);
        markDirty();
    }

    public boolean hasValue(DataKey key) {
        return modWorldData.containsKey(key);
    }

    public static WorldDataUniform get(World world) {
        MapStorage storage = world.getMapStorage();

        WorldDataUniform data = (WorldDataUniform) storage.getOrLoadData(
                WorldDataUniform.class, DATA_KEY
        );

        if (data == null) {
            data = new WorldDataUniform();
            storage.setData(DATA_KEY, data);
        }

        return data;
    }
}

