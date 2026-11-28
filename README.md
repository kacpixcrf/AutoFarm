# AutoFarm

[![Minecraft](https://img.shields.io/badge/Minecraft-26.1+-0000FF?style=for-the-badge)](https://minecraft.net)
[![Fabric](https://img.shields.io/badge/Fabric-0.16.0+-0000FF?style=for-the-badge)](https://fabricmc.net)
[![Java](https://img.shields.io/badge/Java-25+-0000FF?style=for-the-badge)](https://adoptium.net)
[![License](https://img.shields.io/badge/License-PolyForm_Shield-0000FF?style=for-the-badge)](LICENSE)

Client-side Fabric mod that automatically replants crops and trees after harvesting. Works on any multiplayer server.

---

## What it replants

| Category | Blocks |
|---|---|
| Crops | Wheat, Carrots, Potatoes, Beetroots, Nether Wart, Cocoa, Melon, Pumpkin, Torchflower, Pitcher Plant |
| Overworld trees | Oak, Spruce, Birch, Jungle, Acacia, Dark Oak, Mangrove, Cherry, Poplar (26.3+) |
| Nether trees | Crimson Stem, Warped Stem |
| Saplings | All of the above, if accidentally broken |

Trees and saplings are disabled by default - enable them in the config.

---

## Requirements

[![Fabric API](https://img.shields.io/badge/Fabric_API-required-0000FF?style=for-the-badge)](https://modrinth.com/mod/fabric-api)
[![Mod Menu](https://img.shields.io/badge/Mod_Menu-optional-555555?style=for-the-badge)](https://modrinth.com/mod/modmenu)

- Minecraft 26.1+
- Fabric Loader 0.16.0+
- Fabric API

---

## Usage

Drop the `.jar` into your `mods/` folder. Open config via Mod Menu or by typing `/autofarm`.

- Hold **Shift** while breaking to skip replanting for that action
- In Survival, seeds are consumed from your hotbar
- In Creative, seeds are not consumed

---

## License

[PolyForm Shield 1.0.0](LICENSE) - source available, no competing use.
