# Custom DawnCraft Fixes (1.18.2)

Split into two jars so friends do not need to update their client to join your server:

1. **`customdcfixes-1.2.1.jar` (`client-fixes/`)** — Client-side fixes bundle:
   - `SteelWhirlwindSkillMixin`: guards null `CHARGING_POWER` in Epic Fight's `SteelWhirlwindSkill.getChargingPower`.
   - `WOMAnimationsMixin`: prevents Weapons of Miracles player-only animations from running on non-player entities.
   - `CloudChestScreenMixin`: overrides `mouseReleased` (`m_6348_`), guards `mouseDragged` (`m_7979_`) with GLFW mouse button state, and resets `scrolling` on close (`m_7379_`) so Cloud Storage's scrollbar stops latching onto clicks outside the GUI.
   - `StorageContainerMenuBaseMixin`: guards `getMemorizedStackInSlot` and `getSlotFilterItem` with `isStorageInventorySlot` so memorized/filtered slot overlays from slots hidden by Tank/Battery upgrades never render inside player inventory or upgrade slots.
   - Registers `IExtensionPoint.DisplayTest.IGNORE_ALL_VERSION` so `1.2.1` clients can still connect to `1.1.0`/`1.2.0` servers (and vice versa).

2. **`cloudstorage-serverfix-1.0.1.jar` (`server-fixes/`)** — Server-side-only Cloud Storage fix:
   - `CloudChestMenuMixin` + `VirtualCloudContainer`: wraps each player's open `CloudChestMenu` container on the server in a per-menu virtual index mapping so searching in a shared Static Cloud Chest never mutates or reorders the shared `SimpleContainer` for other players.
   - `CloudChestMenuMixin` (`safeTooltipLines`): guards `CloudChestMenu.matchesSearch` tooltip evaluation on the server and falls back to the item display name if a modded item tooltip throws (e.g. Epic Fight `UchigatanaItem.tooltipExpand` `NoSuchFieldError`).
   - Registers `IExtensionPoint.DisplayTest.IGNORE_ALL_VERSION` so players can join without installing this jar on their client.

## Installation
- **Client (`mods/`):** replace older `customdcfixes-*.jar` with `customdcfixes-1.2.1.jar`.
- **Dedicated Server (`mods/`):** drop in `cloudstorage-serverfix-1.0.1.jar` (and optionally update `customdcfixes` to `1.2.1` as well).
- **Singleplayer:** if playing solo, you can place both jars in your client `mods/` folder.

## Building
Requires JDK 17 and Prism Launcher's DawnCraft 1.18.2 libraries/mods:

```bash
./build.sh
```
Outputs go to `dist/customdcfixes-1.2.1.jar` and `dist/cloudstorage-serverfix-1.0.1.jar`.
