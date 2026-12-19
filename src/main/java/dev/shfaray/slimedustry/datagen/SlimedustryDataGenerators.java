package dev.shfaray.slimedustry.datagen;

import dev.shfaray.slimedustry.Slimedustry;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.data.event.GatherDataEvent;

/** Wires every data generator so {@code runData} writes models and language files into src/generated. */
@EventBusSubscriber(modid = Slimedustry.MODID)
public final class SlimedustryDataGenerators {
    private SlimedustryDataGenerators() {}

    @SubscribeEvent
    public static void gatherData(GatherDataEvent event) {
        DataGenerator generator = event.getGenerator();
        PackOutput output = generator.getPackOutput();
        ExistingFileHelper existingFiles = event.getExistingFileHelper();

        generator.addProvider(event.includeClient(), new SlimedustryItemModels(output, existingFiles));
        generator.addProvider(event.includeClient(), new SlimedustryLanguageProvider(output, "en_us"));
        generator.addProvider(event.includeClient(), new SlimedustryLanguageProvider(output, "ru_ru"));
    }
}
