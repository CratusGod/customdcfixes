package com.cratusgod.customdcfixesserver;

import java.util.List;
import java.util.Set;
import net.minecraftforge.fml.loading.LoadingModList;
import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;

/**
 * Gates optional mod-specific server mixins on target mod presence, and skips Apotheosis
 * reforging mixins if customdcfixes is also installed (avoiding conflicts in singleplayer).
 */
public class ServerFixesMixinPlugin implements IMixinConfigPlugin {
    @Override
    public void onLoad(String mixinPackage) {}

    @Override
    public String getRefMapperConfig() {
        return null;
    }

    @Override
    public boolean shouldApplyMixin(String targetClassName, String mixinClassName) {
        if (mixinClassName.endsWith(".CloudChestMenuMixin") || mixinClassName.endsWith(".SlotAccessor")) {
            return LoadingModList.get().getModFileById("cloudstorage") != null;
        }
        if (mixinClassName.endsWith(".LootRuleMixin") || mixinClassName.endsWith(".LootControllerMixin")) {
            return LoadingModList.get().getModFileById("apotheosis") != null
                && LoadingModList.get().getModFileById("customdcfixes") == null;
        }
        if (mixinClassName.endsWith(".FeedingUpgradeWrapperMixin")) {
            return LoadingModList.get().getModFileById("sophisticatedcore") != null;
        }
        if (mixinClassName.endsWith(".ConquerorHakiSkillMixin")) {
            return LoadingModList.get().getModFileById("efmpirates") != null
                && LoadingModList.get().getModFileById("epicfight") != null;
        }
        if (mixinClassName.endsWith(".AgeHandlerMixin")) {
            return LoadingModList.get().getModFileById("ageingspawners") != null
                && LoadingModList.get().getModFileById("apotheosis") != null;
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
