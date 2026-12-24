package dev.hakpalach.shadowprotocol.client;

import dev.hakpalach.shadowprotocol.ShadowProtocol;
import dev.hakpalach.shadowprotocol.entity.ObserverEntity;
import net.minecraft.client.model.ZombieModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.resources.ResourceLocation;

public class ObserverRenderer extends MobRenderer<ObserverEntity, ZombieModel<ObserverEntity>> {
    private static final ResourceLocation TEXTURE =
            new ResourceLocation(ShadowProtocol.MOD_ID, "textures/entity/observer.png");

    public ObserverRenderer(EntityRendererProvider.Context context) {
        super(context, new ZombieModel<>(context.bakeLayer(ModelLayers.ZOMBIE)), 0.5F);
    }

    @Override
    public ResourceLocation getTextureLocation(ObserverEntity entity) {
        return TEXTURE;
    }
}
