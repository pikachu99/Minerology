package com.theredinventor.minerology.registry;

import java.util.Collections;
import java.util.Comparator;
import java.util.EnumSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public final class ComponentMaterials {
    public enum Component {
        NUGGET("nugget", "nuggets"),
        DUST("dust", "dusts"),
        GEAR("gear", "gears"),
        ROD("rod", "rods"),
        PLATE("plate", "plates"),
        WIRE("wire", "wires");

        private final String suffix;
        private final String tagPath;

        Component(String suffix, String tagPath) {
            this.suffix = suffix;
            this.tagPath = tagPath;
        }

        public String suffix() {
            return suffix;
        }

        public String tagPath() {
            return tagPath;
        }
    }

    public record ComponentItem(String material, Component component) {
        public String id() {
            return material + "_" + component.suffix();
        }
    }

    public static final Set<String> RADIOACTIVE_MATERIALS = Set.of(
            "actinium", "plutonium", "polonium", "promethium", "radium", "thorium", "uranium"
    );

    private static final Map<String, EnumSet<Component>> COMPONENTS_BY_MATERIAL = createComponents();
    public static final List<ComponentItem> ALL = COMPONENTS_BY_MATERIAL.entrySet().stream()
            .flatMap(entry -> entry.getValue().stream()
                    .map(component -> new ComponentItem(entry.getKey(), component)))
            .sorted(Comparator.comparing(ComponentItem::id))
            .toList();
    public static final Map<String, ComponentItem> BY_ID;

    static {
        Map<String, ComponentItem> byId = new LinkedHashMap<>();
        for (ComponentItem component : ALL) {
            byId.put(component.id(), component);
        }
        BY_ID = Collections.unmodifiableMap(byId);
    }

    private ComponentMaterials() {
    }

    private static Map<String, EnumSet<Component>> createComponents() {
        Map<String, EnumSet<Component>> components = new LinkedHashMap<>();

        add(components, Component.NUGGET,
                "actinium", "adamantite", "aeternium", "aluminum", "antimony", "ardite", "aurichalcum",
                "brass", "brightsteel", "bronze", "celestium", "chromium", "cobalt", "constantan", "copper",
                "damascus_steel", "desh", "dithulium", "dragonium", "duranium", "durasteel", "electrical_steel",
                "electrum", "enderium", "etherium", "indium", "invar", "iridium", "lead", "lithium", "luminite",
                "lumium", "magnesium", "manganese", "manyullyn", "mithril", "moonsteel", "neutronium", "nickel",
                "onyxium", "orichalcum", "osmium", "platinum", "plutonium", "polonium", "promethium", "radium",
                "rhodium", "rose_gold", "signalum", "silver", "solarium", "stainless_steel", "starmetal", "steel",
                "tantalum", "thorium", "thyrium", "tin", "titanium", "tritanium", "tungsten", "unobtainium", "uranium",
                "uru", "vibranium", "zinc", "zirconium");

        add(components, Component.DUST,
                "actinium", "adamantite", "aegirine", "aeternium", "agate", "alexandrite", "aluminum", "amber",
                "antimony", "aquamarine", "arctite", "ardite", "arsenic", "aurichalcum", "aventurine", "azurite",
                "benitoite", "beryl", "bismuth", "bixibite", "boron", "brass", "brightsteel", "bronze", "celestium",
                "chromium", "chryoberyl", "cinnabar", "cobalt", "constantan", "copper", "damascus_steel", "desh",
                "diamond", "dithulium", "dragonium", "duranium", "durasteel", "electrical_steel", "electrum",
                "emerald", "enderium", "etherium", "fluorite", "garnet", "gold", "goshenite", "graphite", "heliodor",
                "indium", "invar", "iodite", "iridium", "iron", "jade", "kunuzite", "kyanite", "lead", "lithium",
                "luminite", "lumium", "magnesium", "malachite", "manganese", "manyullyn", "mithril", "moonsteel",
                "moonstone", "morganite", "neutronium", "nickel", "niter", "onyx", "onyxium", "opal", "orichalcum",
                "osmium", "painite", "pearl", "peridot", "phosphorus", "platinum", "plutonium", "polonium",
                "promethium", "radium", "rhodium", "rose_gold", "ruby", "salt", "sapphire", "signalum", "silicon",
                "silver", "solarium", "spinel", "stainless_steel", "starmetal", "steel", "sugilite", "sulfur",
                "sunstone", "tantalum", "tanzanite", "thorium", "thyrium", "tin", "titanium", "topaz", "tourmaline",
                "tritanium", "tungsten", "turquoise", "unobtainium", "uranium", "uru", "vibranium", "zinc", "zircon",
                "zirconium");

        add(components, Component.GEAR,
                "adamantite", "aeternium", "aluminum", "ardite", "aurichalcum", "brass", "brightsteel", "bronze",
                "celestium", "chromium", "cobalt", "constantan", "copper", "damascus_steel", "desh", "diamond",
                "dithulium", "dragonium", "duranium", "durasteel", "electrical_steel", "electrum", "emerald",
                "enderium", "etherium", "gold", "iridium", "iron", "lead", "luminite", "lumium", "manyullyn",
                "mithril", "moonsteel", "neutronium", "nickel", "onyxium", "orichalcum", "osmium", "peridot",
                "platinum", "rose_gold", "ruby", "sapphire", "signalum", "silver", "solarium", "stainless_steel",
                "starmetal", "steel", "thyrium", "tin", "titanium", "topaz", "tritanium", "tungsten", "unobtainium",
                "uru", "vibranium", "zinc");

        add(components, Component.ROD,
                "actinium", "adamantite", "aeternium", "aluminum", "ardite", "aurichalcum", "bismuth", "brass",
                "brightsteel", "bronze", "celestium", "chromium", "cobalt", "constantan", "copper", "damascus_steel",
                "desh", "diamond", "dithulium", "dragonium", "duranium", "durasteel", "electrical_steel", "electrum",
                "emerald", "enderium", "etherium", "gold", "graphite", "invar", "iridium", "iron", "lead", "luminite",
                "lumium", "magnesium", "manganese", "manyullyn", "mithril", "moonsteel", "neutronium", "nickel",
                "onyxium", "orichalcum", "osmium", "platinum", "plutonium", "polonium", "promethium", "radium",
                "rhodium", "rose_gold", "ruby", "sapphire", "signalum", "silver", "solarium", "stainless_steel",
                "starmetal", "steel", "tantalum", "thorium", "thyrium", "tin", "titanium", "tritanium", "tungsten",
                "unobtainium", "uranium", "uru", "vibranium", "zinc", "zirconium");

        add(components, Component.PLATE,
                "adamantite", "aeternium", "alexandrite", "aluminum", "aquamarine", "ardite", "aurichalcum",
                "benitoite", "beryl", "bismuth", "bixibite", "brass", "brightsteel", "bronze", "celestium",
                "chromium", "chryoberyl", "cobalt", "constantan", "copper", "damascus_steel", "desh", "diamond",
                "dithulium", "dragonium", "duranium", "durasteel", "electrical_steel", "electrum", "emerald",
                "enderium", "etherium", "garnet", "gold", "goshenite", "graphite", "heliodor", "indium", "invar",
                "iridium", "iron", "jade", "lead", "luminite", "lumium", "magnesium", "manganese", "manyullyn",
                "mithril", "moonsteel", "morganite", "neutronium", "nickel", "onyxium", "orichalcum", "osmium",
                "painite", "peridot", "platinum", "plutonium", "rhodium", "rose_gold", "ruby", "sapphire", "signalum",
                "silicon", "silver", "solarium", "spinel", "stainless_steel", "starmetal", "steel", "tantalum",
                "tanzanite", "thorium", "thyrium", "tin", "titanium", "topaz", "tourmaline", "tritanium", "tungsten",
                "unobtainium", "uranium", "uru", "vibranium", "zinc", "zircon", "zirconium");

        add(components, Component.WIRE,
                "aluminum", "aurichalcum", "celestium", "constantan", "copper", "electrical_steel", "electrum",
                "enderium", "etherium", "gold", "iridium", "iron", "lead", "luminite", "lumium", "mithril",
                "neutronium", "nickel", "orichalcum", "platinum", "rose_gold", "signalum", "silver", "solarium",
                "starmetal", "steel", "tantalum", "tin", "tungsten", "vibranium");

        Map<String, EnumSet<Component>> immutableComponents = new LinkedHashMap<>();
        components.forEach((material, types) -> immutableComponents.put(material, types.clone()));
        return Collections.unmodifiableMap(immutableComponents);
    }

    private static void add(Map<String, EnumSet<Component>> components, Component component, String... materials) {
        for (String material : materials) {
            components.computeIfAbsent(material, ignored -> EnumSet.noneOf(Component.class)).add(component);
        }
    }
}
