package com.theredinventor.minerology.worldgen;

import com.theredinventor.minerology.Minerology;
import com.theredinventor.minerology.registry.GemMaterials;
import com.theredinventor.minerology.registry.MysticalMetals;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.level.levelgen.VerticalAnchor;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.placement.BiomeFilter;
import net.minecraft.world.level.levelgen.placement.CountPlacement;
import net.minecraft.world.level.levelgen.placement.HeightRangePlacement;
import net.minecraft.world.level.levelgen.placement.InSquarePlacement;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraft.world.level.levelgen.placement.PlacementModifier;

import java.util.List;

public final class ModPlacedFeatures {

    public static final ResourceKey<PlacedFeature> ACTINIUM_ORE_OVERWORLD = key("actinium_ore_overworld");
    public static final ResourceKey<PlacedFeature> ACTINIUM_ORE_NETHER = key("actinium_ore_nether");
    public static final ResourceKey<PlacedFeature> ACTINIUM_ORE_END = key("actinium_ore_end");
    public static final ResourceKey<PlacedFeature> ALUMINUM_ORE_OVERWORLD = key("aluminum_ore_overworld");
    public static final ResourceKey<PlacedFeature> ALUMINUM_ORE_NETHER = key("aluminum_ore_nether");
    public static final ResourceKey<PlacedFeature> ALUMINUM_ORE_END = key("aluminum_ore_end");
    public static final ResourceKey<PlacedFeature> ANTIMONY_ORE_OVERWORLD = key("antimony_ore_overworld");
    public static final ResourceKey<PlacedFeature> ANTIMONY_ORE_NETHER = key("antimony_ore_nether");
    public static final ResourceKey<PlacedFeature> ANTIMONY_ORE_END = key("antimony_ore_end");
    public static final ResourceKey<PlacedFeature> BISMUTH_ORE_OVERWORLD = key("bismuth_ore_overworld");
    public static final ResourceKey<PlacedFeature> BISMUTH_ORE_NETHER = key("bismuth_ore_nether");
    public static final ResourceKey<PlacedFeature> BISMUTH_ORE_END = key("bismuth_ore_end");
    public static final ResourceKey<PlacedFeature> CHROMIUM_ORE_OVERWORLD = key("chromium_ore_overworld");
    public static final ResourceKey<PlacedFeature> CHROMIUM_ORE_NETHER = key("chromium_ore_nether");
    public static final ResourceKey<PlacedFeature> CHROMIUM_ORE_END = key("chromium_ore_end");
    public static final ResourceKey<PlacedFeature> COBALT_ORE_OVERWORLD = key("cobalt_ore_overworld");
    public static final ResourceKey<PlacedFeature> COBALT_ORE_NETHER = key("cobalt_ore_nether");
    public static final ResourceKey<PlacedFeature> COBALT_ORE_END = key("cobalt_ore_end");
    public static final ResourceKey<PlacedFeature> INDIUM_ORE_OVERWORLD = key("indium_ore_overworld");
    public static final ResourceKey<PlacedFeature> INDIUM_ORE_NETHER = key("indium_ore_nether");
    public static final ResourceKey<PlacedFeature> INDIUM_ORE_END = key("indium_ore_end");
    public static final ResourceKey<PlacedFeature> IRIDIUM_ORE_OVERWORLD = key("iridium_ore_overworld");
    public static final ResourceKey<PlacedFeature> IRIDIUM_ORE_NETHER = key("iridium_ore_nether");
    public static final ResourceKey<PlacedFeature> IRIDIUM_ORE_END = key("iridium_ore_end");
    public static final ResourceKey<PlacedFeature> LEAD_ORE_OVERWORLD = key("lead_ore_overworld");
    public static final ResourceKey<PlacedFeature> LEAD_ORE_NETHER = key("lead_ore_nether");
    public static final ResourceKey<PlacedFeature> LEAD_ORE_END = key("lead_ore_end");
    public static final ResourceKey<PlacedFeature> LITHIUM_ORE_OVERWORLD = key("lithium_ore_overworld");
    public static final ResourceKey<PlacedFeature> LITHIUM_ORE_NETHER = key("lithium_ore_nether");
    public static final ResourceKey<PlacedFeature> LITHIUM_ORE_END = key("lithium_ore_end");
    public static final ResourceKey<PlacedFeature> MAGNESIUM_ORE_OVERWORLD = key("magnesium_ore_overworld");
    public static final ResourceKey<PlacedFeature> MAGNESIUM_ORE_NETHER = key("magnesium_ore_nether");
    public static final ResourceKey<PlacedFeature> MAGNESIUM_ORE_END = key("magnesium_ore_end");
    public static final ResourceKey<PlacedFeature> MANGANESE_ORE_OVERWORLD = key("manganese_ore_overworld");
    public static final ResourceKey<PlacedFeature> MANGANESE_ORE_NETHER = key("manganese_ore_nether");
    public static final ResourceKey<PlacedFeature> MANGANESE_ORE_END = key("manganese_ore_end");
    public static final ResourceKey<PlacedFeature> NICKEL_ORE_OVERWORLD = key("nickel_ore_overworld");
    public static final ResourceKey<PlacedFeature> NICKEL_ORE_NETHER = key("nickel_ore_nether");
    public static final ResourceKey<PlacedFeature> NICKEL_ORE_END = key("nickel_ore_end");
    public static final ResourceKey<PlacedFeature> OSMIUM_ORE_OVERWORLD = key("osmium_ore_overworld");
    public static final ResourceKey<PlacedFeature> OSMIUM_ORE_NETHER = key("osmium_ore_nether");
    public static final ResourceKey<PlacedFeature> OSMIUM_ORE_END = key("osmium_ore_end");
    public static final ResourceKey<PlacedFeature> PLATINUM_ORE_OVERWORLD = key("platinum_ore_overworld");
    public static final ResourceKey<PlacedFeature> PLATINUM_ORE_NETHER = key("platinum_ore_nether");
    public static final ResourceKey<PlacedFeature> PLATINUM_ORE_END = key("platinum_ore_end");
    public static final ResourceKey<PlacedFeature> PROMETHIUM_ORE_OVERWORLD = key("promethium_ore_overworld");
    public static final ResourceKey<PlacedFeature> PROMETHIUM_ORE_NETHER = key("promethium_ore_nether");
    public static final ResourceKey<PlacedFeature> PROMETHIUM_ORE_END = key("promethium_ore_end");
    public static final ResourceKey<PlacedFeature> RADIUM_ORE_OVERWORLD = key("radium_ore_overworld");
    public static final ResourceKey<PlacedFeature> RADIUM_ORE_NETHER = key("radium_ore_nether");
    public static final ResourceKey<PlacedFeature> RADIUM_ORE_END = key("radium_ore_end");
    public static final ResourceKey<PlacedFeature> RHODIUM_ORE_OVERWORLD = key("rhodium_ore_overworld");
    public static final ResourceKey<PlacedFeature> RHODIUM_ORE_NETHER = key("rhodium_ore_nether");
    public static final ResourceKey<PlacedFeature> RHODIUM_ORE_END = key("rhodium_ore_end");
    public static final ResourceKey<PlacedFeature> SILVER_ORE_OVERWORLD = key("silver_ore_overworld");
    public static final ResourceKey<PlacedFeature> SILVER_ORE_NETHER = key("silver_ore_nether");
    public static final ResourceKey<PlacedFeature> SILVER_ORE_END = key("silver_ore_end");
    public static final ResourceKey<PlacedFeature> TANTALUM_ORE_OVERWORLD = key("tantalum_ore_overworld");
    public static final ResourceKey<PlacedFeature> TANTALUM_ORE_NETHER = key("tantalum_ore_nether");
    public static final ResourceKey<PlacedFeature> TANTALUM_ORE_END = key("tantalum_ore_end");
    public static final ResourceKey<PlacedFeature> THORIUM_ORE_OVERWORLD = key("thorium_ore_overworld");
    public static final ResourceKey<PlacedFeature> THORIUM_ORE_NETHER = key("thorium_ore_nether");
    public static final ResourceKey<PlacedFeature> THORIUM_ORE_END = key("thorium_ore_end");
    public static final ResourceKey<PlacedFeature> TIN_ORE_OVERWORLD = key("tin_ore_overworld");
    public static final ResourceKey<PlacedFeature> TIN_ORE_NETHER = key("tin_ore_nether");
    public static final ResourceKey<PlacedFeature> TIN_ORE_END = key("tin_ore_end");
    public static final ResourceKey<PlacedFeature> TITANIUM_ORE_OVERWORLD = key("titanium_ore_overworld");
    public static final ResourceKey<PlacedFeature> TITANIUM_ORE_NETHER = key("titanium_ore_nether");
    public static final ResourceKey<PlacedFeature> TITANIUM_ORE_END = key("titanium_ore_end");
    public static final ResourceKey<PlacedFeature> TUNGSTEN_ORE_OVERWORLD = key("tungsten_ore_overworld");
    public static final ResourceKey<PlacedFeature> TUNGSTEN_ORE_NETHER = key("tungsten_ore_nether");
    public static final ResourceKey<PlacedFeature> TUNGSTEN_ORE_END = key("tungsten_ore_end");
    public static final ResourceKey<PlacedFeature> URANIUM_ORE_OVERWORLD = key("uranium_ore_overworld");
    public static final ResourceKey<PlacedFeature> URANIUM_ORE_NETHER = key("uranium_ore_nether");
    public static final ResourceKey<PlacedFeature> URANIUM_ORE_END = key("uranium_ore_end");
    public static final ResourceKey<PlacedFeature> ZINC_ORE_OVERWORLD = key("zinc_ore_overworld");
    public static final ResourceKey<PlacedFeature> ZINC_ORE_NETHER = key("zinc_ore_nether");
    public static final ResourceKey<PlacedFeature> ZINC_ORE_END = key("zinc_ore_end");
    public static final ResourceKey<PlacedFeature> ZIRCONIUM_ORE_OVERWORLD = key("zirconium_ore_overworld");
    public static final ResourceKey<PlacedFeature> ZIRCONIUM_ORE_NETHER = key("zirconium_ore_nether");
    public static final ResourceKey<PlacedFeature> ZIRCONIUM_ORE_END = key("zirconium_ore_end");

    private ModPlacedFeatures() {}

    public static void bootstrap(BootstrapContext<PlacedFeature> context) {
        HolderGetter<ConfiguredFeature<?, ?>> configured = context.lookup(Registries.CONFIGURED_FEATURE);

        registerMaterial(context, configured, "actinium");
        registerMaterial(context, configured, "aluminum");
        registerMaterial(context, configured, "antimony");
        registerMaterial(context, configured, "bismuth");
        registerMaterial(context, configured, "chromium");
        registerMaterial(context, configured, "cobalt");
        registerMaterial(context, configured, "indium");
        registerMaterial(context, configured, "iridium");
        registerMaterial(context, configured, "lead");
        registerMaterial(context, configured, "lithium");
        registerMaterial(context, configured, "magnesium");
        registerMaterial(context, configured, "manganese");
        registerMaterial(context, configured, "nickel");
        registerMaterial(context, configured, "osmium");
        registerMaterial(context, configured, "platinum");
        registerMaterial(context, configured, "promethium");
        registerMaterial(context, configured, "radium");
        registerMaterial(context, configured, "rhodium");
        registerMaterial(context, configured, "silver");
        registerMaterial(context, configured, "tantalum");
        registerMaterial(context, configured, "thorium");
        registerMaterial(context, configured, "tin");
        registerMaterial(context, configured, "titanium");
        registerMaterial(context, configured, "tungsten");
        registerMaterial(context, configured, "uranium");
        registerMaterial(context, configured, "zinc");
        registerMaterial(context, configured, "zirconium");

        for (GemMaterials.Gem gem : GemMaterials.ALL) {
            if (!gem.oreBearing() || gem.worldgenDimension() == GemMaterials.WorldgenDimension.NONE) {
                continue;
            }
            boolean nether = gem.worldgenDimension() == GemMaterials.WorldgenDimension.NETHER;
            String dimension = nether ? "nether" : "overworld";
            ResourceKey<ConfiguredFeature<?, ?>> configuredKey = ResourceKey.create(Registries.CONFIGURED_FEATURE,
                    ResourceLocation.fromNamespaceAndPath(Minerology.MODID, gem.id() + "_ore_" + dimension));
            int minY = nether ? Math.max(0, gem.minY()) : gem.minY();
            int maxY = nether ? Math.min(127, gem.maxY()) : gem.maxY();
            register(context, key(gem.id() + "_ore_" + dimension), configured.getOrThrow(configuredKey),
                    orePlacement(
                            CountPlacement.of(UniformInt.of((int) Math.floor(gem.frequency()), (int) Math.ceil(gem.frequency()))),
                            HeightRangePlacement.uniform(VerticalAnchor.absolute(minY), VerticalAnchor.absolute(maxY))
                    ));
        }

        for (MysticalMetals.Metal metal : MysticalMetals.ALL) {
                    if (!metal.oreBearing() || metal.worldgenDimension() == MysticalMetals.WorldgenDimension.NONE) {
                        continue;
                    }
                    String dimension = switch (metal.worldgenDimension()) {
                        case OVERWORLD -> "overworld";
                        case NETHER -> "nether";
                        case END -> "end";
                        case NONE -> throw new IllegalStateException("Metal has no worldgen dimension: " + metal.id());
                    };
                    ResourceKey<ConfiguredFeature<?, ?>> configuredKey = ResourceKey.create(Registries.CONFIGURED_FEATURE,
                            ResourceLocation.fromNamespaceAndPath(Minerology.MODID, metal.id() + "_ore_" + dimension));
                    int minY = switch (metal.worldgenDimension()) {
                        case NETHER, END -> Math.max(0, metal.minY());
                        case OVERWORLD -> metal.minY();
                        case NONE -> throw new IllegalStateException("Metal has no worldgen dimension: " + metal.id());
                    };
                    int maxY = switch (metal.worldgenDimension()) {
                        case NETHER -> Math.min(127, metal.maxY());
                        case END -> Math.min(255, metal.maxY());
                        case OVERWORLD -> metal.maxY();
                        case NONE -> throw new IllegalStateException("Metal has no worldgen dimension: " + metal.id());
                    };
                    register(context, key(metal.id() + "_ore_" + dimension), configured.getOrThrow(configuredKey),
                            orePlacement(
                                    CountPlacement.of(UniformInt.of((int) Math.floor(metal.frequency()), (int) Math.ceil(metal.frequency()))),
                                    HeightRangePlacement.uniform(VerticalAnchor.absolute(minY), VerticalAnchor.absolute(maxY))
                            ));
        }
    }

    private static void registerMaterial(BootstrapContext<PlacedFeature> context, HolderGetter<ConfiguredFeature<?, ?>> configured, String name) {
        ResourceKey<ConfiguredFeature<?, ?>> overworld = ResourceKey.create(Registries.CONFIGURED_FEATURE,
                ResourceLocation.fromNamespaceAndPath(Minerology.MODID, name + "_ore_overworld"));
        ResourceKey<ConfiguredFeature<?, ?>> nether = ResourceKey.create(Registries.CONFIGURED_FEATURE,
                ResourceLocation.fromNamespaceAndPath(Minerology.MODID, name + "_ore_nether"));
        ResourceKey<ConfiguredFeature<?, ?>> end = ResourceKey.create(Registries.CONFIGURED_FEATURE,
                ResourceLocation.fromNamespaceAndPath(Minerology.MODID, name + "_ore_end"));
        register(context, key(name + "_ore_overworld"), configured.getOrThrow(overworld),
                orePlacement(CountPlacement.of(12), HeightRangePlacement.triangle(VerticalAnchor.absolute(-24), VerticalAnchor.absolute(96))));
        register(context, key(name + "_ore_nether"), configured.getOrThrow(nether),
                orePlacement(CountPlacement.of(8), HeightRangePlacement.uniform(VerticalAnchor.absolute(10), VerticalAnchor.absolute(117))));
        register(context, key(name + "_ore_end"), configured.getOrThrow(end),
                orePlacement(CountPlacement.of(6), HeightRangePlacement.uniform(VerticalAnchor.absolute(16), VerticalAnchor.absolute(72))));
    }

    private static List<PlacementModifier> orePlacement(PlacementModifier count, HeightRangePlacement heightRange) {
        return List.of(count, InSquarePlacement.spread(), heightRange, BiomeFilter.biome());
    }

    private static ResourceKey<PlacedFeature> key(String name) {
        return ResourceKey.create(Registries.PLACED_FEATURE, ResourceLocation.fromNamespaceAndPath(Minerology.MODID, name));
    }

    private static void register(BootstrapContext<PlacedFeature> context, ResourceKey<PlacedFeature> key,
                                 net.minecraft.core.Holder<ConfiguredFeature<?, ?>> feature, List<PlacementModifier> modifiers) {
        context.register(key, new PlacedFeature(feature, List.copyOf(modifiers)));
    }
}