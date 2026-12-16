# Micromechanica Changelog

## 0.0.6-ALPHA

---

### Added:
- "Logical" library structure for actually storing the entry positions
- "Entry marker" block for organizing the 3D space entry management
- Blur shader on library's disappearance
- TileEntity basic class; automatic TileEntity detection/registration
- TileEntity automatic data serialization/deserealization
- Universal WorldData handler

### Changed:
- "Foundation" -> "Underlay"
- Moved finished utility classes to .underlay
- Summoning the library now requires pressing ctrl + right click

### Fixed:
- Library summoning logic suppressing any status information shown to player

### Removed:

## 0.0.5-ALPHA

---

### Added:
- Guidebook with advanced render
- Imaginary blocks
- Basic advancements
- (ShaderHelper) universal amplification method
- Reflection handler

### Changed:
- Red Potion -> Black Sugar
- Rewrote ModBlockSlab implementation: combined HalfSlab and DoubleSlab, merged ItemSlab functionality; removed type support; now registered by
- providing parent block;

### Fixed:
- Advancement granting packets spam
- ItemBlocks being added to the creative tab twice

## 0.0.4-ALPHA

---

### Added:
- "Introductory item" to help people begin with mod progression
- Haywire potion effect (fancy visuals for the introductory item)
- Fireworks upon advancement completion
- Super Secret Settings shader handler

## 0.0.3-ALPHA

---

### Added:
- Extended tooltips
- Config handler

## 0.0.2-ALPHA

---

### Added:
- Charge capability (energy type), to be used instead of FE in the native machines

### Fixed:
- Capabilities not being attached to the machines
- (Crash) recipe handling, mouse interaction handling, capability handling

### Changed:
- Material names
- Merged both Charge and Crafting Progress into uniform provider

## 0.0.1-ALPHA

---

### Added:
- Crafting recipes for all starter tools
- Textures for all starter tools
- Correct handling for virtual items

### Fixed:
- (Startup crash) Machine recipe manager referencing storages before they are added
- (Startup crash) Machine recipe factory looping on itself
- Machines being stackable
- Virtual items being added to creative tab

### Changed:
- Moved tooltip handling from machines to general items
- Moved uniform packets / capabilities to Foundation
- Sorted the en_us.lang

---
## Log start

---