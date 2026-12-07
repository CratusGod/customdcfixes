package com.cratusgod.cloudstorageserverfix;

import net.minecraftforge.fml.IExtensionPoint;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;

/**
 * Server-side-only fix for Cloud Storage shared Static Cloud Chest search collisions.
 * Registers IGNORE_ALL_VERSION so vanilla-pack clients can join without installing this jar.
 */
@Mod("cloudstorage_serverfix")
public class CloudStorageServerFix {
    public CloudStorageServerFix() {
        ModLoadingContext.get().registerDisplayTest(IExtensionPoint.DisplayTest.IGNORE_ALL_VERSION);
    }
}
