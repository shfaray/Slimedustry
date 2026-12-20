package dev.shfaray.slimedustry;

import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

/** Every item this mod registers. */
public final class SlimedustryItems {
    private SlimedustryItems() {}

    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(Slimedustry.MODID);

    public static final DeferredItem<Item> SLIME_SLINGSHOT = ITEMS.registerSimpleItem("slime_slingshot", new Item.Properties());

    public static void register(IEventBus modEventBus) {
        ITEMS.register(modEventBus);
    }
}
