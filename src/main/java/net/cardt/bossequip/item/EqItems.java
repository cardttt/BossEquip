package net.cardt.bossequip.item;

import net.cardt.bossequip.BossEquip;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class EqItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(BossEquip.MODID);

    public static final DeferredItem<Item> BATTERY = ITEMS.register("battery",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> HAUNTED_COMPASS = ITEMS.register("haunted_compass",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> HAUNTED_GEM = ITEMS.register("haunted_gem",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<TestItem> TEST_ITEM = ITEMS.register("test_item",
            () -> new TestItem(new Item.Properties()));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
