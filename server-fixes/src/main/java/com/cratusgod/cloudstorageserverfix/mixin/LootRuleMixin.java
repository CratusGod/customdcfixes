package com.cratusgod.cloudstorageserverfix.mixin;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import shadows.apotheosis.adventure.affix.Affix;
import shadows.apotheosis.adventure.affix.AffixHelper;
import shadows.apotheosis.adventure.affix.AffixType;
import shadows.apotheosis.adventure.loot.LootRarity;

/**
 * Ensures LootRule.execute iterates affixes in deterministic ID order so client previews
 * and server rolls select the exact same affixes from a shared seed.
 */
@Mixin(value = LootRarity.LootRule.class, remap = false)
public abstract class LootRuleMixin {
    @Redirect(
        method = "execute",
        at = @At(
            value = "INVOKE",
            target = "Lshadows/apotheosis/adventure/affix/AffixHelper;byType(Lshadows/apotheosis/adventure/affix/AffixType;)Ljava/util/Collection;"
        ),
        remap = false
    )
    private Collection<Affix> cloudstorageServerFix$sortedAffixesByType(AffixType type) {
        List<Affix> sorted = new ArrayList<>(AffixHelper.byType(type));
        sorted.sort(Comparator.comparing(a -> a.getId().toString()));
        return sorted;
    }
}
