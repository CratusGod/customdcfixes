package com.cratusgod.cloudstorageserverfix.mixin;

import net.minecraft.world.Container;
import net.minecraft.world.inventory.Slot;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value = Slot.class, remap = false)
public interface SlotAccessor {
    @Accessor("f_40218_")
    @Mutable
    void cloudstorageServerFix$setContainer(Container container);
}
