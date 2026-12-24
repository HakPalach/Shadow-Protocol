package dev.hakpalach.shadowprotocol.event;

import dev.hakpalach.shadowprotocol.ShadowProtocol;
import dev.hakpalach.shadowprotocol.entity.ObserverEntity;
import dev.hakpalach.shadowprotocol.registry.ModEntities;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = ShadowProtocol.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public final class ModEntityEvents {
    @SubscribeEvent
    public static void registerAttributes(EntityAttributeCreationEvent event) {
        event.put(ModEntities.OBSERVER.get(), ObserverEntity.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 24.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.23D)
                .add(Attributes.FOLLOW_RANGE, 16.0D)
                .build());
    }

    private ModEntityEvents() {}
}
