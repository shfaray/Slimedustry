package dev.shfaray.slimedustry.datagen;

import dev.shfaray.slimedustry.Slimedustry;
import dev.shfaray.slimedustry.SlimedustryItems;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.LanguageProvider;

/** Item names in every locale the mod ships. */
public final class SlimedustryLanguageProvider extends LanguageProvider {
    private final String locale;

    public SlimedustryLanguageProvider(PackOutput output, String locale) {
        super(output, Slimedustry.MODID, locale);
        this.locale = locale;
    }

    @Override
    protected void addTranslations() {
        switch (locale) {
            case "ru_ru" -> add(SlimedustryItems.SLIME_SLINGSHOT.get(), "Слаймовая рогатка");
            default -> add(SlimedustryItems.SLIME_SLINGSHOT.get(), "Slime Slingshot");
        }
    }
}
