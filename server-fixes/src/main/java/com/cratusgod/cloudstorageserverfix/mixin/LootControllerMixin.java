package com.cratusgod.cloudstorageserverfix.mixin;

import java.util.HashSet;
import java.util.LinkedHashSet;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import shadows.apotheosis.adventure.affix.Affix;
import shadows.apotheosis.adventure.loot.LootController;

/**
 * Preserves affix insertion order when LootController rolls affix strengths and shuffles names
 * so client and server RNG calls stay synchronized.
 */
@Mixin(value = LootController.class, remap = false)
public abstract class LootControllerMixin {
    @Redirect(
        method = "createLootItem(Lnet/minecraft/world/item/ItemStack;Lshadows/apotheosis/adventure/loot/LootCategory;Lshadows/apotheosis/adventure/loot/LootRarity;Ljava/util/Random;)Lnet/minecraft/world/item/ItemStack;",
        at = @At(value = "NEW", target = "java/util/HashSet"),
        remap = false
    )
    private static HashSet<Affix> cloudstorageServerFix$orderedAffixSet() {
        return new LinkedHashSet<>();
    }
}
