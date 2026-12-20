package dev.shfaray.slimedustry;

import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;

/** Places the mod's items into vanilla creative tabs; an unlisted item is unobtainable in creative. */
@EventBusSubscriber(modid = Slimedustry.MODID)
public final class SlimedustryCreativeTabs {
    private SlimedustryCreativeTabs() {}

    @SubscribeEvent
    public static void addItems(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.COMBAT) {
            event.accept(SlimedustryItems.SLIME_SLINGSHOT);
        }
    }
}
