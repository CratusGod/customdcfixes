package com.cratusgod.customdcfixes.mixin;

import java.util.Optional;
import net.minecraft.world.item.ItemStack;
import net.p3pp3rf1y.sophisticatedcore.common.gui.StorageContainerMenuBase;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Prevents StorageScreenBase.renderSlotBackground from querying backpack memory/filter slot
 * overlays for player inventory, upgrade, or settings slots whose container slot index overlaps
 * with slots hidden by column-taking upgrades (e.g. Tank or Battery upgrades).
 */
@Mixin(value = StorageContainerMenuBase.class, remap = false)
public abstract class StorageContainerMenuBaseMixin {
    @Shadow
    public abstract boolean isStorageInventorySlot(int slotIndex);

    @Inject(method = "getMemorizedStackInSlot", at = @At("HEAD"), cancellable = true, remap = false)
    private void customdcfixes$guardMemorizedSlot(int slotIndex, CallbackInfoReturnable<Optional<ItemStack>> cir) {
        if (!this.isStorageInventorySlot(slotIndex)) {
            cir.setReturnValue(Optional.empty());
        }
    }

    @Inject(method = "getSlotFilterItem", at = @At("HEAD"), cancellable = true, remap = false)
    private void customdcfixes$guardFilterSlot(int slotIndex, CallbackInfoReturnable<ItemStack> cir) {
        if (!this.isStorageInventorySlot(slotIndex)) {
            cir.setReturnValue(ItemStack.f_41583_);
        }
    }
}
