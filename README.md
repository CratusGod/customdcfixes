# Custom DawnCraft Fixes (1.18.2)

Split into two jars so friends do not need to update their client to join your server:

1. **`customdcfixes-1.2.3.jar` (`client-fixes/`)** — Client-side fixes bundle:
   - `SteelWhirlwindSkillMixin`: guards null `CHARGING_POWER` in Epic Fight's `SteelWhirlwindSkill.getChargingPower`.
   - `WOMAnimationsMixin`: prevents Weapons of Miracles player-only animations from running on non-player entities.
   - `CloudChestScreenMixin`: overrides `mouseReleased` (`m_6348_`), guards `mouseDragged` (`m_7979_`) with GLFW mouse button state, and resets `scrolling` on close (`m_7379_`) so Cloud Storage's scrollbar stops latching onto clicks outside the GUI.
   - `StorageContainerMenuBaseMixin`: guards `getMemorizedStackInSlot` and `getSlotFilterItem` with `isStorageInventorySlot` so memorized/filtered slot overlays from slots hidden by Tank/Battery upgrades never render inside player inventory or upgrade slots.
   - `LootRuleMixin` + `LootControllerMixin` + `ReforgingScreenMixin` + `AbstractContainerScreenAccessor`: sorts Apotheosis affixes deterministically by ID, preserves insertion order via `LinkedHashSet`, and checks the synced server reforge seed in `ReforgingScreen.shouldRecompute` so Reforging Table previews match server rolls.
   - Registers `IExtensionPoint.DisplayTest.IGNORE_ALL_VERSION` so clients can still connect without matching versions.

2. **`customdcfixes-server-1.2.6.jar` (`server-fixes/`)** — Server-side-only fixes bundle:
   - `CloudChestMenuMixin` + `VirtualCloudContainer`: wraps each player's open `CloudChestMenu` container on the server in a per-menu virtual index mapping so searching in a shared Static Cloud Chest never mutates or reorders the shared `SimpleContainer` for other players, and guards `matchesSearch` server-side tooltip lookups (e.g. Epic Fight `UchigatanaItem.tooltipExpand`).
   - `LootRuleMixin` + `LootControllerMixin` (skipped automatically if `customdcfixes` is also loaded): matches client-side deterministic Apotheosis affix ordering and `LinkedHashSet` insertion order so server reforging matches client previews.
   - `FeedingUpgradeWrapperMixin`: backports Sophisticated Core commit `7461e2e` (`1.20.1-0.6.35`) so the feeding upgrade eats a count-1 copy and returns bowls/bottles into the backpack first instead of the player's inventory.
   - `ConquerorHakiSkillMixin`: prevents accidental Conqueror's Haki blasts from Epic Sanji (`efmpirates`) by requiring Epic Fight Battle Mode and a held combat weapon in the main hand.
   - `AgeHandlerMixin`: exempts Apotheosis spawners upgraded with a Dragon Egg (`ignoresConditions`) from Ageing Spawners' countdown and removal, while all other natural and player-placed spawners continue to expire normally.
   - Registers `IExtensionPoint.DisplayTest.IGNORE_ALL_VERSION` so players can join without installing this jar on their client.

## Installation
- **Client (`mods/`):** replace older `customdcfixes-*.jar` with `customdcfixes-1.2.3.jar`.
- **Dedicated Server (`mods/`):** drop in `customdcfixes-server-1.2.6.jar` (remove older `customdcfixes-server-*.jar`, `cloudstorage-serverfix-*.jar`, and `sbbowlfix-*.jar` if upgrading).
- **Singleplayer:** if playing solo, you can place both jars in your client `mods/` folder.

## Building
Requires JDK 17 and Prism Launcher's DawnCraft 1.18.2 libraries/mods:

```bash
./build.sh
```
Outputs go to `dist/customdcfixes-1.2.3.jar` and `dist/customdcfixes-server-1.2.6.jar`.
