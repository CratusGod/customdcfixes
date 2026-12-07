package com.cratusgod.customdcfixes.mixin;

import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import yesman.epicfight.api.animation.types.StaticAnimation;
import yesman.epicfight.world.capabilities.entitypatch.LivingEntityPatch;

@Mixin(targets = "reascer.wom.gameasset.WOMAnimations", remap = false)
public abstract class WOMAnimationsMixin {
    @Inject(
        method = {
            "lambda$build$60",
            "lambda$build$61",
            "lambda$build$62",
            "lambda$build$63",
            "lambda$build$73",
            "lambda$build$103",
            "lambda$build$104",
            "lambda$build$108",
            "lambda$build$109",
            "lambda$build$110",
            "lambda$build$111"
        },
        at = @At("HEAD"),
        cancellable = true,
        remap = false,
        require = 0
    )
    private static void customdcfixes$skipForNonPlayers(
        LivingEntityPatch<?> entitypatch,
        StaticAnimation animation,
        Object[] params,
        CallbackInfo ci
    ) {
        if (entitypatch == null || !(entitypatch.getOriginal() instanceof Player)) {
            ci.cancel();
        }
    }
}
