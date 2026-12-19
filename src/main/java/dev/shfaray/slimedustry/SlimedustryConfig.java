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
                    "Swamps are exempt and keep spawning slimes in slime chunks.")
            .define("disableSlimeChunkSpawns", true);

    public static final ModConfigSpec SPEC = BUILDER.build();

    private SlimedustryConfig() {}
}
