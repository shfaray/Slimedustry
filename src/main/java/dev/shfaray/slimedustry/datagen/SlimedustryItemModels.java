package dev.shfaray.slimedustry.datagen;

import dev.shfaray.slimedustry.Slimedustry;
import dev.shfaray.slimedustry.SlimedustryItems;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

/** Item models for everything in {@link SlimedustryItems}. */
public final class SlimedustryItemModels extends ItemModelProvider {
    public SlimedustryItemModels(PackOutput output, ExistingFileHelper existingFiles) {
        super(output, Slimedustry.MODID, existingFiles);
    }

    @Override
    protected void registerModels() {
        basicItem(SlimedustryItems.SLIME_SLINGSHOT.get());
    }
}
