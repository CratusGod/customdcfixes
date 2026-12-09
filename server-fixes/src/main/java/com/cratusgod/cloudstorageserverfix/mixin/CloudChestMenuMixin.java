package com.cratusgod.cloudstorageserverfix.mixin;

import com.cratusgod.cloudstorageserverfix.VirtualCloudContainer;
import com.github.alexthe668.cloudstorage.inventory.CloudChestMenu;
import com.github.alexthe668.cloudstorage.inventory.SlotCloudChest;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import net.minecraft.network.chat.Component;
import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Isolates CloudChestMenu searches per open menu on the server so players sharing
 * a Static Cloud Chest do not overwrite each other's view or reorder shared slots,
 * and guards tooltip lookups during search against client-only item tooltips.
 */
@Mixin(value = CloudChestMenu.class, remap = false)
public abstract class CloudChestMenuMixin extends AbstractContainerMenu {
    @Shadow
    @Final
    @Mutable
    private Container container;

    @Shadow
    public abstract void updateGrays(Player player, String search);

    protected CloudChestMenuMixin(MenuType<?> type, int containerId) {
        super(type, containerId);
    }

    @Inject(
        method = "<init>(ILnet/minecraft/world/entity/player/Inventory;Lnet/minecraft/world/Container;)V",
        at = @At("RETURN"),
        remap = false
    )
    private void cloudstorageServerFix$wrapServerContainer(int id, Inventory playerInv, Container rawContainer, CallbackInfo ci) {
        if (!playerInv.f_35978_.f_19853_.f_46443_ && !(this.container instanceof VirtualCloudContainer)) {
            VirtualCloudContainer wrapper = new VirtualCloudContainer(this.container);
            this.container = wrapper;
            for (Slot slot : this.f_38839_) {
                if (slot instanceof SlotCloudChest) {
                    ((SlotAccessor) slot).cloudstorageServerFix$setContainer(wrapper);
                }
            }
        }
    }

    @Inject(method = "search", at = @At("HEAD"), cancellable = true, remap = false)
    private void cloudstorageServerFix$perMenuSearch(Player player, String query, CallbackInfo ci) {
        if (!player.f_19853_.f_46443_ && this.container instanceof VirtualCloudContainer wrapper) {
            ci.cancel();
            String normalized = query == null ? "" : query.toLowerCase(Locale.ROOT);
            if (normalized.isEmpty()) {
                wrapper.resetOrder();
            } else {
                wrapper.applySearch(player, normalized);
            }
            this.updateGrays(player, normalized);
            this.m_38946_();
        }
    }

    @Inject(method = "sort", at = @At("HEAD"), remap = false)
    private void cloudstorageServerFix$resetBeforeSort(Comparator<ItemStack> comparator, CallbackInfo ci) {
        if (this.container instanceof VirtualCloudContainer wrapper) {
            wrapper.resetOrder();
        }
    }

    /**
     * Guards CloudChestMenu.matchesSearch when evaluating item tooltips on a dedicated server
     * (e.g. Epic Fight's UchigatanaItem reading a client-only tooltipExpand field).
     */
    @Redirect(
        method = "matchesSearch",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/world/item/ItemStack;m_41651_(Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/item/TooltipFlag;)Ljava/util/List;"
        ),
        remap = false
    )
    private static List<Component> cloudstorageServerFix$safeTooltipLines(
        ItemStack stack,
        Player player,
        TooltipFlag flag
    ) {
        try {
            return stack.m_41651_(player, flag);
        } catch (Throwable t) {
            try {
                return List.of(stack.m_41786_());
            } catch (Throwable ignored) {
                return List.of();
            }
        }
    }
}
