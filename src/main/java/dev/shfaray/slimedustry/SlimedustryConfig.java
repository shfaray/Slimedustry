package dev.shfaray.slimedustry;

import net.neoforged.neoforge.common.ModConfigSpec;

/**
 * Common config, written to {@code config/slimedustry-common.toml} on first launch.
 */
public final class SlimedustryConfig {
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    public static final ModConfigSpec.BooleanValue DISABLE_SLIME_CHUNK_SPAWNS = BUILDER
            .comment(
                    "Prevent natural slimes from spawning in slime chunks below Y=40.",
                    "Spawner, trial spawner, reinforcement and command spawns are unaffected.",
                    "Biomes tagged #slimedustry:allows_slime_chunk_spawns (swamp and mangrove swamp by default) are exempt.")
            .define("disableSlimeChunkSpawns", true);

    public static final ModConfigSpec SPEC = BUILDER.build();

    private SlimedustryConfig() {}
}
