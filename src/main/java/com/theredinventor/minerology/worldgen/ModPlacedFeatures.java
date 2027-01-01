package com.theredinventor.minerology.worldgen;

import com.theredinventor.minerology.Minerology;
import com.theredinventor.minerology.registry.GemMaterials;
import com.theredinventor.minerology.registry.MetalMaterials;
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

    private ModPlacedFeatures() {}

    public static void bootstrap(BootstrapContext<PlacedFeature> context) {
        HolderGetter<ConfiguredFeature<?, ?>> configured = context.lookup(Registries.CONFIGURED_FEATURE);

        for (MetalMaterials.Metal metal : MetalMaterials.ALL) {
            if (metal.oreBearing()) {
                registerMaterial(context, configured, metal);
            }
        }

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

    private static void registerMaterial(
            BootstrapContext<PlacedFeature> context,
            HolderGetter<ConfiguredFeature<?, ?>> configured,
            MetalMaterials.Metal metal
    ) {
        String name = metal.id();
        MetalMaterials.WorldgenSettings worldgen = metal.worldgen();
        ResourceKey<ConfiguredFeature<?, ?>> overworld = configuredKey(name + "_ore_overworld");
        ResourceKey<ConfiguredFeature<?, ?>> nether = configuredKey(name + "_ore_nether");
        ResourceKey<ConfiguredFeature<?, ?>> end = configuredKey(name + "_ore_end");
        register(context, key(name + "_ore_overworld"), configured.getOrThrow(overworld),
                orePlacement(CountPlacement.of(worldgen.overworldCount()), HeightRangePlacement.triangle(
                        VerticalAnchor.absolute(worldgen.overworldMinY()), VerticalAnchor.absolute(worldgen.overworldMaxY()))));
        register(context, key(name + "_ore_nether"), configured.getOrThrow(nether),
                orePlacement(CountPlacement.of(worldgen.netherCount()), HeightRangePlacement.uniform(
                        VerticalAnchor.absolute(worldgen.netherMinY()), VerticalAnchor.absolute(worldgen.netherMaxY()))));
        register(context, key(name + "_ore_end"), configured.getOrThrow(end),
                orePlacement(CountPlacement.of(worldgen.endCount()), HeightRangePlacement.uniform(
                        VerticalAnchor.absolute(worldgen.endMinY()), VerticalAnchor.absolute(worldgen.endMaxY()))));
    }

    private static ResourceKey<ConfiguredFeature<?, ?>> configuredKey(String name) {
        return ResourceKey.create(Registries.CONFIGURED_FEATURE,
                ResourceLocation.fromNamespaceAndPath(Minerology.MODID, name));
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