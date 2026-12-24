package com.cratusgod.customdcfixesserver.mixin;

import com.mrbysco.ageingspawners.handler.AgeHandler;
import net.minecraft.world.level.BaseSpawner;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import shadows.apotheosis.spawn.spawner.ApothSpawnerTile;

/*
 * Exempts Apotheosis spawners upgraded with a Dragon Egg (ignoresConditions == true)
 * from Ageing Spawners' countdown and removal, while leaving all other natural and
 * player-placed spawners aging normally.
 */
@Mixin(value = AgeHandler.class, remap = false)
public abstract class AgeHandlerMixin {
    @Inject(method = "ageTheSpawner", at = @At("HEAD"), cancellable = true, remap = false)
    private static void customdcServer$exemptDragonEggSpawners(
        Level level,
        BaseSpawner spawner,
        int maxSpawnCount,
        CallbackInfo ci
    ) {
        if (spawner == null) {
            return;
        }
        BlockEntity be = spawner.getSpawnerBlockEntity();
        if (be instanceof ApothSpawnerTile tile && tile.ignoresConditions) {
            ci.cancel();
        }
    }
}
