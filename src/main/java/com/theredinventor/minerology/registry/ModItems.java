package com.theredinventor.minerology.registry;

import com.theredinventor.minerology.Minerology;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModItems {
    public static final DeferredRegister.Items ITEMS =
            DeferredRegister.createItems(Minerology.MODID);

    public static final DeferredItem<Item> RAW_TIN = ITEMS.register(
            "raw_tin",
            () -> new Item(new Item.Properties())
    );

    public static final DeferredItem<Item> TIN_INGOT = ITEMS.register(
            "tin_ingot",
            () -> new Item(new Item.Properties())
    );

    public static final DeferredItem<Item> TIN_NUGGET = ITEMS.register(
            "tin_nugget",
            () -> new Item(new Item.Properties())
    );

    public static final DeferredItem<Item> PEARL = ITEMS.register(
            "pearl",
            () -> new Item(new Item.Properties())
    );

    private ModItems(){
    }

    public static void register(IEventBus modEventBus) {
        ITEMS.register(modEventBus);
    }
}
