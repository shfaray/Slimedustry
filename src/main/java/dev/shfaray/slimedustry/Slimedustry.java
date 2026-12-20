package dev.shfaray.slimedustry;

import org.slf4j.Logger;

import com.mojang.logging.LogUtils;
import com.mojang.serialization.MapCodec;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.common.world.BiomeModifier;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(Slimedustry.MODID)
public class Slimedustry {
    // Define mod id in a common place for everything to reference
    public static final String MODID = "slimedustry";
    // Directly reference a slf4j logger
    public static final Logger LOGGER = LogUtils.getLogger();

    private static final DeferredRegister<MapCodec<? extends BiomeModifier>> BIOME_MODIFIER_SERIALIZERS =
            DeferredRegister.create(NeoForgeRegistries.Keys.BIOME_MODIFIER_SERIALIZERS, MODID);

    public static final DeferredHolder<MapCodec<? extends BiomeModifier>, MapCodec<SlimeSpawnWeightModifier>> SLIME_SPAWN_WEIGHT =
            BIOME_MODIFIER_SERIALIZERS.register("slime_spawn_weight", () -> SlimeSpawnWeightModifier.CODEC);

    // The constructor for the mod class is the first code that is run when your mod is loaded.
    // FML will recognize some parameter types like IEventBus or ModContainer and pass them in automatically.
    public Slimedustry(IEventBus modEventBus, ModContainer modContainer) {
        BIOME_MODIFIER_SERIALIZERS.register(modEventBus);
        SlimedustryItems.register(modEventBus);
        modContainer.registerConfig(ModConfig.Type.COMMON, SlimedustryConfig.SPEC);
    }
}
