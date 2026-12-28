package com.theredinventor.minerology.worldgen;

import com.theredinventor.minerology.Minerology;
import com.theredinventor.minerology.worldgen.biome.ConditionalAddFeaturesBiomeModifier;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BiomeTags;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.neoforged.neoforge.common.world.BiomeModifier;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

public final class ModBiomeModifiers {

    public static final ResourceKey<BiomeModifier> ADD_TIN_ORE_OVERWORLD = key("add_tin_ore_overworld");
    public static final ResourceKey<BiomeModifier> ADD_TIN_ORE_NETHER = key("add_tin_ore_nether");
    public static final ResourceKey<BiomeModifier> ADD_TIN_ORE_END = key("add_tin_ore_end");
    public static final ResourceKey<BiomeModifier> ADD_ACTINIUM_ORE_OVERWORLD = key("add_actinium_ore_overworld");
    public static final ResourceKey<BiomeModifier> ADD_ACTINIUM_ORE_NETHER = key("add_actinium_ore_nether");
    public static final ResourceKey<BiomeModifier> ADD_ACTINIUM_ORE_END = key("add_actinium_ore_end");
    public static final ResourceKey<BiomeModifier> ADD_ALUMINUM_ORE_OVERWORLD = key("add_aluminum_ore_overworld");
    public static final ResourceKey<BiomeModifier> ADD_ALUMINUM_ORE_NETHER = key("add_aluminum_ore_nether");
    public static final ResourceKey<BiomeModifier> ADD_ALUMINUM_ORE_END = key("add_aluminum_ore_end");
    public static final ResourceKey<BiomeModifier> ADD_ANTIMONY_ORE_OVERWORLD = key("add_antimony_ore_overworld");
    public static final ResourceKey<BiomeModifier> ADD_ANTIMONY_ORE_NETHER = key("add_antimony_ore_nether");
    public static final ResourceKey<BiomeModifier> ADD_ANTIMONY_ORE_END = key("add_antimony_ore_end");
    public static final ResourceKey<BiomeModifier> ADD_BISMUTH_ORE_OVERWORLD = key("add_bismuth_ore_overworld");
    public static final ResourceKey<BiomeModifier> ADD_BISMUTH_ORE_NETHER = key("add_bismuth_ore_nether");
    public static final ResourceKey<BiomeModifier> ADD_BISMUTH_ORE_END = key("add_bismuth_ore_end");
    public static final ResourceKey<BiomeModifier> ADD_CHROMIUM_ORE_OVERWORLD = key("add_chromium_ore_overworld");
    public static final ResourceKey<BiomeModifier> ADD_CHROMIUM_ORE_NETHER = key("add_chromium_ore_nether");
    public static final ResourceKey<BiomeModifier> ADD_CHROMIUM_ORE_END = key("add_chromium_ore_end");

    private ModBiomeModifiers() {}

    public static void bootstrap(BootstrapContext<BiomeModifier> context) {
        HolderGetter<Biome> biomes = context.lookup(Registries.BIOME);
        HolderGetter<PlacedFeature> placed = context.lookup(Registries.PLACED_FEATURE);

        context.register(ADD_TIN_ORE_OVERWORLD, new ConditionalAddFeaturesBiomeModifier(
                biomes.getOrThrow(BiomeTags.IS_OVERWORLD),
                HolderSet.direct(placed.getOrThrow(ModPlacedFeatures.TIN_ORE_OVERWORLD)),
                GenerationStep.Decoration.UNDERGROUND_ORES,
                ConditionalAddFeaturesBiomeModifier.DimensionToggle.ALWAYS
        ));

        context.register(ADD_TIN_ORE_NETHER, new ConditionalAddFeaturesBiomeModifier(
                biomes.getOrThrow(BiomeTags.IS_NETHER),
                HolderSet.direct(placed.getOrThrow(ModPlacedFeatures.TIN_ORE_NETHER)),
                GenerationStep.Decoration.UNDERGROUND_ORES,
                ConditionalAddFeaturesBiomeModifier.DimensionToggle.NETHER
        ));

        context.register(ADD_TIN_ORE_END, new ConditionalAddFeaturesBiomeModifier(
                biomes.getOrThrow(BiomeTags.IS_END),
                HolderSet.direct(placed.getOrThrow(ModPlacedFeatures.TIN_ORE_END)),
                GenerationStep.Decoration.UNDERGROUND_ORES,
                ConditionalAddFeaturesBiomeModifier.DimensionToggle.END
        ));

        registerMaterial(context, biomes, placed, "actinium",
                ModPlacedFeatures.ACTINIUM_ORE_OVERWORLD, ModPlacedFeatures.ACTINIUM_ORE_NETHER, ModPlacedFeatures.ACTINIUM_ORE_END);
        registerMaterial(context, biomes, placed, "aluminum",
                ModPlacedFeatures.ALUMINUM_ORE_OVERWORLD, ModPlacedFeatures.ALUMINUM_ORE_NETHER, ModPlacedFeatures.ALUMINUM_ORE_END);
        registerMaterial(context, biomes, placed, "antimony",
                ModPlacedFeatures.ANTIMONY_ORE_OVERWORLD, ModPlacedFeatures.ANTIMONY_ORE_NETHER, ModPlacedFeatures.ANTIMONY_ORE_END);
        registerMaterial(context, biomes, placed, "bismuth",
                ModPlacedFeatures.BISMUTH_ORE_OVERWORLD, ModPlacedFeatures.BISMUTH_ORE_NETHER, ModPlacedFeatures.BISMUTH_ORE_END);
        registerMaterial(context, biomes, placed, "chromium",
                ModPlacedFeatures.CHROMIUM_ORE_OVERWORLD, ModPlacedFeatures.CHROMIUM_ORE_NETHER, ModPlacedFeatures.CHROMIUM_ORE_END);
    }

    private static void registerMaterial(
            BootstrapContext<BiomeModifier> context,
            HolderGetter<Biome> biomes,
            HolderGetter<PlacedFeature> placed,
            String name,
            ResourceKey<PlacedFeature> overworldFeature,
            ResourceKey<PlacedFeature> netherFeature,
            ResourceKey<PlacedFeature> endFeature
    ) {
        context.register(key("add_" + name + "_ore_overworld"), new ConditionalAddFeaturesBiomeModifier(
                biomes.getOrThrow(BiomeTags.IS_OVERWORLD),
                HolderSet.direct(placed.getOrThrow(overworldFeature)),
                GenerationStep.Decoration.UNDERGROUND_ORES,
                ConditionalAddFeaturesBiomeModifier.DimensionToggle.ALWAYS
        ));
        context.register(key("add_" + name + "_ore_nether"), new ConditionalAddFeaturesBiomeModifier(
                biomes.getOrThrow(BiomeTags.IS_NETHER),
                HolderSet.direct(placed.getOrThrow(netherFeature)),
                GenerationStep.Decoration.UNDERGROUND_ORES,
                ConditionalAddFeaturesBiomeModifier.DimensionToggle.NETHER
        ));
        context.register(key("add_" + name + "_ore_end"), new ConditionalAddFeaturesBiomeModifier(
                biomes.getOrThrow(BiomeTags.IS_END),
                HolderSet.direct(placed.getOrThrow(endFeature)),
                GenerationStep.Decoration.UNDERGROUND_ORES,
                ConditionalAddFeaturesBiomeModifier.DimensionToggle.END
        ));
    }

    private static ResourceKey<BiomeModifier> key(String name) {
        return ResourceKey.create(NeoForgeRegistries.Keys.BIOME_MODIFIERS, ResourceLocation.fromNamespaceAndPath(Minerology.MODID, name));
    }
}