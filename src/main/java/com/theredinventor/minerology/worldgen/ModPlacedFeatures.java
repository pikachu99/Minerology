package com.theredinventor.minerology.worldgen;

import com.theredinventor.minerology.Minerology;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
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

    public static final ResourceKey<PlacedFeature> TIN_ORE_OVERWORLD = key("tin_ore_overworld");
    public static final ResourceKey<PlacedFeature> TIN_ORE_NETHER = key("tin_ore_nether");
    public static final ResourceKey<PlacedFeature> TIN_ORE_END = key("tin_ore_end");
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

    private ModPlacedFeatures() {}

    public static void bootstrap(BootstrapContext<PlacedFeature> context) {
        HolderGetter<ConfiguredFeature<?, ?>> configured = context.lookup(Registries.CONFIGURED_FEATURE);

        register(context, TIN_ORE_OVERWORLD, configured.getOrThrow(ModConfiguredFeatures.TIN_ORE_OVERWORLD),
                orePlacement(CountPlacement.of(12), HeightRangePlacement.triangle(VerticalAnchor.absolute(-24), VerticalAnchor.absolute(96))));

        register(context, TIN_ORE_NETHER, configured.getOrThrow(ModConfiguredFeatures.TIN_ORE_NETHER),
                orePlacement(CountPlacement.of(8), HeightRangePlacement.uniform(VerticalAnchor.absolute(10), VerticalAnchor.absolute(117))));

        register(context, TIN_ORE_END, configured.getOrThrow(ModConfiguredFeatures.TIN_ORE_END),
                orePlacement(CountPlacement.of(6), HeightRangePlacement.uniform(VerticalAnchor.absolute(16), VerticalAnchor.absolute(72))));

        registerMaterial(context, configured, "actinium");
        registerMaterial(context, configured, "aluminum");
        registerMaterial(context, configured, "antimony");
        registerMaterial(context, configured, "bismuth");
        registerMaterial(context, configured, "chromium");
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