package com.cratusgod.customdcfixes.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(targets = "yesman.epicfight.skill.weaponinnate.SteelWhirlwindSkill", remap = false)
public abstract class SteelWhirlwindSkillMixin {
    @Redirect(
        method = "getChargingPower",
        at = @At(value = "INVOKE", target = "Ljava/lang/Integer;intValue()I"),
        remap = false
    )
    private static int customdcfixes$safeIntValue(Integer value) {
        return value == null ? 0 : value.intValue();
    }
}
