package dev.hakpalach.shadowprotocol.event;

import dev.hakpalach.shadowprotocol.ShadowProtocol;
import dev.hakpalach.shadowprotocol.registry.ModEntities;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = ShadowProtocol.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public final class AnomalyEvents {
    private static final String COOLDOWN_KEY = "shadow_protocol.anomaly_cooldown";
    private static final int COOLDOWN_TICKS = 20 * 60 * 5;

    private static final String[] MESSAGES = {
            "message.shadow_protocol.anomaly_1",
            "message.shadow_protocol.anomaly_2",
            "message.shadow_protocol.anomaly_3"
    };

    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        if (event.phase != TickEvent.Phase.END || !(event.player instanceof ServerPlayer player)) {
            return;
        }
        if (!(player.level() instanceof ServerLevel level)) {
            return;
        }

        CompoundTag data = player.getPersistentData();
        int cooldown = data.getInt(COOLDOWN_KEY);
        if (cooldown > 0) {
            data.putInt(COOLDOWN_KEY, cooldown - 1);
            return;
        }

        if (!level.isNight() || level.random.nextInt(9000) != 0) {
            return;
        }

        data.putInt(COOLDOWN_KEY, COOLDOWN_TICKS);
        int messageIndex = level.random.nextInt(MESSAGES.length);
        player.displayClientMessage(Component.translatable(MESSAGES[messageIndex]), false);
        level.playSound(null, player.blockPosition(), SoundEvents.AMETHYST_BLOCK_CHIME,
                SoundSource.AMBIENT, 0.65F, 0.55F + level.random.nextFloat() * 0.25F);
        if (level.random.nextInt(3) == 0) {
            int offsetX = level.random.nextBoolean() ? 7 : -7;
            int offsetZ = level.random.nextBoolean() ? 7 : -7;
            BlockPos spawnPos = level.getHeightmapPos(Heightmap.Types.MOTION_BLOCKING,
                    player.blockPosition().offset(offsetX, 0, offsetZ));
            if (level.getBlockState(spawnPos).isAir()) {
                ModEntities.OBSERVER.get().spawn(level, spawnPos, MobSpawnType.EVENT);
            }
        }

        level.sendParticles(ParticleTypes.SOUL,
                player.getX() + level.random.nextDouble() * 6.0D - 3.0D,
                player.getY() + 0.2D,
                player.getZ() + level.random.nextDouble() * 6.0D - 3.0D,
                8, 0.4D, 0.5D, 0.4D, 0.015D);
    }

    private AnomalyEvents() {}
}
