package dev.hakpalach.shadowprotocol.registry;

import dev.hakpalach.shadowprotocol.ShadowProtocol;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_TABS =
            DeferredRegister.create(ForgeRegistries.CREATIVE_MODE_TABS, ShadowProtocol.MOD_ID);

    public static final RegistryObject<CreativeModeTab> SHADOW_TAB =
            CREATIVE_TABS.register("shadow_tab", () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.shadow_protocol"))
                    .icon(() -> new ItemStack(ModItems.ECHO_SHARD.get()))
                    .displayItems((parameters, output) -> {
                        output.accept(ModItems.ECHO_SHARD.get());
                        output.accept(ModItems.FIELD_NOTES.get());
                        output.accept(ModItems.SIGNAL_FLARE.get());
                    })
                    .build());

    private ModCreativeTabs() {}
}
