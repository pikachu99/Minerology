package com.theredinventor.minerology.worldgen;

import com.theredinventor.minerology.Minerology;
import com.theredinventor.minerology.registry.GemMaterials;
import com.theredinventor.minerology.registry.MetalMaterials;
import com.theredinventor.minerology.registry.MysticalMetals;
import com.theredinventor.minerology.worldgen.biome.ConditionalAddFeaturesBiomeModifier;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BiomeTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.neoforged.neoforge.common.world.BiomeModifier;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

public final class ModBiomeModifiers {

    private ModBiomeModifiers() {}

    public static void bootstrap(BootstrapContext<BiomeModifier> context) {
        HolderGetter<Biome> biomes = context.lookup(Registries.BIOME);
        HolderGetter<PlacedFeature> placed = context.lookup(Registries.PLACED_FEATURE);

        for (MetalMaterials.Metal metal : MetalMaterials.ALL) {
            if (metal.oreBearing()) {
                registerMaterial(context, biomes, placed, metal.id());
            }
        }

        for (GemMaterials.Gem gem : GemMaterials.ALL) {
            if (!gem.oreBearing() || gem.worldgenDimension() == GemMaterials.WorldgenDimension.NONE) {
                continue;
            }
            boolean nether = gem.worldgenDimension() == GemMaterials.WorldgenDimension.NETHER;
            String dimension = nether ? "nether" : "overworld";
            ResourceKey<PlacedFeature> featureKey = ResourceKey.create(Registries.PLACED_FEATURE,
                    ResourceLocation.fromNamespaceAndPath(Minerology.MODID, gem.id() + "_ore_" + dimension));
            context.register(key("add_" + gem.id() + "_ore_" + dimension), new ConditionalAddFeaturesBiomeModifier(
                    biomes.getOrThrow(nether ? BiomeTags.IS_NETHER : BiomeTags.IS_OVERWORLD),
                    HolderSet.direct(placed.getOrThrow(featureKey)),
                    GenerationStep.Decoration.UNDERGROUND_ORES,
                    nether
                            ? ConditionalAddFeaturesBiomeModifier.DimensionToggle.NETHER
                            : ConditionalAddFeaturesBiomeModifier.DimensionToggle.ALWAYS
            ));
        }

        for (MysticalMetals.Metal metal : MysticalMetals.ALL) {
            if (!metal.oreBearing()) {
                continue;
            }
            switch (metal.worldgenDimension()) {
                case OVERWORLD -> registerMysticalMetal(context, biomes, placed, metal.id(), "overworld",
                        BiomeTags.IS_OVERWORLD, ConditionalAddFeaturesBiomeModifier.DimensionToggle.ALWAYS);
                case NETHER -> registerMysticalMetal(context, biomes, placed, metal.id(), "nether",
                        BiomeTags.IS_NETHER, ConditionalAddFeaturesBiomeModifier.DimensionToggle.NETHER);
                case END -> registerMysticalMetal(context, biomes, placed, metal.id(), "end",
                        BiomeTags.IS_END, ConditionalAddFeaturesBiomeModifier.DimensionToggle.END);
                case NONE -> {
                }
            }
        }
    }

    private static void registerMysticalMetal(
            BootstrapContext<BiomeModifier> context,
            HolderGetter<Biome> biomes,
            HolderGetter<PlacedFeature> placed,
            String name,
            String dimension,
            TagKey<Biome> biomeTag,
            ConditionalAddFeaturesBiomeModifier.DimensionToggle toggle
    ) {
        ResourceKey<PlacedFeature> feature = ResourceKey.create(Registries.PLACED_FEATURE,
                ResourceLocation.fromNamespaceAndPath(Minerology.MODID, name + "_ore_" + dimension));
        context.register(key("add_" + name + "_ore_" + dimension), new ConditionalAddFeaturesBiomeModifier(
                biomes.getOrThrow(biomeTag),
                HolderSet.direct(placed.getOrThrow(feature)),
                GenerationStep.Decoration.UNDERGROUND_ORES,
                toggle
        ));
    }

    private static void registerMaterial(
            BootstrapContext<BiomeModifier> context,
            HolderGetter<Biome> biomes,
            HolderGetter<PlacedFeature> placed,
            String name
    ) {
        registerMetalDimension(context, biomes, placed, name, "overworld", BiomeTags.IS_OVERWORLD,
                ConditionalAddFeaturesBiomeModifier.DimensionToggle.ALWAYS);
        registerMetalDimension(context, biomes, placed, name, "nether", BiomeTags.IS_NETHER,
                ConditionalAddFeaturesBiomeModifier.DimensionToggle.NETHER);
        registerMetalDimension(context, biomes, placed, name, "end", BiomeTags.IS_END,
                ConditionalAddFeaturesBiomeModifier.DimensionToggle.END);
    }

    private static void registerMetalDimension(
            BootstrapContext<BiomeModifier> context,
            HolderGetter<Biome> biomes,
            HolderGetter<PlacedFeature> placed,
            String name,
            String dimension,
            TagKey<Biome> biomeTag,
            ConditionalAddFeaturesBiomeModifier.DimensionToggle toggle
    ) {
        ResourceKey<PlacedFeature> feature = ResourceKey.create(Registries.PLACED_FEATURE,
                ResourceLocation.fromNamespaceAndPath(Minerology.MODID, name + "_ore_" + dimension));
        context.register(key("add_" + name + "_ore_" + dimension), new ConditionalAddFeaturesBiomeModifier(
                biomes.getOrThrow(biomeTag),
                HolderSet.direct(placed.getOrThrow(feature)),
                GenerationStep.Decoration.UNDERGROUND_ORES,
                toggle
        ));
    }

    private static ResourceKey<BiomeModifier> key(String name) {
        return ResourceKey.create(NeoForgeRegistries.Keys.BIOME_MODIFIERS, ResourceLocation.fromNamespaceAndPath(Minerology.MODID, name));
    }
}