package com.theredinventor.minerology.worldgen;

import com.theredinventor.minerology.Minerology;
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

    public static final ResourceKey<ConfiguredFeature<?, ?>> TIN_ORE_OVERWORLD = key("tin_ore_overworld");
    public static final ResourceKey<ConfiguredFeature<?, ?>> TIN_ORE_NETHER = key("tin_ore_nether");
    public static final ResourceKey<ConfiguredFeature<?, ?>> TIN_ORE_END = key("tin_ore_end");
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

    private ModConfiguredFeatures() {}

    public static void bootstrap(BootstrapContext<ConfiguredFeature<?, ?>> context) {
        RuleTest stoneReplaceables = new TagMatchTest(BlockTags.STONE_ORE_REPLACEABLES);
        RuleTest deepslateReplaceables = new TagMatchTest(BlockTags.DEEPSLATE_ORE_REPLACEABLES);
        RuleTest netherrackReplaceables = new BlockMatchTest(Blocks.NETHERRACK);
        RuleTest endStoneReplaceables = new BlockMatchTest(Blocks.END_STONE);

        List<OreConfiguration.TargetBlockState> overworldTargets = List.of(
                OreConfiguration.target(stoneReplaceables, ModBlocks.TIN_ORE.get().defaultBlockState()),
                OreConfiguration.target(deepslateReplaceables, ModBlocks.DEEPSLATE_TIN_ORE.get().defaultBlockState())
        );

        register(context, TIN_ORE_OVERWORLD, Feature.ORE, new OreConfiguration(overworldTargets, 9));
        register(context, TIN_ORE_NETHER, Feature.ORE, new OreConfiguration(netherrackReplaceables, ModBlocks.NETHER_TIN_ORE.get().defaultBlockState(), 8));
        register(context, TIN_ORE_END, Feature.ORE, new OreConfiguration(endStoneReplaceables, ModBlocks.END_TIN_ORE.get().defaultBlockState(), 7));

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