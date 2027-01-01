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

    private static final MetalRegistrations METAL_REGISTRATIONS = registerMetals();
    public static final Map<String, MetalItems> METALS = METAL_REGISTRATIONS.metals();
    public static final DeferredItem<Item> TIN_NUGGET = METAL_REGISTRATIONS.tinNugget();
    public static final Map<String, DeferredItem<Item>> GEMS = registerGems();
    public static final Map<String, MysticalMetalItems> MYSTICAL_METALS = registerMysticalMetals();
    public static final Map<String, DeferredItem<Item>> ALLOYS = registerAlloys();
    public static final Map<String, DeferredItem<Item>> COMPONENTS = registerComponents();

    private static MetalRegistrations registerMetals() {
        Map<String, MetalItems> metals = new LinkedHashMap<>();
        Optional<DeferredItem<Item>> tinNugget = Optional.empty();
        for (MetalMaterials.Metal metal : MetalMaterials.ALL) {
            Optional<DeferredItem<Item>> raw = metal.oreBearing()
                    ? Optional.of(ITEMS.register("raw_" + metal.id(), () -> new Item(new Item.Properties())))
                    : Optional.empty();
            DeferredItem<Item> ingot = ITEMS.register(metal.id() + "_ingot", () -> new Item(new Item.Properties()));
            metals.put(metal.id(), new MetalItems(ingot, raw));
            if (metal.id().equals("tin")) {
                tinNugget = Optional.of(ITEMS.register("tin_nugget", () -> new Item(new Item.Properties())));
            }
        }
        return new MetalRegistrations(Collections.unmodifiableMap(metals),
                tinNugget.orElseThrow(() -> new IllegalStateException("Tin metadata is missing")));
    }

    public record MetalItems(DeferredItem<Item> ingot, Optional<DeferredItem<Item>> raw) {
    }

    private record MetalRegistrations(Map<String, MetalItems> metals, DeferredItem<Item> tinNugget) {
    }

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
