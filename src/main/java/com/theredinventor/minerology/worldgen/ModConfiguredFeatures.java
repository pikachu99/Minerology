package com.theredinventor.minerology.worldgen;

import com.theredinventor.minerology.Minerology;
import com.theredinventor.minerology.registry.GemMaterials;
import com.theredinventor.minerology.registry.MysticalMetals;
import com.theredinventor.minerology.registry.ModBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.OreConfiguration;
import net.minecraft.world.level.levelgen.structure.templatesystem.BlockMatchTest;
import net.minecraft.world.level.levelgen.structure.templatesystem.RuleTest;
import net.minecraft.world.level.levelgen.structure.templatesystem.TagMatchTest;
import net.neoforged.neoforge.registries.DeferredBlock;

import java.util.List;

public final class ModConfiguredFeatures {

    public static final ResourceKey<ConfiguredFeature<?, ?>> ACTINIUM_ORE_OVERWORLD = key("actinium_ore_overworld");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ACTINIUM_ORE_NETHER = key("actinium_ore_nether");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ACTINIUM_ORE_END = key("actinium_ore_end");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ALUMINUM_ORE_OVERWORLD = key("aluminum_ore_overworld");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ALUMINUM_ORE_NETHER = key("aluminum_ore_nether");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ALUMINUM_ORE_END = key("aluminum_ore_end");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ANTIMONY_ORE_OVERWORLD = key("antimony_ore_overworld");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ANTIMONY_ORE_NETHER = key("antimony_ore_nether");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ANTIMONY_ORE_END = key("antimony_ore_end");
    public static final ResourceKey<ConfiguredFeature<?, ?>> BISMUTH_ORE_OVERWORLD = key("bismuth_ore_overworld");
    public static final ResourceKey<ConfiguredFeature<?, ?>> BISMUTH_ORE_NETHER = key("bismuth_ore_nether");
    public static final ResourceKey<ConfiguredFeature<?, ?>> BISMUTH_ORE_END = key("bismuth_ore_end");
    public static final ResourceKey<ConfiguredFeature<?, ?>> CHROMIUM_ORE_OVERWORLD = key("chromium_ore_overworld");
    public static final ResourceKey<ConfiguredFeature<?, ?>> CHROMIUM_ORE_NETHER = key("chromium_ore_nether");
    public static final ResourceKey<ConfiguredFeature<?, ?>> CHROMIUM_ORE_END = key("chromium_ore_end");
    public static final ResourceKey<ConfiguredFeature<?, ?>> COBALT_ORE_OVERWORLD = key("cobalt_ore_overworld");
    public static final ResourceKey<ConfiguredFeature<?, ?>> COBALT_ORE_NETHER = key("cobalt_ore_nether");
    public static final ResourceKey<ConfiguredFeature<?, ?>> COBALT_ORE_END = key("cobalt_ore_end");
    public static final ResourceKey<ConfiguredFeature<?, ?>> INDIUM_ORE_OVERWORLD = key("indium_ore_overworld");
    public static final ResourceKey<ConfiguredFeature<?, ?>> INDIUM_ORE_NETHER = key("indium_ore_nether");
    public static final ResourceKey<ConfiguredFeature<?, ?>> INDIUM_ORE_END = key("indium_ore_end");
    public static final ResourceKey<ConfiguredFeature<?, ?>> IRIDIUM_ORE_OVERWORLD = key("iridium_ore_overworld");
    public static final ResourceKey<ConfiguredFeature<?, ?>> IRIDIUM_ORE_NETHER = key("iridium_ore_nether");
    public static final ResourceKey<ConfiguredFeature<?, ?>> IRIDIUM_ORE_END = key("iridium_ore_end");
    public static final ResourceKey<ConfiguredFeature<?, ?>> LEAD_ORE_OVERWORLD = key("lead_ore_overworld");
    public static final ResourceKey<ConfiguredFeature<?, ?>> LEAD_ORE_NETHER = key("lead_ore_nether");
    public static final ResourceKey<ConfiguredFeature<?, ?>> LEAD_ORE_END = key("lead_ore_end");
    public static final ResourceKey<ConfiguredFeature<?, ?>> LITHIUM_ORE_OVERWORLD = key("lithium_ore_overworld");
    public static final ResourceKey<ConfiguredFeature<?, ?>> LITHIUM_ORE_NETHER = key("lithium_ore_nether");
    public static final ResourceKey<ConfiguredFeature<?, ?>> LITHIUM_ORE_END = key("lithium_ore_end");
    public static final ResourceKey<ConfiguredFeature<?, ?>> MAGNESIUM_ORE_OVERWORLD = key("magnesium_ore_overworld");
    public static final ResourceKey<ConfiguredFeature<?, ?>> MAGNESIUM_ORE_NETHER = key("magnesium_ore_nether");
    public static final ResourceKey<ConfiguredFeature<?, ?>> MAGNESIUM_ORE_END = key("magnesium_ore_end");
    public static final ResourceKey<ConfiguredFeature<?, ?>> MANGANESE_ORE_OVERWORLD = key("manganese_ore_overworld");
    public static final ResourceKey<ConfiguredFeature<?, ?>> MANGANESE_ORE_NETHER = key("manganese_ore_nether");
    public static final ResourceKey<ConfiguredFeature<?, ?>> MANGANESE_ORE_END = key("manganese_ore_end");
    public static final ResourceKey<ConfiguredFeature<?, ?>> NICKEL_ORE_OVERWORLD = key("nickel_ore_overworld");
    public static final ResourceKey<ConfiguredFeature<?, ?>> NICKEL_ORE_NETHER = key("nickel_ore_nether");
    public static final ResourceKey<ConfiguredFeature<?, ?>> NICKEL_ORE_END = key("nickel_ore_end");
    public static final ResourceKey<ConfiguredFeature<?, ?>> OSMIUM_ORE_OVERWORLD = key("osmium_ore_overworld");
    public static final ResourceKey<ConfiguredFeature<?, ?>> OSMIUM_ORE_NETHER = key("osmium_ore_nether");
    public static final ResourceKey<ConfiguredFeature<?, ?>> OSMIUM_ORE_END = key("osmium_ore_end");
    public static final ResourceKey<ConfiguredFeature<?, ?>> PLATINUM_ORE_OVERWORLD = key("platinum_ore_overworld");
    public static final ResourceKey<ConfiguredFeature<?, ?>> PLATINUM_ORE_NETHER = key("platinum_ore_nether");
    public static final ResourceKey<ConfiguredFeature<?, ?>> PLATINUM_ORE_END = key("platinum_ore_end");
    public static final ResourceKey<ConfiguredFeature<?, ?>> PROMETHIUM_ORE_OVERWORLD = key("promethium_ore_overworld");
    public static final ResourceKey<ConfiguredFeature<?, ?>> PROMETHIUM_ORE_NETHER = key("promethium_ore_nether");
    public static final ResourceKey<ConfiguredFeature<?, ?>> PROMETHIUM_ORE_END = key("promethium_ore_end");
    public static final ResourceKey<ConfiguredFeature<?, ?>> RADIUM_ORE_OVERWORLD = key("radium_ore_overworld");
    public static final ResourceKey<ConfiguredFeature<?, ?>> RADIUM_ORE_NETHER = key("radium_ore_nether");
    public static final ResourceKey<ConfiguredFeature<?, ?>> RADIUM_ORE_END = key("radium_ore_end");
    public static final ResourceKey<ConfiguredFeature<?, ?>> RHODIUM_ORE_OVERWORLD = key("rhodium_ore_overworld");
    public static final ResourceKey<ConfiguredFeature<?, ?>> RHODIUM_ORE_NETHER = key("rhodium_ore_nether");
    public static final ResourceKey<ConfiguredFeature<?, ?>> RHODIUM_ORE_END = key("rhodium_ore_end");
    public static final ResourceKey<ConfiguredFeature<?, ?>> SILVER_ORE_OVERWORLD = key("silver_ore_overworld");
    public static final ResourceKey<ConfiguredFeature<?, ?>> SILVER_ORE_NETHER = key("silver_ore_nether");
    public static final ResourceKey<ConfiguredFeature<?, ?>> SILVER_ORE_END = key("silver_ore_end");
    public static final ResourceKey<ConfiguredFeature<?, ?>> TANTALUM_ORE_OVERWORLD = key("tantalum_ore_overworld");
    public static final ResourceKey<ConfiguredFeature<?, ?>> TANTALUM_ORE_NETHER = key("tantalum_ore_nether");
    public static final ResourceKey<ConfiguredFeature<?, ?>> TANTALUM_ORE_END = key("tantalum_ore_end");
    public static final ResourceKey<ConfiguredFeature<?, ?>> THORIUM_ORE_OVERWORLD = key("thorium_ore_overworld");
    public static final ResourceKey<ConfiguredFeature<?, ?>> THORIUM_ORE_NETHER = key("thorium_ore_nether");
    public static final ResourceKey<ConfiguredFeature<?, ?>> THORIUM_ORE_END = key("thorium_ore_end");
    public static final ResourceKey<ConfiguredFeature<?, ?>> TIN_ORE_OVERWORLD = key("tin_ore_overworld");
    public static final ResourceKey<ConfiguredFeature<?, ?>> TIN_ORE_NETHER = key("tin_ore_nether");
    public static final ResourceKey<ConfiguredFeature<?, ?>> TIN_ORE_END = key("tin_ore_end");
    public static final ResourceKey<ConfiguredFeature<?, ?>> TITANIUM_ORE_OVERWORLD = key("titanium_ore_overworld");
    public static final ResourceKey<ConfiguredFeature<?, ?>> TITANIUM_ORE_NETHER = key("titanium_ore_nether");
    public static final ResourceKey<ConfiguredFeature<?, ?>> TITANIUM_ORE_END = key("titanium_ore_end");
    public static final ResourceKey<ConfiguredFeature<?, ?>> TUNGSTEN_ORE_OVERWORLD = key("tungsten_ore_overworld");
    public static final ResourceKey<ConfiguredFeature<?, ?>> TUNGSTEN_ORE_NETHER = key("tungsten_ore_nether");
    public static final ResourceKey<ConfiguredFeature<?, ?>> TUNGSTEN_ORE_END = key("tungsten_ore_end");
    public static final ResourceKey<ConfiguredFeature<?, ?>> URANIUM_ORE_OVERWORLD = key("uranium_ore_overworld");
    public static final ResourceKey<ConfiguredFeature<?, ?>> URANIUM_ORE_NETHER = key("uranium_ore_nether");
    public static final ResourceKey<ConfiguredFeature<?, ?>> URANIUM_ORE_END = key("uranium_ore_end");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ZINC_ORE_OVERWORLD = key("zinc_ore_overworld");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ZINC_ORE_NETHER = key("zinc_ore_nether");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ZINC_ORE_END = key("zinc_ore_end");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ZIRCONIUM_ORE_OVERWORLD = key("zirconium_ore_overworld");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ZIRCONIUM_ORE_NETHER = key("zirconium_ore_nether");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ZIRCONIUM_ORE_END = key("zirconium_ore_end");

    private ModConfiguredFeatures() {}

    public static void bootstrap(BootstrapContext<ConfiguredFeature<?, ?>> context) {
        RuleTest stoneReplaceables = new TagMatchTest(BlockTags.STONE_ORE_REPLACEABLES);
        RuleTest deepslateReplaceables = new TagMatchTest(BlockTags.DEEPSLATE_ORE_REPLACEABLES);
        RuleTest netherrackReplaceables = new BlockMatchTest(Blocks.NETHERRACK);
        RuleTest endStoneReplaceables = new BlockMatchTest(Blocks.END_STONE);

        registerMaterial(context, ModBlocks.ACTINIUM_ORE, ModBlocks.DEEPSLATE_ACTINIUM_ORE, ModBlocks.NETHER_ACTINIUM_ORE, ModBlocks.END_ACTINIUM_ORE,
                ACTINIUM_ORE_OVERWORLD, ACTINIUM_ORE_NETHER, ACTINIUM_ORE_END, stoneReplaceables, deepslateReplaceables, netherrackReplaceables, endStoneReplaceables);
        registerMaterial(context, ModBlocks.ALUMINUM_ORE, ModBlocks.DEEPSLATE_ALUMINUM_ORE, ModBlocks.NETHER_ALUMINUM_ORE, ModBlocks.END_ALUMINUM_ORE,
                ALUMINUM_ORE_OVERWORLD, ALUMINUM_ORE_NETHER, ALUMINUM_ORE_END, stoneReplaceables, deepslateReplaceables, netherrackReplaceables, endStoneReplaceables);
        registerMaterial(context, ModBlocks.ANTIMONY_ORE, ModBlocks.DEEPSLATE_ANTIMONY_ORE, ModBlocks.NETHER_ANTIMONY_ORE, ModBlocks.END_ANTIMONY_ORE,
                ANTIMONY_ORE_OVERWORLD, ANTIMONY_ORE_NETHER, ANTIMONY_ORE_END, stoneReplaceables, deepslateReplaceables, netherrackReplaceables, endStoneReplaceables);
        registerMaterial(context, ModBlocks.BISMUTH_ORE, ModBlocks.DEEPSLATE_BISMUTH_ORE, ModBlocks.NETHER_BISMUTH_ORE, ModBlocks.END_BISMUTH_ORE,
                BISMUTH_ORE_OVERWORLD, BISMUTH_ORE_NETHER, BISMUTH_ORE_END, stoneReplaceables, deepslateReplaceables, netherrackReplaceables, endStoneReplaceables);
        registerMaterial(context, ModBlocks.CHROMIUM_ORE, ModBlocks.DEEPSLATE_CHROMIUM_ORE, ModBlocks.NETHER_CHROMIUM_ORE, ModBlocks.END_CHROMIUM_ORE,
                CHROMIUM_ORE_OVERWORLD, CHROMIUM_ORE_NETHER, CHROMIUM_ORE_END, stoneReplaceables, deepslateReplaceables, netherrackReplaceables, endStoneReplaceables);
        registerMaterial(context, ModBlocks.COBALT_ORE, ModBlocks.DEEPSLATE_COBALT_ORE, ModBlocks.NETHER_COBALT_ORE, ModBlocks.END_COBALT_ORE,
                COBALT_ORE_OVERWORLD, COBALT_ORE_NETHER, COBALT_ORE_END, stoneReplaceables, deepslateReplaceables, netherrackReplaceables, endStoneReplaceables);
        registerMaterial(context, ModBlocks.INDIUM_ORE, ModBlocks.DEEPSLATE_INDIUM_ORE, ModBlocks.NETHER_INDIUM_ORE, ModBlocks.END_INDIUM_ORE,
                INDIUM_ORE_OVERWORLD, INDIUM_ORE_NETHER, INDIUM_ORE_END, stoneReplaceables, deepslateReplaceables, netherrackReplaceables, endStoneReplaceables);
        registerMaterial(context, ModBlocks.IRIDIUM_ORE, ModBlocks.DEEPSLATE_IRIDIUM_ORE, ModBlocks.NETHER_IRIDIUM_ORE, ModBlocks.END_IRIDIUM_ORE,
                IRIDIUM_ORE_OVERWORLD, IRIDIUM_ORE_NETHER, IRIDIUM_ORE_END, stoneReplaceables, deepslateReplaceables, netherrackReplaceables, endStoneReplaceables);
        registerMaterial(context, ModBlocks.LEAD_ORE, ModBlocks.DEEPSLATE_LEAD_ORE, ModBlocks.NETHER_LEAD_ORE, ModBlocks.END_LEAD_ORE,
                LEAD_ORE_OVERWORLD, LEAD_ORE_NETHER, LEAD_ORE_END, stoneReplaceables, deepslateReplaceables, netherrackReplaceables, endStoneReplaceables);
        registerMaterial(context, ModBlocks.LITHIUM_ORE, ModBlocks.DEEPSLATE_LITHIUM_ORE, ModBlocks.NETHER_LITHIUM_ORE, ModBlocks.END_LITHIUM_ORE,
                LITHIUM_ORE_OVERWORLD, LITHIUM_ORE_NETHER, LITHIUM_ORE_END, stoneReplaceables, deepslateReplaceables, netherrackReplaceables, endStoneReplaceables);
        registerMaterial(context, ModBlocks.MAGNESIUM_ORE, ModBlocks.DEEPSLATE_MAGNESIUM_ORE, ModBlocks.NETHER_MAGNESIUM_ORE, ModBlocks.END_MAGNESIUM_ORE,
                MAGNESIUM_ORE_OVERWORLD, MAGNESIUM_ORE_NETHER, MAGNESIUM_ORE_END, stoneReplaceables, deepslateReplaceables, netherrackReplaceables, endStoneReplaceables);
        registerMaterial(context, ModBlocks.MANGANESE_ORE, ModBlocks.DEEPSLATE_MANGANESE_ORE, ModBlocks.NETHER_MANGANESE_ORE, ModBlocks.END_MANGANESE_ORE,
                MANGANESE_ORE_OVERWORLD, MANGANESE_ORE_NETHER, MANGANESE_ORE_END, stoneReplaceables, deepslateReplaceables, netherrackReplaceables, endStoneReplaceables);
        registerMaterial(context, ModBlocks.NICKEL_ORE, ModBlocks.DEEPSLATE_NICKEL_ORE, ModBlocks.NETHER_NICKEL_ORE, ModBlocks.END_NICKEL_ORE,
                NICKEL_ORE_OVERWORLD, NICKEL_ORE_NETHER, NICKEL_ORE_END, stoneReplaceables, deepslateReplaceables, netherrackReplaceables, endStoneReplaceables);
        registerMaterial(context, ModBlocks.OSMIUM_ORE, ModBlocks.DEEPSLATE_OSMIUM_ORE, ModBlocks.NETHER_OSMIUM_ORE, ModBlocks.END_OSMIUM_ORE,
                OSMIUM_ORE_OVERWORLD, OSMIUM_ORE_NETHER, OSMIUM_ORE_END, stoneReplaceables, deepslateReplaceables, netherrackReplaceables, endStoneReplaceables);
        registerMaterial(context, ModBlocks.PLATINUM_ORE, ModBlocks.DEEPSLATE_PLATINUM_ORE, ModBlocks.NETHER_PLATINUM_ORE, ModBlocks.END_PLATINUM_ORE,
                PLATINUM_ORE_OVERWORLD, PLATINUM_ORE_NETHER, PLATINUM_ORE_END, stoneReplaceables, deepslateReplaceables, netherrackReplaceables, endStoneReplaceables);
        registerMaterial(context, ModBlocks.PROMETHIUM_ORE, ModBlocks.DEEPSLATE_PROMETHIUM_ORE, ModBlocks.NETHER_PROMETHIUM_ORE, ModBlocks.END_PROMETHIUM_ORE,
                PROMETHIUM_ORE_OVERWORLD, PROMETHIUM_ORE_NETHER, PROMETHIUM_ORE_END, stoneReplaceables, deepslateReplaceables, netherrackReplaceables, endStoneReplaceables);
        registerMaterial(context, ModBlocks.RADIUM_ORE, ModBlocks.DEEPSLATE_RADIUM_ORE, ModBlocks.NETHER_RADIUM_ORE, ModBlocks.END_RADIUM_ORE,
                RADIUM_ORE_OVERWORLD, RADIUM_ORE_NETHER, RADIUM_ORE_END, stoneReplaceables, deepslateReplaceables, netherrackReplaceables, endStoneReplaceables);
        registerMaterial(context, ModBlocks.RHODIUM_ORE, ModBlocks.DEEPSLATE_RHODIUM_ORE, ModBlocks.NETHER_RHODIUM_ORE, ModBlocks.END_RHODIUM_ORE,
                RHODIUM_ORE_OVERWORLD, RHODIUM_ORE_NETHER, RHODIUM_ORE_END, stoneReplaceables, deepslateReplaceables, netherrackReplaceables, endStoneReplaceables);
        registerMaterial(context, ModBlocks.SILVER_ORE, ModBlocks.DEEPSLATE_SILVER_ORE, ModBlocks.NETHER_SILVER_ORE, ModBlocks.END_SILVER_ORE,
                SILVER_ORE_OVERWORLD, SILVER_ORE_NETHER, SILVER_ORE_END, stoneReplaceables, deepslateReplaceables, netherrackReplaceables, endStoneReplaceables);
        registerMaterial(context, ModBlocks.TANTALUM_ORE, ModBlocks.DEEPSLATE_TANTALUM_ORE, ModBlocks.NETHER_TANTALUM_ORE, ModBlocks.END_TANTALUM_ORE,
                TANTALUM_ORE_OVERWORLD, TANTALUM_ORE_NETHER, TANTALUM_ORE_END, stoneReplaceables, deepslateReplaceables, netherrackReplaceables, endStoneReplaceables);
        registerMaterial(context, ModBlocks.THORIUM_ORE, ModBlocks.DEEPSLATE_THORIUM_ORE, ModBlocks.NETHER_THORIUM_ORE, ModBlocks.END_THORIUM_ORE,
                THORIUM_ORE_OVERWORLD, THORIUM_ORE_NETHER, THORIUM_ORE_END, stoneReplaceables, deepslateReplaceables, netherrackReplaceables, endStoneReplaceables);
        registerMaterial(context, ModBlocks.TIN_ORE, ModBlocks.DEEPSLATE_TIN_ORE, ModBlocks.NETHER_TIN_ORE, ModBlocks.END_TIN_ORE,
                TIN_ORE_OVERWORLD, TIN_ORE_NETHER, TIN_ORE_END, stoneReplaceables, deepslateReplaceables, netherrackReplaceables, endStoneReplaceables);
        registerMaterial(context, ModBlocks.TITANIUM_ORE, ModBlocks.DEEPSLATE_TITANIUM_ORE, ModBlocks.NETHER_TITANIUM_ORE, ModBlocks.END_TITANIUM_ORE,
                TITANIUM_ORE_OVERWORLD, TITANIUM_ORE_NETHER, TITANIUM_ORE_END, stoneReplaceables, deepslateReplaceables, netherrackReplaceables, endStoneReplaceables);
        registerMaterial(context, ModBlocks.TUNGSTEN_ORE, ModBlocks.DEEPSLATE_TUNGSTEN_ORE, ModBlocks.NETHER_TUNGSTEN_ORE, ModBlocks.END_TUNGSTEN_ORE,
                TUNGSTEN_ORE_OVERWORLD, TUNGSTEN_ORE_NETHER, TUNGSTEN_ORE_END, stoneReplaceables, deepslateReplaceables, netherrackReplaceables, endStoneReplaceables);
        registerMaterial(context, ModBlocks.URANIUM_ORE, ModBlocks.DEEPSLATE_URANIUM_ORE, ModBlocks.NETHER_URANIUM_ORE, ModBlocks.END_URANIUM_ORE,
                URANIUM_ORE_OVERWORLD, URANIUM_ORE_NETHER, URANIUM_ORE_END, stoneReplaceables, deepslateReplaceables, netherrackReplaceables, endStoneReplaceables);
        registerMaterial(context, ModBlocks.ZINC_ORE, ModBlocks.DEEPSLATE_ZINC_ORE, ModBlocks.NETHER_ZINC_ORE, ModBlocks.END_ZINC_ORE,
                ZINC_ORE_OVERWORLD, ZINC_ORE_NETHER, ZINC_ORE_END, stoneReplaceables, deepslateReplaceables, netherrackReplaceables, endStoneReplaceables);
        registerMaterial(context, ModBlocks.ZIRCONIUM_ORE, ModBlocks.DEEPSLATE_ZIRCONIUM_ORE, ModBlocks.NETHER_ZIRCONIUM_ORE, ModBlocks.END_ZIRCONIUM_ORE,
                ZIRCONIUM_ORE_OVERWORLD, ZIRCONIUM_ORE_NETHER, ZIRCONIUM_ORE_END, stoneReplaceables, deepslateReplaceables, netherrackReplaceables, endStoneReplaceables);

        for (GemMaterials.Gem gem : GemMaterials.ALL) {
            if (!gem.oreBearing() || gem.worldgenDimension() == GemMaterials.WorldgenDimension.NONE) {
                continue;
            }
            ModBlocks.GemBlocks gemBlocks = ModBlocks.GEMS.get(gem.id());
            if (gem.worldgenDimension() == GemMaterials.WorldgenDimension.OVERWORLD) {
                List<OreConfiguration.TargetBlockState> targets = List.of(
                        OreConfiguration.target(stoneReplaceables, gemBlocks.ores().get("ore").get().defaultBlockState()),
                        OreConfiguration.target(deepslateReplaceables, gemBlocks.ores().get("deepslate_ore").get().defaultBlockState())
                );
                register(context, key(gem.id() + "_ore_overworld"), Feature.ORE,
                        new OreConfiguration(targets, gem.veinSize()));
            } else if (gem.worldgenDimension() == GemMaterials.WorldgenDimension.NETHER) {
                register(context, key(gem.id() + "_ore_nether"), Feature.ORE,
                        new OreConfiguration(netherrackReplaceables,
                                gemBlocks.ores().get("nether_ore").get().defaultBlockState(), gem.veinSize()));
            }
        }

        for (MysticalMetals.Metal metal : MysticalMetals.ALL) {
            if (!metal.oreBearing() || metal.worldgenDimension() == MysticalMetals.WorldgenDimension.NONE) {
                continue;
            }
            ModBlocks.MysticalMetalBlocks metalBlocks = ModBlocks.MYSTICAL_METALS.get(metal.id());
            switch (metal.worldgenDimension()) {
                case OVERWORLD -> {
                    List<OreConfiguration.TargetBlockState> targets = List.of(
                            OreConfiguration.target(stoneReplaceables, metalBlocks.ores().get("ore").get().defaultBlockState()),
                            OreConfiguration.target(deepslateReplaceables, metalBlocks.ores().get("deepslate_ore").get().defaultBlockState())
                    );
                    register(context, key(metal.id() + "_ore_overworld"), Feature.ORE,
                            new OreConfiguration(targets, metal.veinSize()));
                }
                case NETHER -> register(context, key(metal.id() + "_ore_nether"), Feature.ORE,
                        new OreConfiguration(netherrackReplaceables,
                                metalBlocks.ores().get("nether_ore").get().defaultBlockState(), metal.veinSize()));
                case END -> register(context, key(metal.id() + "_ore_end"), Feature.ORE,
                        new OreConfiguration(endStoneReplaceables,
                                metalBlocks.ores().get("end_ore").get().defaultBlockState(), metal.veinSize()));
                case NONE -> {
                }
            }
        }
    }

    private static void registerMaterial(
            BootstrapContext<ConfiguredFeature<?, ?>> context,
            DeferredBlock<Block> ore,
            DeferredBlock<Block> deepslateOre,
            DeferredBlock<Block> netherOre,
            DeferredBlock<Block> endOre,
            ResourceKey<ConfiguredFeature<?, ?>> overworldKey,
            ResourceKey<ConfiguredFeature<?, ?>> netherKey,
            ResourceKey<ConfiguredFeature<?, ?>> endKey,
            RuleTest stoneReplaceables,
            RuleTest deepslateReplaceables,
            RuleTest netherrackReplaceables,
            RuleTest endStoneReplaceables
    ) {
        List<OreConfiguration.TargetBlockState> targets = List.of(
                OreConfiguration.target(stoneReplaceables, ore.get().defaultBlockState()),
                OreConfiguration.target(deepslateReplaceables, deepslateOre.get().defaultBlockState())
        );
        register(context, overworldKey, Feature.ORE, new OreConfiguration(targets, 9));
        register(context, netherKey, Feature.ORE, new OreConfiguration(netherrackReplaceables, netherOre.get().defaultBlockState(), 8));
        register(context, endKey, Feature.ORE, new OreConfiguration(endStoneReplaceables, endOre.get().defaultBlockState(), 7));
    }

    private static ResourceKey<ConfiguredFeature<?, ?>> key(String name) {
        return ResourceKey.create(Registries.CONFIGURED_FEATURE, ResourceLocation.fromNamespaceAndPath(Minerology.MODID, name));
    }

    private static <FC extends net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration, F extends Feature<FC>>
    void register(BootstrapContext<ConfiguredFeature<?, ?>> context, ResourceKey<ConfiguredFeature<?, ?>> key, F feature, FC config) {
        context.register(key, new ConfiguredFeature<>(feature, config));
    }
}