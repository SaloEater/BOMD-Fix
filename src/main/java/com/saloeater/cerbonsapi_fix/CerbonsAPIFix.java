package com.saloeater.cerbonsapi_fix;

import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(CerbonsAPIFix.MODID)
public class CerbonsAPIFix
{
    public static final String MODID = "cerbonsapi_fix";

    public CerbonsAPIFix(FMLJavaModLoadingContext context)
    {
        MinecraftForge.EVENT_BUS.register(this);
    }
}
