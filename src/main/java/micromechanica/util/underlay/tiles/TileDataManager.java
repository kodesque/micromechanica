package micromechanica.util.underlay.tiles;

import micromechanica.util.underlay.templates.ModTileEntityBase;
import net.minecraft.nbt.NBTTagCompound;

public class TileDataManager {

    public static NBTTagCompound serializeData(ModTileEntityBase from, NBTTagCompound to) {

        for (TileValue value : from.getContainer().pairs) {
            Object object = value.get();

            if (object instanceof Byte) {
                to.setByte(value.name(), (Byte) object);
            } else if (object instanceof Short) {
                to.setShort(value.name(), (Short) object);
            } else if (object instanceof Integer) {
                to.setInteger(value.name(), (Integer) object);
            } else if (object instanceof Long) {
                to.setLong(value.name(), (Long) object);
            } else if (object instanceof Float) {
                to.setFloat(value.name(), (Float) object);
            } else if (object instanceof Double) {
                to.setDouble(value.name(), (Double) object);
            } else if (object instanceof Boolean) {
                to.setBoolean(value.name(), (Boolean) object);
            } else if (object instanceof String) {
                to.setString(value.name(), (String) object);
            }
        }

        return to;
    }

    public static void deserializeData(ModTileEntityBase to, NBTTagCompound from) {

        for (TileValue value : to.getContainer().pairs) {
            Object object = value.get();

            if (object instanceof Byte) {
                value.set(from.getByte(value.name()));
            } else if (object instanceof Short) {
                value.set(from.getShort(value.name()));
            } else if (object instanceof Integer) {
                value.set(from.getInteger(value.name()));
            } else if (object instanceof Long) {
                value.set(from.getLong(value.name()));
            } else if (object instanceof Float) {
                value.set(from.getFloat(value.name()));
            } else if (object instanceof Double) {
                value.set(from.getDouble(value.name()));
            } else if (object instanceof Boolean) {
                value.set(from.getBoolean(value.name()));
            } else if (object instanceof String) {
                value.set(from.getString(value.name()));
            }
        }
    }

}
