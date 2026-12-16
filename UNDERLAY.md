# Current features of Underlay

---

"Integrated library", a set of helpers and wrappers designed to be
seamlessly transferable (copy-paste) between different projects of
mine.

---

### BlockStates (.blockstates)

- List of commonly used states for a centralized access
- Under-the-hood Serde for BlockStates

### Capabilities (.capabilities)

- Template capability with a set of basic arithmetic operations
- Universal capability provider

### Datagen (.datagen)

- Automated generation of .json files. Works for blocks/items (blockstates/block models/item models) and sounds.json

### Network (.network)

### Templates (.templates)

### Shaders (.shaders)
- Accessor/helper for working with vanilla Super Secret Settings shaders

### Tiles (.tiles)
- Automated background Dirty-Flagging of TileEntities
- Under-the-hood Serde for arbitrary fields in TileEntities

### Other (.underlay)
- Universal type-safe NBT manager for centralized constant based NBTTagCompound mutation
- Translation manager for centralized constant-based ResourceLocation and TextComponentTranslation calls
- Reflection helper for one-line access transformers

### Eye-candy (.eyecandy)
- Fireworks launch upon advancements completion
- Item tooltip display for technical information (class, oreDict etc.) and old-style translation keys