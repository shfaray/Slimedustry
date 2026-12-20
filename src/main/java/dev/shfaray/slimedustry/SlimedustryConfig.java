package dev.shfaray.slimedustry;

import net.neoforged.neoforge.common.ModConfigSpec;

/**
 * Common config, written to {@code config/slimedustry-common.toml} on first launch.
 */
public final class SlimedustryConfig {
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    public static final ModConfigSpec.BooleanValue DISABLE_SLIME_CHUNK_SPAWNS = BUILDER
            .comment(
                    "Restrict natural slime spawning to the biomes tagged #slimedustry:allows_slime_chunk_spawns (swamp and mangrove swamp by default).",
                    "Spawner, trial spawner, reinforcement and command spawns are unaffected.",
                    "Outside those biomes every natural slime spawn is rejected, including slime chunks.")
            .define("disableSlimeChunkSpawns", true);

    public static final ModConfigSpec.DoubleValue SLIME_SPAWN_WEIGHT_MULTIPLIER = BUILDER
            .comment(
                    "Multiplier for the slime spawn weight in the biomes tagged #slimedustry:allows_slime_chunk_spawns.",
                    "1.0 keeps vanilla frequency, 2.0 makes slimes about twice as likely to be picked by the natural spawner.",
                    "Takes effect after a world reload.")
            .defineInRange("slimeSpawnWeightMultiplier", 2.0, 0.1, 10.0);

    public static final ModConfigSpec SPEC = BUILDER.build();

    private SlimedustryConfig() {}
}
