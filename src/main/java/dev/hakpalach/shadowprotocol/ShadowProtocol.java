package dev.hakpalach.shadowprotocol;

import dev.hakpalach.shadowprotocol.registry.ModCreativeTabs;
import dev.hakpalach.shadowprotocol.registry.ModItems;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(ShadowProtocol.MOD_ID)
public class ShadowProtocol {
    public static final String MOD_ID = "shadow_protocol";

    public ShadowProtocol() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
        ModItems.ITEMS.register(modEventBus);
        ModCreativeTabs.CREATIVE_TABS.register(modEventBus);
    }
}
