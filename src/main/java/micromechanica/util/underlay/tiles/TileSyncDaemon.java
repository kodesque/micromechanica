package micromechanica.util.underlay.tiles;

import micromechanica.util.underlay.templates.ModTileEntityBase;

import java.util.LinkedHashMap;

public class TileSyncDaemon {

    public static LinkedHashMap<ModTileEntityBase, TileDataContainer> dataSnapshots = new LinkedHashMap<>();

    public static void refresh(ModTileEntityBase tile) {

        TileDataContainer tNew = tile.getContainer();

        if (tNew == null) return;

        if (dataSnapshots.containsKey(tile)) {
            TileDataContainer tOld = dataSnapshots.get(tile);

            if (tOld.pairs.length != tNew.pairs.length) {
                snap(tile, tNew);
                tile.markDirty();
                return;
            }

            for (int i = 0; i < tOld.pairs.length; i++) {
                TileValue oldValue = tOld.pairs[i];
                TileValue newValue = tNew.pairs[i];

                if (!oldValue.name().equals(newValue.name()) || !java.util.Objects.equals(oldValue.get(), newValue.get())) {

                    snap(tile, tNew);
                    tile.markDirty();
                    return;
                }
            }
        } else {
            snap(tile, tNew);
        }

    }

    private static void snap(ModTileEntityBase base, TileDataContainer source) {
        TileValue[] copy = new TileValue[source.pairs.length];

        for (int i = 0; i < source.pairs.length; i++) {
            TileValue value = source.pairs[i];
            copy[i] = new TileValue(value.name(), value.get());
        }

        dataSnapshots.put(base, new TileDataContainer(copy));
    }

    public static void clear() {
        dataSnapshots.clear();
    }

}
