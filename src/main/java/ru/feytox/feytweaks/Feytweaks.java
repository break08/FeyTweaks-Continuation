package ru.feytox.feytweaks;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import ru.feytox.feytweaks.client.FTConfig;
import ru.feytox.feytweaks.client.FeytweaksClient;

@Mod(value = FeytweaksClient.MOD_ID)
public class Feytweaks{
    public Feytweaks(IEventBus eventBus, ModContainer container) {
        FTConfig.init();
    }
}
