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
            add(ModBlocks.COBALT_ORE.get(), block -> createOreDrop(ModBlocks.COBALT_ORE.get(), ModItems.RAW_COBALT.get()));
            add(ModBlocks.DEEPSLATE_COBALT_ORE.get(), block -> createOreDrop(ModBlocks.DEEPSLATE_COBALT_ORE.get(), ModItems.RAW_COBALT.get()));
            add(ModBlocks.NETHER_COBALT_ORE.get(), block -> createOreDrop(ModBlocks.NETHER_COBALT_ORE.get(), ModItems.RAW_COBALT.get()));
            add(ModBlocks.END_COBALT_ORE.get(), block -> createOreDrop(ModBlocks.END_COBALT_ORE.get(), ModItems.RAW_COBALT.get()));
            add(ModBlocks.INDIUM_ORE.get(), block -> createOreDrop(ModBlocks.INDIUM_ORE.get(), ModItems.RAW_INDIUM.get()));
            add(ModBlocks.DEEPSLATE_INDIUM_ORE.get(), block -> createOreDrop(ModBlocks.DEEPSLATE_INDIUM_ORE.get(), ModItems.RAW_INDIUM.get()));
            add(ModBlocks.NETHER_INDIUM_ORE.get(), block -> createOreDrop(ModBlocks.NETHER_INDIUM_ORE.get(), ModItems.RAW_INDIUM.get()));
            add(ModBlocks.END_INDIUM_ORE.get(), block -> createOreDrop(ModBlocks.END_INDIUM_ORE.get(), ModItems.RAW_INDIUM.get()));
            add(ModBlocks.IRIDIUM_ORE.get(), block -> createOreDrop(ModBlocks.IRIDIUM_ORE.get(), ModItems.RAW_IRIDIUM.get()));
            add(ModBlocks.DEEPSLATE_IRIDIUM_ORE.get(), block -> createOreDrop(ModBlocks.DEEPSLATE_IRIDIUM_ORE.get(), ModItems.RAW_IRIDIUM.get()));
            add(ModBlocks.NETHER_IRIDIUM_ORE.get(), block -> createOreDrop(ModBlocks.NETHER_IRIDIUM_ORE.get(), ModItems.RAW_IRIDIUM.get()));
            add(ModBlocks.END_IRIDIUM_ORE.get(), block -> createOreDrop(ModBlocks.END_IRIDIUM_ORE.get(), ModItems.RAW_IRIDIUM.get()));
            add(ModBlocks.LEAD_ORE.get(), block -> createOreDrop(ModBlocks.LEAD_ORE.get(), ModItems.RAW_LEAD.get()));
            add(ModBlocks.DEEPSLATE_LEAD_ORE.get(), block -> createOreDrop(ModBlocks.DEEPSLATE_LEAD_ORE.get(), ModItems.RAW_LEAD.get()));
            add(ModBlocks.NETHER_LEAD_ORE.get(), block -> createOreDrop(ModBlocks.NETHER_LEAD_ORE.get(), ModItems.RAW_LEAD.get()));
            add(ModBlocks.END_LEAD_ORE.get(), block -> createOreDrop(ModBlocks.END_LEAD_ORE.get(), ModItems.RAW_LEAD.get()));
            add(ModBlocks.LITHIUM_ORE.get(), block -> createOreDrop(ModBlocks.LITHIUM_ORE.get(), ModItems.RAW_LITHIUM.get()));
            add(ModBlocks.DEEPSLATE_LITHIUM_ORE.get(), block -> createOreDrop(ModBlocks.DEEPSLATE_LITHIUM_ORE.get(), ModItems.RAW_LITHIUM.get()));
            add(ModBlocks.NETHER_LITHIUM_ORE.get(), block -> createOreDrop(ModBlocks.NETHER_LITHIUM_ORE.get(), ModItems.RAW_LITHIUM.get()));
            add(ModBlocks.END_LITHIUM_ORE.get(), block -> createOreDrop(ModBlocks.END_LITHIUM_ORE.get(), ModItems.RAW_LITHIUM.get()));
            add(ModBlocks.MAGNESIUM_ORE.get(), block -> createOreDrop(ModBlocks.MAGNESIUM_ORE.get(), ModItems.RAW_MAGNESIUM.get()));
            add(ModBlocks.DEEPSLATE_MAGNESIUM_ORE.get(), block -> createOreDrop(ModBlocks.DEEPSLATE_MAGNESIUM_ORE.get(), ModItems.RAW_MAGNESIUM.get()));
            add(ModBlocks.NETHER_MAGNESIUM_ORE.get(), block -> createOreDrop(ModBlocks.NETHER_MAGNESIUM_ORE.get(), ModItems.RAW_MAGNESIUM.get()));
            add(ModBlocks.END_MAGNESIUM_ORE.get(), block -> createOreDrop(ModBlocks.END_MAGNESIUM_ORE.get(), ModItems.RAW_MAGNESIUM.get()));
            add(ModBlocks.MANGANESE_ORE.get(), block -> createOreDrop(ModBlocks.MANGANESE_ORE.get(), ModItems.RAW_MANGANESE.get()));
            add(ModBlocks.DEEPSLATE_MANGANESE_ORE.get(), block -> createOreDrop(ModBlocks.DEEPSLATE_MANGANESE_ORE.get(), ModItems.RAW_MANGANESE.get()));
            add(ModBlocks.NETHER_MANGANESE_ORE.get(), block -> createOreDrop(ModBlocks.NETHER_MANGANESE_ORE.get(), ModItems.RAW_MANGANESE.get()));
            add(ModBlocks.END_MANGANESE_ORE.get(), block -> createOreDrop(ModBlocks.END_MANGANESE_ORE.get(), ModItems.RAW_MANGANESE.get()));
            add(ModBlocks.MERCURY_ORE.get(), block -> createOreDrop(ModBlocks.MERCURY_ORE.get(), ModItems.RAW_MERCURY.get()));
            add(ModBlocks.DEEPSLATE_MERCURY_ORE.get(), block -> createOreDrop(ModBlocks.DEEPSLATE_MERCURY_ORE.get(), ModItems.RAW_MERCURY.get()));
            add(ModBlocks.NETHER_MERCURY_ORE.get(), block -> createOreDrop(ModBlocks.NETHER_MERCURY_ORE.get(), ModItems.RAW_MERCURY.get()));
            add(ModBlocks.END_MERCURY_ORE.get(), block -> createOreDrop(ModBlocks.END_MERCURY_ORE.get(), ModItems.RAW_MERCURY.get()));
            add(ModBlocks.NICKEL_ORE.get(), block -> createOreDrop(ModBlocks.NICKEL_ORE.get(), ModItems.RAW_NICKEL.get()));
            add(ModBlocks.DEEPSLATE_NICKEL_ORE.get(), block -> createOreDrop(ModBlocks.DEEPSLATE_NICKEL_ORE.get(), ModItems.RAW_NICKEL.get()));
            add(ModBlocks.NETHER_NICKEL_ORE.get(), block -> createOreDrop(ModBlocks.NETHER_NICKEL_ORE.get(), ModItems.RAW_NICKEL.get()));
            add(ModBlocks.END_NICKEL_ORE.get(), block -> createOreDrop(ModBlocks.END_NICKEL_ORE.get(), ModItems.RAW_NICKEL.get()));
            add(ModBlocks.OSMIUM_ORE.get(), block -> createOreDrop(ModBlocks.OSMIUM_ORE.get(), ModItems.RAW_OSMIUM.get()));
            add(ModBlocks.DEEPSLATE_OSMIUM_ORE.get(), block -> createOreDrop(ModBlocks.DEEPSLATE_OSMIUM_ORE.get(), ModItems.RAW_OSMIUM.get()));
            add(ModBlocks.NETHER_OSMIUM_ORE.get(), block -> createOreDrop(ModBlocks.NETHER_OSMIUM_ORE.get(), ModItems.RAW_OSMIUM.get()));
            add(ModBlocks.END_OSMIUM_ORE.get(), block -> createOreDrop(ModBlocks.END_OSMIUM_ORE.get(), ModItems.RAW_OSMIUM.get()));
            add(ModBlocks.PLATINUM_ORE.get(), block -> createOreDrop(ModBlocks.PLATINUM_ORE.get(), ModItems.RAW_PLATINUM.get()));
            add(ModBlocks.DEEPSLATE_PLATINUM_ORE.get(), block -> createOreDrop(ModBlocks.DEEPSLATE_PLATINUM_ORE.get(), ModItems.RAW_PLATINUM.get()));
            add(ModBlocks.NETHER_PLATINUM_ORE.get(), block -> createOreDrop(ModBlocks.NETHER_PLATINUM_ORE.get(), ModItems.RAW_PLATINUM.get()));
            add(ModBlocks.END_PLATINUM_ORE.get(), block -> createOreDrop(ModBlocks.END_PLATINUM_ORE.get(), ModItems.RAW_PLATINUM.get()));
            add(ModBlocks.PLUTONIUM_ORE.get(), block -> createOreDrop(ModBlocks.PLUTONIUM_ORE.get(), ModItems.RAW_PLUTONIUM.get()));
            add(ModBlocks.DEEPSLATE_PLUTONIUM_ORE.get(), block -> createOreDrop(ModBlocks.DEEPSLATE_PLUTONIUM_ORE.get(), ModItems.RAW_PLUTONIUM.get()));
            add(ModBlocks.NETHER_PLUTONIUM_ORE.get(), block -> createOreDrop(ModBlocks.NETHER_PLUTONIUM_ORE.get(), ModItems.RAW_PLUTONIUM.get()));
            add(ModBlocks.END_PLUTONIUM_ORE.get(), block -> createOreDrop(ModBlocks.END_PLUTONIUM_ORE.get(), ModItems.RAW_PLUTONIUM.get()));
            add(ModBlocks.POLONIUM_ORE.get(), block -> createOreDrop(ModBlocks.POLONIUM_ORE.get(), ModItems.RAW_POLONIUM.get()));
            add(ModBlocks.DEEPSLATE_POLONIUM_ORE.get(), block -> createOreDrop(ModBlocks.DEEPSLATE_POLONIUM_ORE.get(), ModItems.RAW_POLONIUM.get()));
            add(ModBlocks.NETHER_POLONIUM_ORE.get(), block -> createOreDrop(ModBlocks.NETHER_POLONIUM_ORE.get(), ModItems.RAW_POLONIUM.get()));
            add(ModBlocks.END_POLONIUM_ORE.get(), block -> createOreDrop(ModBlocks.END_POLONIUM_ORE.get(), ModItems.RAW_POLONIUM.get()));
            add(ModBlocks.PROMETHIUM_ORE.get(), block -> createOreDrop(ModBlocks.PROMETHIUM_ORE.get(), ModItems.RAW_PROMETHIUM.get()));
            add(ModBlocks.DEEPSLATE_PROMETHIUM_ORE.get(), block -> createOreDrop(ModBlocks.DEEPSLATE_PROMETHIUM_ORE.get(), ModItems.RAW_PROMETHIUM.get()));
            add(ModBlocks.NETHER_PROMETHIUM_ORE.get(), block -> createOreDrop(ModBlocks.NETHER_PROMETHIUM_ORE.get(), ModItems.RAW_PROMETHIUM.get()));
            add(ModBlocks.END_PROMETHIUM_ORE.get(), block -> createOreDrop(ModBlocks.END_PROMETHIUM_ORE.get(), ModItems.RAW_PROMETHIUM.get()));
            add(ModBlocks.RADIUM_ORE.get(), block -> createOreDrop(ModBlocks.RADIUM_ORE.get(), ModItems.RAW_RADIUM.get()));
            add(ModBlocks.DEEPSLATE_RADIUM_ORE.get(), block -> createOreDrop(ModBlocks.DEEPSLATE_RADIUM_ORE.get(), ModItems.RAW_RADIUM.get()));
            add(ModBlocks.NETHER_RADIUM_ORE.get(), block -> createOreDrop(ModBlocks.NETHER_RADIUM_ORE.get(), ModItems.RAW_RADIUM.get()));
            add(ModBlocks.END_RADIUM_ORE.get(), block -> createOreDrop(ModBlocks.END_RADIUM_ORE.get(), ModItems.RAW_RADIUM.get()));
            add(ModBlocks.RHODIUM_ORE.get(), block -> createOreDrop(ModBlocks.RHODIUM_ORE.get(), ModItems.RAW_RHODIUM.get()));
            add(ModBlocks.DEEPSLATE_RHODIUM_ORE.get(), block -> createOreDrop(ModBlocks.DEEPSLATE_RHODIUM_ORE.get(), ModItems.RAW_RHODIUM.get()));
            add(ModBlocks.NETHER_RHODIUM_ORE.get(), block -> createOreDrop(ModBlocks.NETHER_RHODIUM_ORE.get(), ModItems.RAW_RHODIUM.get()));
            add(ModBlocks.END_RHODIUM_ORE.get(), block -> createOreDrop(ModBlocks.END_RHODIUM_ORE.get(), ModItems.RAW_RHODIUM.get()));
            add(ModBlocks.SILVER_ORE.get(), block -> createOreDrop(ModBlocks.SILVER_ORE.get(), ModItems.RAW_SILVER.get()));
            add(ModBlocks.DEEPSLATE_SILVER_ORE.get(), block -> createOreDrop(ModBlocks.DEEPSLATE_SILVER_ORE.get(), ModItems.RAW_SILVER.get()));
            add(ModBlocks.NETHER_SILVER_ORE.get(), block -> createOreDrop(ModBlocks.NETHER_SILVER_ORE.get(), ModItems.RAW_SILVER.get()));
            add(ModBlocks.END_SILVER_ORE.get(), block -> createOreDrop(ModBlocks.END_SILVER_ORE.get(), ModItems.RAW_SILVER.get()));
            add(ModBlocks.TANTALUM_ORE.get(), block -> createOreDrop(ModBlocks.TANTALUM_ORE.get(), ModItems.RAW_TANTALUM.get()));
            add(ModBlocks.DEEPSLATE_TANTALUM_ORE.get(), block -> createOreDrop(ModBlocks.DEEPSLATE_TANTALUM_ORE.get(), ModItems.RAW_TANTALUM.get()));
            add(ModBlocks.NETHER_TANTALUM_ORE.get(), block -> createOreDrop(ModBlocks.NETHER_TANTALUM_ORE.get(), ModItems.RAW_TANTALUM.get()));
            add(ModBlocks.END_TANTALUM_ORE.get(), block -> createOreDrop(ModBlocks.END_TANTALUM_ORE.get(), ModItems.RAW_TANTALUM.get()));
            add(ModBlocks.THORIUM_ORE.get(), block -> createOreDrop(ModBlocks.THORIUM_ORE.get(), ModItems.RAW_THORIUM.get()));
            add(ModBlocks.DEEPSLATE_THORIUM_ORE.get(), block -> createOreDrop(ModBlocks.DEEPSLATE_THORIUM_ORE.get(), ModItems.RAW_THORIUM.get()));
            add(ModBlocks.NETHER_THORIUM_ORE.get(), block -> createOreDrop(ModBlocks.NETHER_THORIUM_ORE.get(), ModItems.RAW_THORIUM.get()));
            add(ModBlocks.END_THORIUM_ORE.get(), block -> createOreDrop(ModBlocks.END_THORIUM_ORE.get(), ModItems.RAW_THORIUM.get()));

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
            dropSelf(ModBlocks.COBALT_BLOCK.get());
            dropSelf(ModBlocks.RAW_COBALT_BLOCK.get());
            dropSelf(ModBlocks.INDIUM_BLOCK.get());
            dropSelf(ModBlocks.RAW_INDIUM_BLOCK.get());
            dropSelf(ModBlocks.IRIDIUM_BLOCK.get());
            dropSelf(ModBlocks.RAW_IRIDIUM_BLOCK.get());
            dropSelf(ModBlocks.LEAD_BLOCK.get());
            dropSelf(ModBlocks.RAW_LEAD_BLOCK.get());
            dropSelf(ModBlocks.LITHIUM_BLOCK.get());
            dropSelf(ModBlocks.RAW_LITHIUM_BLOCK.get());
            dropSelf(ModBlocks.MAGNESIUM_BLOCK.get());
            dropSelf(ModBlocks.RAW_MAGNESIUM_BLOCK.get());
            dropSelf(ModBlocks.MANGANESE_BLOCK.get());
            dropSelf(ModBlocks.RAW_MANGANESE_BLOCK.get());
            dropSelf(ModBlocks.MERCURY_BLOCK.get());
            dropSelf(ModBlocks.RAW_MERCURY_BLOCK.get());
            dropSelf(ModBlocks.NICKEL_BLOCK.get());
            dropSelf(ModBlocks.RAW_NICKEL_BLOCK.get());
            dropSelf(ModBlocks.OSMIUM_BLOCK.get());
            dropSelf(ModBlocks.RAW_OSMIUM_BLOCK.get());
            dropSelf(ModBlocks.PLATINUM_BLOCK.get());
            dropSelf(ModBlocks.RAW_PLATINUM_BLOCK.get());
            dropSelf(ModBlocks.PLUTONIUM_BLOCK.get());
            dropSelf(ModBlocks.RAW_PLUTONIUM_BLOCK.get());
            dropSelf(ModBlocks.POLONIUM_BLOCK.get());
            dropSelf(ModBlocks.RAW_POLONIUM_BLOCK.get());
            dropSelf(ModBlocks.PROMETHIUM_BLOCK.get());
            dropSelf(ModBlocks.RAW_PROMETHIUM_BLOCK.get());
            dropSelf(ModBlocks.RADIUM_BLOCK.get());
            dropSelf(ModBlocks.RAW_RADIUM_BLOCK.get());
            dropSelf(ModBlocks.RHODIUM_BLOCK.get());
            dropSelf(ModBlocks.RAW_RHODIUM_BLOCK.get());
            dropSelf(ModBlocks.SILVER_BLOCK.get());
            dropSelf(ModBlocks.RAW_SILVER_BLOCK.get());
            dropSelf(ModBlocks.TANTALUM_BLOCK.get());
            dropSelf(ModBlocks.RAW_TANTALUM_BLOCK.get());
            dropSelf(ModBlocks.THORIUM_BLOCK.get());
            dropSelf(ModBlocks.RAW_THORIUM_BLOCK.get());
            add(ModBlocks.TITANIUM_ORE.get(), block -> createOreDrop(ModBlocks.TITANIUM_ORE.get(), ModItems.RAW_TITANIUM.get()));
            add(ModBlocks.DEEPSLATE_TITANIUM_ORE.get(), block -> createOreDrop(ModBlocks.DEEPSLATE_TITANIUM_ORE.get(), ModItems.RAW_TITANIUM.get()));
            add(ModBlocks.NETHER_TITANIUM_ORE.get(), block -> createOreDrop(ModBlocks.NETHER_TITANIUM_ORE.get(), ModItems.RAW_TITANIUM.get()));
            add(ModBlocks.END_TITANIUM_ORE.get(), block -> createOreDrop(ModBlocks.END_TITANIUM_ORE.get(), ModItems.RAW_TITANIUM.get()));
            add(ModBlocks.TUNGSTEN_ORE.get(), block -> createOreDrop(ModBlocks.TUNGSTEN_ORE.get(), ModItems.RAW_TUNGSTEN.get()));
            add(ModBlocks.DEEPSLATE_TUNGSTEN_ORE.get(), block -> createOreDrop(ModBlocks.DEEPSLATE_TUNGSTEN_ORE.get(), ModItems.RAW_TUNGSTEN.get()));
            add(ModBlocks.NETHER_TUNGSTEN_ORE.get(), block -> createOreDrop(ModBlocks.NETHER_TUNGSTEN_ORE.get(), ModItems.RAW_TUNGSTEN.get()));
            add(ModBlocks.END_TUNGSTEN_ORE.get(), block -> createOreDrop(ModBlocks.END_TUNGSTEN_ORE.get(), ModItems.RAW_TUNGSTEN.get()));
            add(ModBlocks.URANIUM_ORE.get(), block -> createOreDrop(ModBlocks.URANIUM_ORE.get(), ModItems.RAW_URANIUM.get()));
            add(ModBlocks.DEEPSLATE_URANIUM_ORE.get(), block -> createOreDrop(ModBlocks.DEEPSLATE_URANIUM_ORE.get(), ModItems.RAW_URANIUM.get()));
            add(ModBlocks.NETHER_URANIUM_ORE.get(), block -> createOreDrop(ModBlocks.NETHER_URANIUM_ORE.get(), ModItems.RAW_URANIUM.get()));
            add(ModBlocks.END_URANIUM_ORE.get(), block -> createOreDrop(ModBlocks.END_URANIUM_ORE.get(), ModItems.RAW_URANIUM.get()));
            add(ModBlocks.ZINC_ORE.get(), block -> createOreDrop(ModBlocks.ZINC_ORE.get(), ModItems.RAW_ZINC.get()));
            add(ModBlocks.DEEPSLATE_ZINC_ORE.get(), block -> createOreDrop(ModBlocks.DEEPSLATE_ZINC_ORE.get(), ModItems.RAW_ZINC.get()));
            add(ModBlocks.NETHER_ZINC_ORE.get(), block -> createOreDrop(ModBlocks.NETHER_ZINC_ORE.get(), ModItems.RAW_ZINC.get()));
            add(ModBlocks.END_ZINC_ORE.get(), block -> createOreDrop(ModBlocks.END_ZINC_ORE.get(), ModItems.RAW_ZINC.get()));
            add(ModBlocks.ZIRCONIUM_ORE.get(), block -> createOreDrop(ModBlocks.ZIRCONIUM_ORE.get(), ModItems.RAW_ZIRCONIUM.get()));
            add(ModBlocks.DEEPSLATE_ZIRCONIUM_ORE.get(), block -> createOreDrop(ModBlocks.DEEPSLATE_ZIRCONIUM_ORE.get(), ModItems.RAW_ZIRCONIUM.get()));
            add(ModBlocks.NETHER_ZIRCONIUM_ORE.get(), block -> createOreDrop(ModBlocks.NETHER_ZIRCONIUM_ORE.get(), ModItems.RAW_ZIRCONIUM.get()));
            add(ModBlocks.END_ZIRCONIUM_ORE.get(), block -> createOreDrop(ModBlocks.END_ZIRCONIUM_ORE.get(), ModItems.RAW_ZIRCONIUM.get()));
            dropSelf(ModBlocks.TITANIUM_BLOCK.get());
            dropSelf(ModBlocks.RAW_TITANIUM_BLOCK.get());
            dropSelf(ModBlocks.TUNGSTEN_BLOCK.get());
            dropSelf(ModBlocks.RAW_TUNGSTEN_BLOCK.get());
            dropSelf(ModBlocks.URANIUM_BLOCK.get());
            dropSelf(ModBlocks.RAW_URANIUM_BLOCK.get());
            dropSelf(ModBlocks.ZINC_BLOCK.get());
            dropSelf(ModBlocks.RAW_ZINC_BLOCK.get());
            dropSelf(ModBlocks.ZIRCONIUM_BLOCK.get());
            dropSelf(ModBlocks.RAW_ZIRCONIUM_BLOCK.get());
        }

        @Override
        protected Iterable<Block> getKnownBlocks() {
            return ModBlocks.BLOCKS.getEntries().stream()
                    .map(Holder::value)
                    .toList();
        }
    }
}
