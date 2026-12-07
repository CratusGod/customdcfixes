package com.cratusgod.customdcfixes;

import net.minecraftforge.fml.IExtensionPoint;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;

/**
 * Client-side crash and UI fixes for DawnCraft (Minecraft 1.18.2).
 */
@Mod("customdcfixes")
public class CustomDCFixes {
    public CustomDCFixes() {
        // Allow clients on 1.2.0 to join servers on 1.1.0 without version-check warnings.
        ModLoadingContext.get().registerDisplayTest(IExtensionPoint.DisplayTest.IGNORE_ALL_VERSION);
    }
}
