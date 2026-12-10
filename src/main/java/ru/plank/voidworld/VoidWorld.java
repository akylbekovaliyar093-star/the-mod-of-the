package ru.plank.voidworld;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(VoidWorld.MOD_ID)
public final class VoidWorld {
    public static final String MOD_ID = "voidworld";

    public VoidWorld(FMLJavaModLoadingContext context) {
        VoidWorldEvents.register();
    }
}
