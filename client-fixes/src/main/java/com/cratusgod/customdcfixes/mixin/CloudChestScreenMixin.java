package com.cratusgod.customdcfixes.mixin;

import com.github.alexthe668.cloudstorage.client.gui.CloudChestScreen;
import com.github.alexthe668.cloudstorage.inventory.CloudChestMenu;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import org.lwjgl.glfw.GLFW;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Fixes CloudChestScreen leaving `scrolling = true` forever after clicking the scrollbar,
 * which caused subsequent clicks/drags anywhere (even outside the GUI) to move the slider.
 */
@Mixin(value = CloudChestScreen.class, remap = false)
public abstract class CloudChestScreenMixin extends AbstractContainerScreen<CloudChestMenu> {
    @Shadow
    private boolean scrolling;

    protected CloudChestScreenMixin(CloudChestMenu menu, Inventory inv, Component title) {
        super(menu, inv, title);
    }

    @Override
    public boolean m_6348_(double mouseX, double mouseY, int button) {
        if (button == 0) {
            this.scrolling = false;
        }
        return super.m_6348_(mouseX, mouseY, button);
    }

    @Inject(method = "m_7979_", at = @At("HEAD"), remap = false)
    private void customdcfixes$guardMouseDragged(
        double mouseX,
        double mouseY,
        int button,
        double dragX,
        double dragY,
        CallbackInfoReturnable<Boolean> cir
    ) {
        if (this.scrolling) {
            long window = Minecraft.m_91087_().m_91268_().m_85439_();
            if (button != 0 || GLFW.glfwGetMouseButton(window, GLFW.GLFW_MOUSE_BUTTON_LEFT) != GLFW.GLFW_PRESS) {
                this.scrolling = false;
            }
        }
    }

    @Inject(method = "m_7379_", at = @At("HEAD"), remap = false)
    private void customdcfixes$resetOnClose(CallbackInfo ci) {
        this.scrolling = false;
    }
}
