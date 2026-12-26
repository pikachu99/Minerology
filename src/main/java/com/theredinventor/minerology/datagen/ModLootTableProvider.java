package com.theredinventor.minerology.datagen;

import com.theredinventor.minerology.registry.ModBlocks;
import com.theredinventor.minerology.registry.ModItems;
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

            // Storage blocks
            dropSelf(ModBlocks.TIN_BLOCK.get());
            dropSelf(ModBlocks.RAW_TIN_BLOCK.get());

        }

        @Override
        protected Iterable<Block> getKnownBlocks() {
            return List.of(
                    ModBlocks.TIN_ORE.get(),
                    ModBlocks.TIN_BLOCK.get(),
                    ModBlocks.RAW_TIN_BLOCK.get()
            );
        }
    }
}
