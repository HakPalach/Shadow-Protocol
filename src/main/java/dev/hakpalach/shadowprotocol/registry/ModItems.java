package dev.hakpalach.shadowprotocol.registry;

import dev.hakpalach.shadowprotocol.ShadowProtocol;
import dev.hakpalach.shadowprotocol.item.FieldNotesItem;
import dev.hakpalach.shadowprotocol.item.SignalFlareItem;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, ShadowProtocol.MOD_ID);

    public static final RegistryObject<Item> ECHO_SHARD = ITEMS.register("echo_shard",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> FIELD_NOTES = ITEMS.register("field_notes",
            () -> new FieldNotesItem(new Item.Properties().stacksTo(1)));

    public static final RegistryObject<Item> SIGNAL_FLARE = ITEMS.register("signal_flare",
            () -> new SignalFlareItem(new Item.Properties().stacksTo(16)));

    private ModItems() {}
}
