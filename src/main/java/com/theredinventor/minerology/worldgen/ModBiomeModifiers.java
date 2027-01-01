package com.theredinventor.minerology.worldgen;

import com.theredinventor.minerology.Minerology;
import com.theredinventor.minerology.registry.GemMaterials;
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
    public static final ResourceKey<BiomeModifier> ADD_COBALT_ORE_OVERWORLD = key("add_cobalt_ore_overworld");
    public static final ResourceKey<BiomeModifier> ADD_COBALT_ORE_NETHER = key("add_cobalt_ore_nether");
    public static final ResourceKey<BiomeModifier> ADD_COBALT_ORE_END = key("add_cobalt_ore_end");
    public static final ResourceKey<BiomeModifier> ADD_INDIUM_ORE_OVERWORLD = key("add_indium_ore_overworld");
    public static final ResourceKey<BiomeModifier> ADD_INDIUM_ORE_NETHER = key("add_indium_ore_nether");
    public static final ResourceKey<BiomeModifier> ADD_INDIUM_ORE_END = key("add_indium_ore_end");
    public static final ResourceKey<BiomeModifier> ADD_IRIDIUM_ORE_OVERWORLD = key("add_iridium_ore_overworld");
    public static final ResourceKey<BiomeModifier> ADD_IRIDIUM_ORE_NETHER = key("add_iridium_ore_nether");
    public static final ResourceKey<BiomeModifier> ADD_IRIDIUM_ORE_END = key("add_iridium_ore_end");
    public static final ResourceKey<BiomeModifier> ADD_LEAD_ORE_OVERWORLD = key("add_lead_ore_overworld");
    public static final ResourceKey<BiomeModifier> ADD_LEAD_ORE_NETHER = key("add_lead_ore_nether");
    public static final ResourceKey<BiomeModifier> ADD_LEAD_ORE_END = key("add_lead_ore_end");
    public static final ResourceKey<BiomeModifier> ADD_LITHIUM_ORE_OVERWORLD = key("add_lithium_ore_overworld");
    public static final ResourceKey<BiomeModifier> ADD_LITHIUM_ORE_NETHER = key("add_lithium_ore_nether");
    public static final ResourceKey<BiomeModifier> ADD_LITHIUM_ORE_END = key("add_lithium_ore_end");
    public static final ResourceKey<BiomeModifier> ADD_MAGNESIUM_ORE_OVERWORLD = key("add_magnesium_ore_overworld");
    public static final ResourceKey<BiomeModifier> ADD_MAGNESIUM_ORE_NETHER = key("add_magnesium_ore_nether");
    public static final ResourceKey<BiomeModifier> ADD_MAGNESIUM_ORE_END = key("add_magnesium_ore_end");
    public static final ResourceKey<BiomeModifier> ADD_MANGANESE_ORE_OVERWORLD = key("add_manganese_ore_overworld");
    public static final ResourceKey<BiomeModifier> ADD_MANGANESE_ORE_NETHER = key("add_manganese_ore_nether");
    public static final ResourceKey<BiomeModifier> ADD_MANGANESE_ORE_END = key("add_manganese_ore_end");
    public static final ResourceKey<BiomeModifier> ADD_NICKEL_ORE_OVERWORLD = key("add_nickel_ore_overworld");
    public static final ResourceKey<BiomeModifier> ADD_NICKEL_ORE_NETHER = key("add_nickel_ore_nether");
    public static final ResourceKey<BiomeModifier> ADD_NICKEL_ORE_END = key("add_nickel_ore_end");
    public static final ResourceKey<BiomeModifier> ADD_OSMIUM_ORE_OVERWORLD = key("add_osmium_ore_overworld");
    public static final ResourceKey<BiomeModifier> ADD_OSMIUM_ORE_NETHER = key("add_osmium_ore_nether");
    public static final ResourceKey<BiomeModifier> ADD_OSMIUM_ORE_END = key("add_osmium_ore_end");
    public static final ResourceKey<BiomeModifier> ADD_PLATINUM_ORE_OVERWORLD = key("add_platinum_ore_overworld");
    public static final ResourceKey<BiomeModifier> ADD_PLATINUM_ORE_NETHER = key("add_platinum_ore_nether");
    public static final ResourceKey<BiomeModifier> ADD_PLATINUM_ORE_END = key("add_platinum_ore_end");
    public static final ResourceKey<BiomeModifier> ADD_PROMETHIUM_ORE_OVERWORLD = key("add_promethium_ore_overworld");
    public static final ResourceKey<BiomeModifier> ADD_PROMETHIUM_ORE_NETHER = key("add_promethium_ore_nether");
    public static final ResourceKey<BiomeModifier> ADD_PROMETHIUM_ORE_END = key("add_promethium_ore_end");
    public static final ResourceKey<BiomeModifier> ADD_RADIUM_ORE_OVERWORLD = key("add_radium_ore_overworld");
    public static final ResourceKey<BiomeModifier> ADD_RADIUM_ORE_NETHER = key("add_radium_ore_nether");
    public static final ResourceKey<BiomeModifier> ADD_RADIUM_ORE_END = key("add_radium_ore_end");
    public static final ResourceKey<BiomeModifier> ADD_RHODIUM_ORE_OVERWORLD = key("add_rhodium_ore_overworld");
    public static final ResourceKey<BiomeModifier> ADD_RHODIUM_ORE_NETHER = key("add_rhodium_ore_nether");
    public static final ResourceKey<BiomeModifier> ADD_RHODIUM_ORE_END = key("add_rhodium_ore_end");
    public static final ResourceKey<BiomeModifier> ADD_SILVER_ORE_OVERWORLD = key("add_silver_ore_overworld");
    public static final ResourceKey<BiomeModifier> ADD_SILVER_ORE_NETHER = key("add_silver_ore_nether");
    public static final ResourceKey<BiomeModifier> ADD_SILVER_ORE_END = key("add_silver_ore_end");
    public static final ResourceKey<BiomeModifier> ADD_TANTALUM_ORE_OVERWORLD = key("add_tantalum_ore_overworld");
    public static final ResourceKey<BiomeModifier> ADD_TANTALUM_ORE_NETHER = key("add_tantalum_ore_nether");
    public static final ResourceKey<BiomeModifier> ADD_TANTALUM_ORE_END = key("add_tantalum_ore_end");
    public static final ResourceKey<BiomeModifier> ADD_THORIUM_ORE_OVERWORLD = key("add_thorium_ore_overworld");
    public static final ResourceKey<BiomeModifier> ADD_THORIUM_ORE_NETHER = key("add_thorium_ore_nether");
    public static final ResourceKey<BiomeModifier> ADD_THORIUM_ORE_END = key("add_thorium_ore_end");
    public static final ResourceKey<BiomeModifier> ADD_TIN_ORE_OVERWORLD = key("add_tin_ore_overworld");
    public static final ResourceKey<BiomeModifier> ADD_TIN_ORE_NETHER = key("add_tin_ore_nether");
    public static final ResourceKey<BiomeModifier> ADD_TIN_ORE_END = key("add_tin_ore_end");
    public static final ResourceKey<BiomeModifier> ADD_TITANIUM_ORE_OVERWORLD = key("add_titanium_ore_overworld");
    public static final ResourceKey<BiomeModifier> ADD_TITANIUM_ORE_NETHER = key("add_titanium_ore_nether");
    public static final ResourceKey<BiomeModifier> ADD_TITANIUM_ORE_END = key("add_titanium_ore_end");
    public static final ResourceKey<BiomeModifier> ADD_TUNGSTEN_ORE_OVERWORLD = key("add_tungsten_ore_overworld");
    public static final ResourceKey<BiomeModifier> ADD_TUNGSTEN_ORE_NETHER = key("add_tungsten_ore_nether");
    public static final ResourceKey<BiomeModifier> ADD_TUNGSTEN_ORE_END = key("add_tungsten_ore_end");
    public static final ResourceKey<BiomeModifier> ADD_URANIUM_ORE_OVERWORLD = key("add_uranium_ore_overworld");
    public static final ResourceKey<BiomeModifier> ADD_URANIUM_ORE_NETHER = key("add_uranium_ore_nether");
    public static final ResourceKey<BiomeModifier> ADD_URANIUM_ORE_END = key("add_uranium_ore_end");
    public static final ResourceKey<BiomeModifier> ADD_ZINC_ORE_OVERWORLD = key("add_zinc_ore_overworld");
    public static final ResourceKey<BiomeModifier> ADD_ZINC_ORE_NETHER = key("add_zinc_ore_nether");
    public static final ResourceKey<BiomeModifier> ADD_ZINC_ORE_END = key("add_zinc_ore_end");
    public static final ResourceKey<BiomeModifier> ADD_ZIRCONIUM_ORE_OVERWORLD = key("add_zirconium_ore_overworld");
    public static final ResourceKey<BiomeModifier> ADD_ZIRCONIUM_ORE_NETHER = key("add_zirconium_ore_nether");
    public static final ResourceKey<BiomeModifier> ADD_ZIRCONIUM_ORE_END = key("add_zirconium_ore_end");

    private ModBiomeModifiers() {}

    public static void bootstrap(BootstrapContext<BiomeModifier> context) {
        HolderGetter<Biome> biomes = context.lookup(Registries.BIOME);
        HolderGetter<PlacedFeature> placed = context.lookup(Registries.PLACED_FEATURE);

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
        registerMaterial(context, biomes, placed, "cobalt",
                ModPlacedFeatures.COBALT_ORE_OVERWORLD, ModPlacedFeatures.COBALT_ORE_NETHER, ModPlacedFeatures.COBALT_ORE_END);
        registerMaterial(context, biomes, placed, "indium",
                ModPlacedFeatures.INDIUM_ORE_OVERWORLD, ModPlacedFeatures.INDIUM_ORE_NETHER, ModPlacedFeatures.INDIUM_ORE_END);
        registerMaterial(context, biomes, placed, "iridium",
                ModPlacedFeatures.IRIDIUM_ORE_OVERWORLD, ModPlacedFeatures.IRIDIUM_ORE_NETHER, ModPlacedFeatures.IRIDIUM_ORE_END);
        registerMaterial(context, biomes, placed, "lead",
                ModPlacedFeatures.LEAD_ORE_OVERWORLD, ModPlacedFeatures.LEAD_ORE_NETHER, ModPlacedFeatures.LEAD_ORE_END);
        registerMaterial(context, biomes, placed, "lithium",
                ModPlacedFeatures.LITHIUM_ORE_OVERWORLD, ModPlacedFeatures.LITHIUM_ORE_NETHER, ModPlacedFeatures.LITHIUM_ORE_END);
        registerMaterial(context, biomes, placed, "magnesium",
                ModPlacedFeatures.MAGNESIUM_ORE_OVERWORLD, ModPlacedFeatures.MAGNESIUM_ORE_NETHER, ModPlacedFeatures.MAGNESIUM_ORE_END);
        registerMaterial(context, biomes, placed, "manganese",
                ModPlacedFeatures.MANGANESE_ORE_OVERWORLD, ModPlacedFeatures.MANGANESE_ORE_NETHER, ModPlacedFeatures.MANGANESE_ORE_END);
        registerMaterial(context, biomes, placed, "nickel",
                ModPlacedFeatures.NICKEL_ORE_OVERWORLD, ModPlacedFeatures.NICKEL_ORE_NETHER, ModPlacedFeatures.NICKEL_ORE_END);
        registerMaterial(context, biomes, placed, "osmium",
                ModPlacedFeatures.OSMIUM_ORE_OVERWORLD, ModPlacedFeatures.OSMIUM_ORE_NETHER, ModPlacedFeatures.OSMIUM_ORE_END);
        registerMaterial(context, biomes, placed, "platinum",
                ModPlacedFeatures.PLATINUM_ORE_OVERWORLD, ModPlacedFeatures.PLATINUM_ORE_NETHER, ModPlacedFeatures.PLATINUM_ORE_END);
        registerMaterial(context, biomes, placed, "promethium",
                ModPlacedFeatures.PROMETHIUM_ORE_OVERWORLD, ModPlacedFeatures.PROMETHIUM_ORE_NETHER, ModPlacedFeatures.PROMETHIUM_ORE_END);
        registerMaterial(context, biomes, placed, "radium",
                ModPlacedFeatures.RADIUM_ORE_OVERWORLD, ModPlacedFeatures.RADIUM_ORE_NETHER, ModPlacedFeatures.RADIUM_ORE_END);
        registerMaterial(context, biomes, placed, "rhodium",
                ModPlacedFeatures.RHODIUM_ORE_OVERWORLD, ModPlacedFeatures.RHODIUM_ORE_NETHER, ModPlacedFeatures.RHODIUM_ORE_END);
        registerMaterial(context, biomes, placed, "silver",
                ModPlacedFeatures.SILVER_ORE_OVERWORLD, ModPlacedFeatures.SILVER_ORE_NETHER, ModPlacedFeatures.SILVER_ORE_END);
        registerMaterial(context, biomes, placed, "tantalum",
                ModPlacedFeatures.TANTALUM_ORE_OVERWORLD, ModPlacedFeatures.TANTALUM_ORE_NETHER, ModPlacedFeatures.TANTALUM_ORE_END);
        registerMaterial(context, biomes, placed, "thorium",
                ModPlacedFeatures.THORIUM_ORE_OVERWORLD, ModPlacedFeatures.THORIUM_ORE_NETHER, ModPlacedFeatures.THORIUM_ORE_END);
        registerMaterial(context, biomes, placed, "tin",
                ModPlacedFeatures.TIN_ORE_OVERWORLD, ModPlacedFeatures.TIN_ORE_NETHER, ModPlacedFeatures.TIN_ORE_END);
        registerMaterial(context, biomes, placed, "titanium",
                ModPlacedFeatures.TITANIUM_ORE_OVERWORLD, ModPlacedFeatures.TITANIUM_ORE_NETHER, ModPlacedFeatures.TITANIUM_ORE_END);
        registerMaterial(context, biomes, placed, "tungsten",
                ModPlacedFeatures.TUNGSTEN_ORE_OVERWORLD, ModPlacedFeatures.TUNGSTEN_ORE_NETHER, ModPlacedFeatures.TUNGSTEN_ORE_END);
        registerMaterial(context, biomes, placed, "uranium",
                ModPlacedFeatures.URANIUM_ORE_OVERWORLD, ModPlacedFeatures.URANIUM_ORE_NETHER, ModPlacedFeatures.URANIUM_ORE_END);
        registerMaterial(context, biomes, placed, "zinc",
                ModPlacedFeatures.ZINC_ORE_OVERWORLD, ModPlacedFeatures.ZINC_ORE_NETHER, ModPlacedFeatures.ZINC_ORE_END);
        registerMaterial(context, biomes, placed, "zirconium",
                ModPlacedFeatures.ZIRCONIUM_ORE_OVERWORLD, ModPlacedFeatures.ZIRCONIUM_ORE_NETHER, ModPlacedFeatures.ZIRCONIUM_ORE_END);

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