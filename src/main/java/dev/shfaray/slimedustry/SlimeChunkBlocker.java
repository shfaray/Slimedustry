package dev.shfaray.slimedustry;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.levelgen.WorldgenRandom;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.MobSpawnEvent;

/**
 * Disables the vanilla slime chunk spawn rule: slimes no longer spawn naturally below
 * {@value #SLIME_CHUNK_MAX_Y} in chunks whose seed marks them as slime chunks.
 *
 * <p>Spawner, trial spawner, reinforcement and command spawns are untouched. Biomes tagged
 * {@code #slimedustry:allows_slime_chunk_spawns} (swamp and mangrove swamp by default) are exempt
 * and keep spawning slimes in slime chunks.
 */
@EventBusSubscriber(modid = Slimedustry.MODID)
public final class SlimeChunkBlocker {
    // Vanilla's salt in Slime#checkSlimeSpawnRules.
    private static final long SLIME_CHUNK_SALT = 987234911L;
    // Slime chunk spawning only happens strictly below this Y level in vanilla.
    private static final int SLIME_CHUNK_MAX_Y = 40;

    private SlimeChunkBlocker() {}

    @SubscribeEvent
    public static void onSpawnPlacementCheck(MobSpawnEvent.SpawnPlacementCheck event) {
        if (!SlimedustryConfig.DISABLE_SLIME_CHUNK_SPAWNS.get()) {
            return;
        }
        if (event.getEntityType() != EntityType.SLIME || event.getSpawnType() != MobSpawnType.NATURAL) {
            return;
        }
        // Above this Y the swamp surface rule applies instead of the slime chunk rule.
        if (event.getPos().getY() >= SLIME_CHUNK_MAX_Y || !(event.getLevel() instanceof WorldGenLevel level)) {
            return;
        }

        // Swamps (including mangrove swamp) keep the vanilla slime chunk rule; the tag is datapack-extensible.
        if (event.getLevel().getBiome(event.getPos()).is(SlimedustryTags.Biomes.ALLOWS_SLIME_CHUNK_SPAWNS)) {
            return;
        }

        ChunkPos chunkPos = new ChunkPos(event.getPos());
        boolean isSlimeChunk = WorldgenRandom
                .seedSlimeChunk(chunkPos.x, chunkPos.z, level.getSeed(), SLIME_CHUNK_SALT)
                .nextInt(10) == 0;
        if (isSlimeChunk) {
            event.setResult(MobSpawnEvent.SpawnPlacementCheck.Result.FAIL);
        }
    }
}
