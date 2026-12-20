package dev.shfaray.slimedustry;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobSpawnType;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.MobSpawnEvent;

/**
 * Restricts natural slime spawning to biomes tagged
 * {@code #slimedustry:allows_slime_chunk_spawns} (swamp and mangrove swamp by default).
 *
 * <p>Vanilla only spawns slimes naturally through the slime chunk rule below Y=40 and the swamp
 * surface rule, so this whitelist removes slime chunk spawning everywhere except those biomes.
 * Spawner, trial spawner, reinforcement and command spawns are untouched.
 */
@EventBusSubscriber(modid = Slimedustry.MODID)
public final class SlimeChunkBlocker {
    private SlimeChunkBlocker() {}

    @SubscribeEvent
    public static void onSpawnPlacementCheck(MobSpawnEvent.SpawnPlacementCheck event) {
        if (!SlimedustryConfig.DISABLE_SLIME_CHUNK_SPAWNS.get()) {
            return;
        }
        if (event.getEntityType() != EntityType.SLIME || event.getSpawnType() != MobSpawnType.NATURAL) {
            return;
        }
        if (!event.getLevel().getBiome(event.getPos()).is(SlimedustryTags.Biomes.ALLOWS_SLIME_CHUNK_SPAWNS)) {
            event.setResult(MobSpawnEvent.SpawnPlacementCheck.Result.FAIL);
        }
    }
}
