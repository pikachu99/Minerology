package com.theredinventor.minerology.datagen;

import com.theredinventor.minerology.registry.ModBlocks;
import com.theredinventor.minerology.registry.ModItems;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;

import java.util.List;
import java.util.Set;
import java.util.concurrent.CompletableFuture;

public class ModLootTableProvider extends LootTableProvider {
    public ModLootTableProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(
                output,
                Set.of(),
                List.of(
                        new SubProviderEntry(ModBlockLoot::new, LootContextParamSets.BLOCK)
                ),
                registries
        );
    }

    public static class ModBlockLoot extends BlockLootSubProvider {
        protected ModBlockLoot(HolderLookup.Provider registries) {
            super(Set.of(), FeatureFlags.REGISTRY.allFlags(), registries);
        }

        @Override
        protected void generate() {
            // Ores drops
            add(ModBlocks.TIN_ORE.get(), block -> createOreDrop(ModBlocks.TIN_ORE.get(), ModItems.RAW_TIN.get()));
            add(ModBlocks.DEEPSLATE_TIN_ORE.get(), block -> createOreDrop(ModBlocks.DEEPSLATE_TIN_ORE.get(), ModItems.RAW_TIN.get()));
            add(ModBlocks.NETHER_TIN_ORE.get(), block -> createOreDrop(ModBlocks.NETHER_TIN_ORE.get(), ModItems.RAW_TIN.get()));
            add(ModBlocks.END_TIN_ORE.get(), block -> createOreDrop(ModBlocks.END_TIN_ORE.get(), ModItems.RAW_TIN.get()));

            add(ModBlocks.ACTINIUM_ORE.get(), block -> createOreDrop(ModBlocks.ACTINIUM_ORE.get(), ModItems.RAW_ACTINIUM.get()));
            add(ModBlocks.DEEPSLATE_ACTINIUM_ORE.get(), block -> createOreDrop(ModBlocks.DEEPSLATE_ACTINIUM_ORE.get(), ModItems.RAW_ACTINIUM.get()));
            add(ModBlocks.NETHER_ACTINIUM_ORE.get(), block -> createOreDrop(ModBlocks.NETHER_ACTINIUM_ORE.get(), ModItems.RAW_ACTINIUM.get()));
            add(ModBlocks.END_ACTINIUM_ORE.get(), block -> createOreDrop(ModBlocks.END_ACTINIUM_ORE.get(), ModItems.RAW_ACTINIUM.get()));
            add(ModBlocks.ALUMINUM_ORE.get(), block -> createOreDrop(ModBlocks.ALUMINUM_ORE.get(), ModItems.RAW_ALUMINUM.get()));
            add(ModBlocks.DEEPSLATE_ALUMINUM_ORE.get(), block -> createOreDrop(ModBlocks.DEEPSLATE_ALUMINUM_ORE.get(), ModItems.RAW_ALUMINUM.get()));
            add(ModBlocks.NETHER_ALUMINUM_ORE.get(), block -> createOreDrop(ModBlocks.NETHER_ALUMINUM_ORE.get(), ModItems.RAW_ALUMINUM.get()));
            add(ModBlocks.END_ALUMINUM_ORE.get(), block -> createOreDrop(ModBlocks.END_ALUMINUM_ORE.get(), ModItems.RAW_ALUMINUM.get()));
            add(ModBlocks.ANTIMONY_ORE.get(), block -> createOreDrop(ModBlocks.ANTIMONY_ORE.get(), ModItems.RAW_ANTIMONY.get()));
            add(ModBlocks.DEEPSLATE_ANTIMONY_ORE.get(), block -> createOreDrop(ModBlocks.DEEPSLATE_ANTIMONY_ORE.get(), ModItems.RAW_ANTIMONY.get()));
            add(ModBlocks.NETHER_ANTIMONY_ORE.get(), block -> createOreDrop(ModBlocks.NETHER_ANTIMONY_ORE.get(), ModItems.RAW_ANTIMONY.get()));
            add(ModBlocks.END_ANTIMONY_ORE.get(), block -> createOreDrop(ModBlocks.END_ANTIMONY_ORE.get(), ModItems.RAW_ANTIMONY.get()));
            add(ModBlocks.BISMUTH_ORE.get(), block -> createOreDrop(ModBlocks.BISMUTH_ORE.get(), ModItems.RAW_BISMUTH.get()));
            add(ModBlocks.DEEPSLATE_BISMUTH_ORE.get(), block -> createOreDrop(ModBlocks.DEEPSLATE_BISMUTH_ORE.get(), ModItems.RAW_BISMUTH.get()));
            add(ModBlocks.NETHER_BISMUTH_ORE.get(), block -> createOreDrop(ModBlocks.NETHER_BISMUTH_ORE.get(), ModItems.RAW_BISMUTH.get()));
            add(ModBlocks.END_BISMUTH_ORE.get(), block -> createOreDrop(ModBlocks.END_BISMUTH_ORE.get(), ModItems.RAW_BISMUTH.get()));
            add(ModBlocks.CHROMIUM_ORE.get(), block -> createOreDrop(ModBlocks.CHROMIUM_ORE.get(), ModItems.RAW_CHROMIUM.get()));
            add(ModBlocks.DEEPSLATE_CHROMIUM_ORE.get(), block -> createOreDrop(ModBlocks.DEEPSLATE_CHROMIUM_ORE.get(), ModItems.RAW_CHROMIUM.get()));
            add(ModBlocks.NETHER_CHROMIUM_ORE.get(), block -> createOreDrop(ModBlocks.NETHER_CHROMIUM_ORE.get(), ModItems.RAW_CHROMIUM.get()));
            add(ModBlocks.END_CHROMIUM_ORE.get(), block -> createOreDrop(ModBlocks.END_CHROMIUM_ORE.get(), ModItems.RAW_CHROMIUM.get()));

            // Storage blocks
            dropSelf(ModBlocks.TIN_BLOCK.get());
            dropSelf(ModBlocks.RAW_TIN_BLOCK.get());
            dropSelf(ModBlocks.ACTINIUM_BLOCK.get());
            dropSelf(ModBlocks.RAW_ACTINIUM_BLOCK.get());
            dropSelf(ModBlocks.ALUMINUM_BLOCK.get());
            dropSelf(ModBlocks.RAW_ALUMINUM_BLOCK.get());
            dropSelf(ModBlocks.ANTIMONY_BLOCK.get());
            dropSelf(ModBlocks.RAW_ANTIMONY_BLOCK.get());
            dropSelf(ModBlocks.BISMUTH_BLOCK.get());
            dropSelf(ModBlocks.RAW_BISMUTH_BLOCK.get());
            dropSelf(ModBlocks.CHROMIUM_BLOCK.get());
            dropSelf(ModBlocks.RAW_CHROMIUM_BLOCK.get());
        }

        @Override
        protected Iterable<Block> getKnownBlocks() {
            return ModBlocks.BLOCKS.getEntries().stream()
                    .map(Holder::value)
                    .toList();
        }
    }
}
