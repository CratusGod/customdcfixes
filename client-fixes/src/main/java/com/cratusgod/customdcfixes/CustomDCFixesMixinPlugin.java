package com.cratusgod.customdcfixes;

import java.util.List;
import java.util.Set;
import net.minecraftforge.fml.loading.LoadingModList;
import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;

/**
 * Only enables optional mod-specific mixins when the target mod is present.
 */
public class CustomDCFixesMixinPlugin implements IMixinConfigPlugin {
    @Override
    public void onLoad(String mixinPackage) {}

    @Override
    public String getRefMapperConfig() {
        return null;
    }

    @Override
    public boolean shouldApplyMixin(String targetClassName, String mixinClassName) {
        if (mixinClassName.endsWith(".CloudChestScreenMixin")) {
            return LoadingModList.get().getModFileById("cloudstorage") != null;
        }
        if (mixinClassName.endsWith(".StorageContainerMenuBaseMixin")) {
            return LoadingModList.get().getModFileById("sophisticatedcore") != null;
        }
        if (
            mixinClassName.endsWith(".LootRuleMixin") ||
            mixinClassName.endsWith(".LootControllerMixin") ||
            mixinClassName.endsWith(".ReforgingScreenMixin") ||
            mixinClassName.endsWith(".AbstractContainerScreenAccessor")
        ) {
            return LoadingModList.get().getModFileById("apotheosis") != null;
        }
        return true;
    }

    @Override
    public void acceptTargets(Set<String> myTargets, Set<String> otherTargets) {}

    @Override
    public List<String> getMixins() {
        return null;
    }

    @Override
    public void preApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {}

    @Override
    public void postApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {}
}
