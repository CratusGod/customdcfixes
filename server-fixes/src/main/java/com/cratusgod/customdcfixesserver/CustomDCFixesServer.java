package com.cratusgod.customdcfixesserver;

import net.minecraftforge.fml.IExtensionPoint;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;

/**
 * Server-side-only DawnCraft (1.18.2) fixes bundle.
 * Registers IGNORE_ALL_VERSION so vanilla-pack clients can join without installing this jar.
 */
@Mod("customdcfixes_server")
public class CustomDCFixesServer {
    public CustomDCFixesServer() {
        ModLoadingContext.get().registerDisplayTest(IExtensionPoint.DisplayTest.IGNORE_ALL_VERSION);
    }
}
