package com.theredinventor.minerology.worldgen;

import com.theredinventor.minerology.Minerology;
import com.theredinventor.minerology.registry.GemMaterials;
import com.theredinventor.minerology.registry.MysticalMetals;
import com.theredinventor.minerology.registry.MetalMaterials;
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

    private ModConfiguredFeatures() {}

    public static void bootstrap(BootstrapContext<ConfiguredFeature<?, ?>> context) {
        RuleTest stoneReplaceables = new TagMatchTest(BlockTags.STONE_ORE_REPLACEABLES);
        RuleTest deepslateReplaceables = new TagMatchTest(BlockTags.DEEPSLATE_ORE_REPLACEABLES);
        RuleTest netherrackReplaceables = new BlockMatchTest(Blocks.NETHERRACK);
        RuleTest endStoneReplaceables = new BlockMatchTest(Blocks.END_STONE);

        for (MetalMaterials.Metal metal : MetalMaterials.ALL) {
            if (metal.oreBearing()) {
                registerMetal(context, metal, ModBlocks.METALS.get(metal.id()),
                        stoneReplaceables, deepslateReplaceables, netherrackReplaceables, endStoneReplaceables);
            }
        }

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

    private static void registerMetal(
            BootstrapContext<ConfiguredFeature<?, ?>> context,
            MetalMaterials.Metal metal,
            ModBlocks.MetalBlocks blocks,
            RuleTest stoneReplaceables,
            RuleTest deepslateReplaceables,
            RuleTest netherrackReplaceables,
            RuleTest endStoneReplaceables
    ) {
        MetalMaterials.WorldgenSettings worldgen = metal.worldgen();
        List<OreConfiguration.TargetBlockState> overworldTargets = List.of(
                OreConfiguration.target(stoneReplaceables, blocks.ores().get("ore").get().defaultBlockState()),
                OreConfiguration.target(deepslateReplaceables, blocks.ores().get("deepslate_ore").get().defaultBlockState())
        );
        register(context, key(metal.id() + "_ore_overworld"), Feature.ORE,
                new OreConfiguration(overworldTargets, worldgen.overworldVeinSize()));
        register(context, key(metal.id() + "_ore_nether"), Feature.ORE,
                new OreConfiguration(netherrackReplaceables,
                        blocks.ores().get("nether_ore").get().defaultBlockState(), worldgen.netherVeinSize()));
        register(context, key(metal.id() + "_ore_end"), Feature.ORE,
                new OreConfiguration(endStoneReplaceables,
                        blocks.ores().get("end_ore").get().defaultBlockState(), worldgen.endVeinSize()));
    }

    private static ResourceKey<ConfiguredFeature<?, ?>> key(String name) {
        return ResourceKey.create(Registries.CONFIGURED_FEATURE, ResourceLocation.fromNamespaceAndPath(Minerology.MODID, name));
    }

    private static <FC extends net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration, F extends Feature<FC>>
    void register(BootstrapContext<ConfiguredFeature<?, ?>> context, ResourceKey<ConfiguredFeature<?, ?>> key, F feature, FC config) {
        context.register(key, new ConfiguredFeature<>(feature, config));
    }
}