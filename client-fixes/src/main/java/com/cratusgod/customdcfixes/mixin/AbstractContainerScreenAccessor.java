package com.cratusgod.customdcfixes.mixin;

import net.minecraft.world.inventory.AbstractContainerMenu;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

/**
 * Exposes AbstractContainerScreen.menu (SRG f_97732_) without requiring superclass shadowing
 * on screen mixins.
 */
@Mixin(targets = "net.minecraft.client.gui.screens.inventory.AbstractContainerScreen", remap = false)
public interface AbstractContainerScreenAccessor {
    @Accessor("f_97732_")
    AbstractContainerMenu customdcfixes$getMenu();
}
