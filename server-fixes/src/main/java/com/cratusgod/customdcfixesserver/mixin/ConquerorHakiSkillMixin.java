package com.cratusgod.customdcfixesserver.mixin;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.TridentItem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import reascer.epicsanji.skill.ConquerorHakiSkill;
import yesman.epicfight.skill.SkillContainer;
import yesman.epicfight.world.capabilities.entitypatch.player.PlayerPatch;
import yesman.epicfight.world.capabilities.item.CapabilityItem;
import yesman.epicfight.world.capabilities.item.WeaponCapability;
import yesman.epicfight.world.capabilities.item.WeaponCategory;
import yesman.epicfight.world.entity.eventlistener.RightClickItemEvent;

/*
 * Minecraft members use SRG runtime names (compiled against server-1.18.2-*-srg.jar):
 *   m_21205_ getMainHandItem   m_41619_ isEmpty   m_41720_ getItem
 */
@Mixin(value = ConquerorHakiSkill.class, remap = false)
public abstract class ConquerorHakiSkillMixin {
    @Inject(method = "lambda$onInitiate$0", at = @At("HEAD"), cancellable = true, remap = false)
    private static void customdcServer$requireBattleModeAndWeapon(
        SkillContainer container,
        RightClickItemEvent event,
        CallbackInfo ci
    ) {
        PlayerPatch<?> patch = event.getPlayerPatch();
        if (patch == null || !patch.isBattleMode()) {
            ci.cancel();
            return;
        }
        LivingEntity living = patch.getOriginal();
        if (living == null || !customdcServer$isCombatWeapon(patch, living.m_21205_())) {
            ci.cancel();
        }
    }

    private static boolean customdcServer$isCombatWeapon(PlayerPatch<?> patch, ItemStack mainHand) {
        if (mainHand.m_41619_()) {
            return false;
        }
        CapabilityItem cap = patch.getHoldingItemCapability(InteractionHand.MAIN_HAND);
        if (cap instanceof WeaponCapability) {
            WeaponCategory cat = cap.getWeaponCategory();
            return cat != CapabilityItem.WeaponCategories.NOT_WEAPON
                && cat != CapabilityItem.WeaponCategories.FIST
                && cat != CapabilityItem.WeaponCategories.PICKAXE
                && cat != CapabilityItem.WeaponCategories.SHOVEL
                && cat != CapabilityItem.WeaponCategories.HOE
                && cat != CapabilityItem.WeaponCategories.SHIELD
                && cat != CapabilityItem.WeaponCategories.RANGED;
        }
        Item item = mainHand.m_41720_();
        return item instanceof SwordItem || item instanceof TridentItem;
    }
}
