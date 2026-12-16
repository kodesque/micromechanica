package micromechanica.common.blocks.tiles;

import micromechanica.util.underlay.templates.ModBlockTileBase;
import micromechanica.util.underlay.templates.ModTileEntityBase;
import micromechanica.util.underlay.tiles.TileDataContainer;
import micromechanica.util.underlay.tiles.TileValue;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.world.World;

public class BlockLibraryEntryMarker extends ModBlockTileBase {

    public enum EditingValues {
        COLUMN,
        LINE,
        SIDE,
        OUTER;
    }

    public static final int[] OUTER_COLUMNS = {0, 1, 2, 3, 4};
    public static final int[] OUTER_LINES = {0, 1, 2, 3};

    public static final int[] INNER_COLUMNS = {0, 1};
    public static final int[] INNER_LINES = {0, 1, 2, 3, 4};

    /*
    outer: 5 columns, 4 lines (20 total)
    inner: 2 columns, 5 lines (10 total)
    total: 120 slots
     */

    /*
    down 0, up 1, north 2, south 3, west 4, east 5
    south 0, west 1, north 2, east 3
     */

    //research entries are independent

    public BlockLibraryEntryMarker(String name, Material mat) {
        super(name, mat, TileLibraryEntrySlot.class);
    }

    public boolean onBlockActivated(World worldIn, BlockPos pos, IBlockState state, EntityPlayer playerIn, EnumHand hand, EnumFacing facing, float hitX, float hitY, float hitZ)
    {
        TileLibraryEntrySlot tile = (TileLibraryEntrySlot) worldIn.getTileEntity(pos);
        if (tile == null) return false;

        if (!playerIn.isSneaking()) {
            switch (tile.currentlyEditing) {
                case 0: {
                    if (tile.outer) {
                        tile.column = tile.column + 1 < OUTER_COLUMNS.length ? tile.column + 1 : 0;
                    } else {
                        tile.column = tile.column + 1 < INNER_COLUMNS.length ? tile.column + 1 : 0;
                    }
                    break;
                }
                case 1: {
                    if (tile.outer) {
                        tile.line = tile.line + 1 < OUTER_LINES.length ? tile.line + 1 : 0;
                    } else {
                        tile.line = tile.line + 1 < INNER_LINES.length ? tile.line + 1 : 0;
                    }
                    break;
                }
                case 2: {
                    tile.side = tile.side + 1 <= EnumFacing.values().length ? tile.side + 1 : 0;
                    break;
                }
                case 3: {
                    tile.outer = !tile.outer;
                    break;
                }
            }
        } else {
            tile.currentlyEditing = tile.currentlyEditing + 1 < EditingValues.values().length ? tile.currentlyEditing + 1 : 0;
        }

        playerIn.sendStatusMessage(new TextComponentString("AT: " + EditingValues.values()[tile.currentlyEditing].name() + " COLUMN: " + tile.column + " LINE: " + tile.line + " SIDE: " + EnumFacing.byHorizontalIndex(tile.side) + " OUTER: " + tile.outer), true);
        return true;
    }

    public static class TileLibraryEntrySlot extends ModTileEntityBase {

        int currentlyEditing = 0;

        int column = 0;
        int line = 0;
        int side = 0;
        boolean outer;

        @Override
        public TileDataContainer getContainer() {
            return new TileDataContainer(
                    new TileValue("COLUMN", () -> column, value -> column = (Integer) value),
                    new TileValue("LINE", () -> line, value -> line = (Integer) value),
                    new TileValue("SIDE", () -> side, value -> side = (Integer) value),
                    new TileValue("OUTER", () -> outer, value -> outer = (Boolean) value)
            );
        }
    }
}

