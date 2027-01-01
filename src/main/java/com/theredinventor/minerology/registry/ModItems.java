package com.theredinventor.minerology.registry;

import com.theredinventor.minerology.Minerology;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;

public final class ModItems {
    public static final DeferredRegister.Items ITEMS =
            DeferredRegister.createItems(Minerology.MODID);

    public static final DeferredItem<Item> PEARL = ITEMS.register("pearl", () -> new Item(new Item.Properties()));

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
    public static final DeferredItem<Item> RAW_COBALT = ITEMS.register("raw_cobalt", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> COBALT_INGOT = ITEMS.register("cobalt_ingot", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> RAW_INDIUM = ITEMS.register("raw_indium", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> INDIUM_INGOT = ITEMS.register("indium_ingot", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> RAW_IRIDIUM = ITEMS.register("raw_iridium", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> IRIDIUM_INGOT = ITEMS.register("iridium_ingot", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> RAW_LEAD = ITEMS.register("raw_lead", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> LEAD_INGOT = ITEMS.register("lead_ingot", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> RAW_LITHIUM = ITEMS.register("raw_lithium", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> LITHIUM_INGOT = ITEMS.register("lithium_ingot", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> RAW_MAGNESIUM = ITEMS.register("raw_magnesium", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> MAGNESIUM_INGOT = ITEMS.register("magnesium_ingot", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> RAW_MANGANESE = ITEMS.register("raw_manganese", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> MANGANESE_INGOT = ITEMS.register("manganese_ingot", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> RAW_NICKEL = ITEMS.register("raw_nickel", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> NICKEL_INGOT = ITEMS.register("nickel_ingot", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> RAW_OSMIUM = ITEMS.register("raw_osmium", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> OSMIUM_INGOT = ITEMS.register("osmium_ingot", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> RAW_PLATINUM = ITEMS.register("raw_platinum", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> PLATINUM_INGOT = ITEMS.register("platinum_ingot", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> PLUTONIUM_INGOT = ITEMS.register("plutonium_ingot", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> POLONIUM_INGOT = ITEMS.register("polonium_ingot", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> RAW_PROMETHIUM = ITEMS.register("raw_promethium", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> PROMETHIUM_INGOT = ITEMS.register("promethium_ingot", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> RAW_RADIUM = ITEMS.register("raw_radium", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> RADIUM_INGOT = ITEMS.register("radium_ingot", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> RAW_RHODIUM = ITEMS.register("raw_rhodium", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> RHODIUM_INGOT = ITEMS.register("rhodium_ingot", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> RAW_SILVER = ITEMS.register("raw_silver", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> SILVER_INGOT = ITEMS.register("silver_ingot", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> RAW_TANTALUM = ITEMS.register("raw_tantalum", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> TANTALUM_INGOT = ITEMS.register("tantalum_ingot", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> RAW_THORIUM = ITEMS.register("raw_thorium", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> THORIUM_INGOT = ITEMS.register("thorium_ingot", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> RAW_TIN = ITEMS.register("raw_tin", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> TIN_INGOT = ITEMS.register("tin_ingot", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> TIN_NUGGET = ITEMS.register("tin_nugget", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> RAW_TITANIUM = ITEMS.register("raw_titanium", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> TITANIUM_INGOT = ITEMS.register("titanium_ingot", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> RAW_TUNGSTEN = ITEMS.register("raw_tungsten", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> TUNGSTEN_INGOT = ITEMS.register("tungsten_ingot", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> RAW_URANIUM = ITEMS.register("raw_uranium", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> URANIUM_INGOT = ITEMS.register("uranium_ingot", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> RAW_ZINC = ITEMS.register("raw_zinc", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> ZINC_INGOT = ITEMS.register("zinc_ingot", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> RAW_ZIRCONIUM = ITEMS.register("raw_zirconium", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> ZIRCONIUM_INGOT = ITEMS.register("zirconium_ingot", () -> new Item(new Item.Properties()));

    public static final Map<String, DeferredItem<Item>> GEMS = registerGems();
    public static final Map<String, MysticalMetalItems> MYSTICAL_METALS = registerMysticalMetals();
    public static final Map<String, DeferredItem<Item>> ALLOYS = registerAlloys();
    public static final Map<String, DeferredItem<Item>> COMPONENTS = registerComponents();

    private static Map<String, DeferredItem<Item>> registerGems() {
        Map<String, DeferredItem<Item>> gems = new LinkedHashMap<>();
        for (GemMaterials.Gem gem : GemMaterials.ALL) {
            DeferredItem<Item> item = gem.id().equals("pearl")
                    ? PEARL
                    : ITEMS.register(gem.id(), () -> new Item(new Item.Properties()));
            gems.put(gem.id(), item);
        }
        return Collections.unmodifiableMap(gems);
    }

    private static Map<String, MysticalMetalItems> registerMysticalMetals() {
        Map<String, MysticalMetalItems> metals = new LinkedHashMap<>();
        for (MysticalMetals.Metal metal : MysticalMetals.ALL) {
            DeferredItem<Item> ingot = ITEMS.register(metal.id() + "_ingot", () -> new Item(new Item.Properties()));
            Optional<DeferredItem<Item>> raw = metal.oreBearing()
                    ? Optional.of(ITEMS.register("raw_" + metal.id(), () -> new Item(new Item.Properties())))
                    : Optional.empty();
            metals.put(metal.id(), new MysticalMetalItems(ingot, raw));
        }
        return Collections.unmodifiableMap(metals);
    }

    private static Map<String, DeferredItem<Item>> registerAlloys() {
        Map<String, DeferredItem<Item>> alloys = new LinkedHashMap<>();
        for (AlloyMaterials.Alloy alloy : AlloyMaterials.ALL) {
            Item.Properties properties = new Item.Properties().rarity(alloy.rarity());
            if (alloy.fireResistant()) {
                properties.fireResistant();
            }
            alloys.put(alloy.id(), ITEMS.register(alloy.id() + "_ingot", () -> new Item(properties)));
        }
        return Collections.unmodifiableMap(alloys);
    }

    private static Map<String, DeferredItem<Item>> registerComponents() {
        Map<String, DeferredItem<Item>> components = new LinkedHashMap<>();
        for (ComponentMaterials.ComponentItem component : ComponentMaterials.ALL) {
            DeferredItem<Item> item = component.id().equals("tin_nugget")
                    ? TIN_NUGGET
                    : ITEMS.register(component.id(), () -> new Item(new Item.Properties()));
            components.put(component.id(), item);
        }
        return Collections.unmodifiableMap(components);
    }

    public record MysticalMetalItems(DeferredItem<Item> ingot, Optional<DeferredItem<Item>> raw) {
    }

    private ModItems(){
    }

    public static void register(IEventBus modEventBus) {
        ITEMS.register(modEventBus);
    }
}
