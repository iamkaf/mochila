# Changelog

All notable changes to this project will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

See the full changelog at https://github.com/iamkaf/mochila

## 6.6.0

### Changed

- Ported to Minecraft 26.4.1.

## 6.5.0

### Added

- Added Forge support for Minecraft 26.4.

## 6.4.0

### Changed

- Ported to Minecraft 26.4.

## 6.3.1

### Fixed

- NeoForge 1.21.1: Mochila works with NeoForge 21.1.62 and newer again. 6.3.0 required NeoForge 21.1.268, which launchers don't offer yet.

## 6.3.0

### Changed

- Ported to Minecraft 1.18.2, 1.19.4, 1.20.1, 1.21, 1.21.1, and 1.21.4 through 1.21.10.

## 6.2.1

### Changed

- Backpacks can no longer be put in shulker boxes or bundles.

### Fixed

- Sorting mods can no longer duplicate items or delete a backpack while it is open.
- Sorting mods can no longer put backpacks or shulker boxes into a backpack.

## 6.2.0

### Changed

- Ported to Minecraft 26.3.

## 6.1.1

### Fixed

- Fixed a dedicated-server crash when using quick stash.

## 6.1.0

### Changed

- Ported to Minecraft 1.21.11, 26.1, 26.1.1, 26.1.2, and 26.2.

## 6.0.0

### Added

- Added in-game configuration screens for supported loaders.
- Added **JEI** recipe views for backpack coloring and crafting upgrades on Fabric and NeoForge.
- Added quick stash feedback that shows how many items were moved and which container received them.
- Added configurable quick stash target blocks, with chests, barrels, trapped chests, and copper chest variants enabled by default.

### Changed

- BREAKING: Mochila now requires Konfig for configuration support.
  - Get it from [Modrinth](https://modrinth.com/mod/konfig) or [CurseForge](https://www.curseforge.com/minecraft/mc-mods/konfig)

## 5.0.0

### Changed

- Ported to Minecraft 26.1.

## 4.1.2

### Fixed

- Backpacks and shulker boxes can no longer be moved into backpacks with hotbar swap keys.

## 4.1.1

### Changed

- Backpack tooltips now stay compact unless Shift is held.

## 4.1.0

### Added

- Quick stash support for all copper chest variants.
- Keybind (V) to open the ender backpack.

### Fixed

- Ender backpack shows in the creative tab.

## 4.0.0

### Changed

- Ported to Minecraft 1.21.11.
- Pausing Minecraft Forge support until it supports Gradle 9.

## 3.0.0

### Added

- Added Forge support

### Changed

- Ported to Minecraft 1.21.10

### Removed

- Mochila no longer requires Architectury API

## 2.3.0

### Added

- Ported to Minecraft 1.21.7.

## 2.2.0

### Added

- Ported to Minecraft 1.21.6.

## 2.1.0

### Added

- Chinese (`zh_cn.json`) translations.

## 2.0.1

### Fixed

- Updated Amber to use the new smart tooltip system.

## 2.0.0

### Added

- Ported to Minecraft 1.21.5.

## 1.4.0

### Added

- Second mode for the quick stash feature: “store” and “dump”.

    * **Store**: stores items already in the chest.
    * **Dump**: stores everything.

### Fixed

- Colored shulker boxes can no longer be placed inside backpacks.
- Blacklisted items can no longer be stored in backpacks via the swap offhand hotkey.

## 1.3.2

### Fixed

- Added missing criteria for mod recipes.

## 1.3.1

### Changed

- Made the netherite upgrade cheaper; now uses a regular smithing template upgrade.

## 1.3.0

### Added

- Ported to Minecraft 1.21.4.

## 1.2.2

### Updated

- Russian (`ru_ru.json`) translations.
  Thanks to [@NiTiSon](https://github.com/NiTiSon)!

## 1.2.1

### Added

- Synced backpack open sound with the server.

### Fixed

- Added Amber to the dependencies list.
- Removed unused debug log.

## 1.2.0

### Added

- Ender backpack.
- Quick stash feature.

## 1.1.0-beta.1

### Added

- Russian (`ru_ru.json`) translations.
  Thanks to [@NiTiSon](https://github.com/NiTiSon)!

## 1.0.1-beta.1

### Fixed

- Mod failed to load on 1.21 even though it was compatible.
- Resolved a server-side crash.

## Types of changes

- `Added` for new features.
- `Changed` for changes in existing functionality.
- `Deprecated` for soon-to-be removed features.
- `Removed` for now removed features.
- `Fixed` for any bug fixes.
- `Security` in case of vulnerabilities.
