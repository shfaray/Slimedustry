package dev.shfaray.slimedustry;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.biome.Biome;

public final class SlimedustryTags {
    private SlimedustryTags() {}

    public static final class Biomes {
        /**
         * Biomes where natural slimes may still spawn when {@code disableSlimeChunkSpawns} is on.
         * Contains swamp and mangrove swamp by default.
         */
        public static final TagKey<Biome> ALLOWS_SLIME_CHUNK_SPAWNS = TagKey.create(
                Registries.BIOME,
                ResourceLocation.fromNamespaceAndPath(Slimedustry.MODID, "allows_slime_chunk_spawns"));

        private Biomes() {}
    }
}
