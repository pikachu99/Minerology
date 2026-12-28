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

    public static final DeferredItem<Item> RAW_ACTINIUM = ITEMS.register("raw_actinium", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> ACTINIUM_INGOT = ITEMS.register("actinium_ingot", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> RAW_ALUMINUM = ITEMS.register("raw_aluminum", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> ALUMINUM_INGOT = ITEMS.register("aluminum_ingot", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> RAW_ANTIMONY = ITEMS.register("raw_antimony", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> ANTIMONY_INGOT = ITEMS.register("antimony_ingot", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> RAW_BISMUTH = ITEMS.register("raw_bismuth", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> BISMUTH_INGOT = ITEMS.register("bismuth_ingot", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> RAW_CHROMIUM = ITEMS.register("raw_chromium", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> CHROMIUM_INGOT = ITEMS.register("chromium_ingot", () -> new Item(new Item.Properties()));

    private ModItems(){
    }

    public static void register(IEventBus modEventBus) {
        ITEMS.register(modEventBus);
    }
}
