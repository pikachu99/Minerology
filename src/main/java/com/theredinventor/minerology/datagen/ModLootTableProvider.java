package com.theredinventor.minerology.datagen;

import com.theredinventor.minerology.registry.ModBlocks;
import com.theredinventor.minerology.registry.ModItems;
import net.minecraft.world.item.Item;
import com.theredinventor.minerology.registry.GemMaterials;
import com.theredinventor.minerology.registry.MetalMaterials;
import com.theredinventor.minerology.registry.MysticalMetals;
import com.theredinventor.minerology.registry.AlloyMaterials;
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
            for (MetalMaterials.Metal metal : MetalMaterials.ALL) {
                ModBlocks.MetalBlocks metalBlocks = ModBlocks.METALS.get(metal.id());
                if (metal.oreBearing()) {
                    Item raw = ModItems.METALS.get(metal.id()).raw().orElseThrow().get();
                    for (var ore : metalBlocks.ores().values()) {
                        add(ore.get(), block -> createOreDrop(ore.get(), raw));
                    }
                    dropSelf(metalBlocks.rawStorage().orElseThrow().get());
                }
                dropSelf(metalBlocks.storage().get());
            }

            for (GemMaterials.Gem gem : GemMaterials.ALL) {
                ModBlocks.GemBlocks gemBlocks = ModBlocks.GEMS.get(gem.id());
                if (gem.oreBearing()) {
                    for (var ore : gemBlocks.ores().values()) {
                        add(ore.get(), block -> createOreDrop(ore.get(), ModItems.GEMS.get(gem.id()).get()));
                    }
                }
                dropSelf(gemBlocks.storage().get());
            }

            for (MysticalMetals.Metal metal : MysticalMetals.ALL) {
                ModBlocks.MysticalMetalBlocks metalBlocks = ModBlocks.MYSTICAL_METALS.get(metal.id());
                ModItems.MysticalMetalItems metalItems = ModItems.MYSTICAL_METALS.get(metal.id());
                if (metal.oreBearing()) {
                    for (var ore : metalBlocks.ores().values()) {
                        add(ore.get(), block -> createOreDrop(ore.get(), metalItems.raw().orElseThrow().get()));
                    }
                    dropSelf(metalBlocks.rawStorage().orElseThrow().get());
                }
                dropSelf(metalBlocks.storage().get());
            }

            for (AlloyMaterials.Alloy alloy : AlloyMaterials.ALL) {
                dropSelf(ModBlocks.ALLOYS.get(alloy.id()).get());
            }
        }

        @Override
        protected Iterable<Block> getKnownBlocks() {
            return ModBlocks.BLOCKS.getEntries().stream()
                    .map(Holder::value)
                    .toList();
        }
    }
}
