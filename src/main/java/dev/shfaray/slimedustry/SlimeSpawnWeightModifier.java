package dev.shfaray.slimedustry;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.List;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.MobSpawnSettings;
import net.neoforged.neoforge.common.world.BiomeModifier;
import net.neoforged.neoforge.common.world.MobSpawnSettingsBuilder;
import net.neoforged.neoforge.common.world.ModifiableBiomeInfo;

/**
 * Scales the spawn weight of slimes in the targeted biomes by
 * {@link SlimedustryConfig#SLIME_SPAWN_WEIGHT_MULTIPLIER}.
 *
 * <p>The multiplier is read when biome modifiers are applied on world load, so changing it needs a
 * world reload to take effect.
 */
public record SlimeSpawnWeightModifier(HolderSet<Biome> biomes) implements BiomeModifier {
    public static final MapCodec<SlimeSpawnWeightModifier> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            Biome.LIST_CODEC.fieldOf("biomes").forGetter(SlimeSpawnWeightModifier::biomes))
            .apply(instance, SlimeSpawnWeightModifier::new));

    @Override
    public void modify(Holder<Biome> biome, Phase phase, ModifiableBiomeInfo.BiomeInfo.Builder builder) {
        if (phase != Phase.MODIFY || !biomes.contains(biome)) {
            return;
        }

        double multiplier = SlimedustryConfig.SLIME_SPAWN_WEIGHT_MULTIPLIER.get();
        if (multiplier == 1.0) {
            return;
        }

        MobSpawnSettingsBuilder spawnSettings = builder.getMobSpawnSettings();
        for (MobCategory category : spawnSettings.getSpawnerTypes()) {
            List<MobSpawnSettings.SpawnerData> spawners = spawnSettings.getSpawner(category);
            for (int i = 0; i < spawners.size(); i++) {
                MobSpawnSettings.SpawnerData spawner = spawners.get(i);
                if (spawner.type != EntityType.SLIME) {
                    continue;
                }
                int weight = Math.max(1, (int) Math.round(spawner.getWeight().asInt() * multiplier));
                spawners.set(i, new MobSpawnSettings.SpawnerData(spawner.type, weight, spawner.minCount, spawner.maxCount));
            }
        }
    }

    @Override
    public MapCodec<? extends BiomeModifier> codec() {
        return CODEC;
    }
}
