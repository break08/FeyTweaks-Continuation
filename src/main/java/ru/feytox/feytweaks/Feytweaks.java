package ru.feytox.feytweaks;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import ru.feytox.feytweaks.client.FTConfig;

@Mod(value = Feytweaks.MOD_ID)
public class Feytweaks{
    public static final String MOD_ID = "feytweaks";
    public Feytweaks(FMLJavaModLoadingContext context) {
        FTConfig.init();
    }
}
