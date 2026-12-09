package com.cratusgod.customdcfixes.mixin;

import net.minecraft.world.inventory.AbstractContainerMenu;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import shadows.apotheosis.adventure.affix.reforging.ReforgingMenu;

/**
 * Ensures ReforgingScreen recomputes its 3 previews whenever the synced server reforge seed
 * arrives or changes, not only when the item or rarity changes.
 */
@Mixin(targets = "shadows.apotheosis.adventure.affix.reforging.ReforgingScreen", remap = false)
public abstract class ReforgingScreenMixin {
    @Shadow
    protected AbstractContainerMenu f_97732_;

    @Unique
    private int customdcfixes$lastSeed;

    @Inject(method = "shouldRecompute", at = @At("RETURN"), cancellable = true, remap = false)
    private void customdcfixes$checkSeedChanged(CallbackInfoReturnable<Boolean> cir) {
        if (!cir.getReturnValueZ() && this.f_97732_ instanceof ReforgingMenu menu) {
            if (menu.getSeed() != this.customdcfixes$lastSeed) {
                cir.setReturnValue(true);
            }
        }
    }

    @Inject(method = "recomputeChoices", at = @At("RETURN"), remap = false)
    private void customdcfixes$saveLastSeed(CallbackInfo ci) {
        if (this.f_97732_ instanceof ReforgingMenu menu) {
            this.customdcfixes$lastSeed = menu.getSeed();
        }
    }
}
