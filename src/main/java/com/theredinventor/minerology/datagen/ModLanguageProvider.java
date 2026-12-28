package com.theredinventor.minerology.datagen;

import com.theredinventor.minerology.Minerology;
import com.theredinventor.minerology.registry.ModBlocks;
import com.theredinventor.minerology.registry.ModItems;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.LanguageProvider;

public class ModLanguageProvider extends LanguageProvider {
    public ModLanguageProvider(PackOutput output) {
        super(output, Minerology.MODID, "en_us");
    }

    @Override
    protected void addTranslations() {
        // Add translations here.
        add("creativetab." + Minerology.MODID + ".minerology", "Minerology");

        addBlock(ModBlocks.TIN_ORE, "Tin Ore");
        addBlock(ModBlocks.DEEPSLATE_TIN_ORE, "Deepslate Tin Ore");
        addBlock(ModBlocks.NETHER_TIN_ORE, "Nether Tin Ore");
        addBlock(ModBlocks.END_TIN_ORE, "End Tin Ore");
        addBlock(ModBlocks.RAW_TIN_BLOCK, "Block of Raw Tin");
        addBlock(ModBlocks.TIN_BLOCK, "Block of Tin");

        addItem(ModItems.RAW_TIN, "Raw Tin");
        addItem(ModItems.TIN_INGOT, "Tin Ingot");
        addItem(ModItems.TIN_NUGGET, "Tin Nugget");
        addItem(ModItems.PEARL, "Pearl");

        addBlock(ModBlocks.ACTINIUM_ORE, "Actinium Ore");
        addBlock(ModBlocks.DEEPSLATE_ACTINIUM_ORE, "Deepslate Actinium Ore");
        addBlock(ModBlocks.NETHER_ACTINIUM_ORE, "Nether Actinium Ore");
        addBlock(ModBlocks.END_ACTINIUM_ORE, "End Actinium Ore");
        addBlock(ModBlocks.ACTINIUM_BLOCK, "Block of Actinium");
        addBlock(ModBlocks.RAW_ACTINIUM_BLOCK, "Block of Raw Actinium");
        addItem(ModItems.ACTINIUM_INGOT, "Actinium Ingot");
        addItem(ModItems.RAW_ACTINIUM, "Raw Actinium");

        addBlock(ModBlocks.ALUMINUM_ORE, "Aluminum Ore");
        addBlock(ModBlocks.DEEPSLATE_ALUMINUM_ORE, "Deepslate Aluminum Ore");
        addBlock(ModBlocks.NETHER_ALUMINUM_ORE, "Nether Aluminum Ore");
        addBlock(ModBlocks.END_ALUMINUM_ORE, "End Aluminum Ore");
        addBlock(ModBlocks.ALUMINUM_BLOCK, "Block of Aluminum");
        addBlock(ModBlocks.RAW_ALUMINUM_BLOCK, "Block of Raw Aluminum");
        addItem(ModItems.ALUMINUM_INGOT, "Aluminum Ingot");
        addItem(ModItems.RAW_ALUMINUM, "Raw Aluminum");

        addBlock(ModBlocks.ANTIMONY_ORE, "Antimony Ore");
        addBlock(ModBlocks.DEEPSLATE_ANTIMONY_ORE, "Deepslate Antimony Ore");
        addBlock(ModBlocks.NETHER_ANTIMONY_ORE, "Nether Antimony Ore");
        addBlock(ModBlocks.END_ANTIMONY_ORE, "End Antimony Ore");
        addBlock(ModBlocks.ANTIMONY_BLOCK, "Block of Antimony");
        addBlock(ModBlocks.RAW_ANTIMONY_BLOCK, "Block of Raw Antimony");
        addItem(ModItems.ANTIMONY_INGOT, "Antimony Ingot");
        addItem(ModItems.RAW_ANTIMONY, "Raw Antimony");

        addBlock(ModBlocks.BISMUTH_ORE, "Bismuth Ore");
        addBlock(ModBlocks.DEEPSLATE_BISMUTH_ORE, "Deepslate Bismuth Ore");
        addBlock(ModBlocks.NETHER_BISMUTH_ORE, "Nether Bismuth Ore");
        addBlock(ModBlocks.END_BISMUTH_ORE, "End Bismuth Ore");
        addBlock(ModBlocks.BISMUTH_BLOCK, "Block of Bismuth");
        addBlock(ModBlocks.RAW_BISMUTH_BLOCK, "Block of Raw Bismuth");
        addItem(ModItems.BISMUTH_INGOT, "Bismuth Ingot");
        addItem(ModItems.RAW_BISMUTH, "Raw Bismuth");

        addBlock(ModBlocks.CHROMIUM_ORE, "Chromium Ore");
        addBlock(ModBlocks.DEEPSLATE_CHROMIUM_ORE, "Deepslate Chromium Ore");
        addBlock(ModBlocks.NETHER_CHROMIUM_ORE, "Nether Chromium Ore");
        addBlock(ModBlocks.END_CHROMIUM_ORE, "End Chromium Ore");
        addBlock(ModBlocks.CHROMIUM_BLOCK, "Block of Chromium");
        addBlock(ModBlocks.RAW_CHROMIUM_BLOCK, "Block of Raw Chromium");
        addItem(ModItems.CHROMIUM_INGOT, "Chromium Ingot");
        addItem(ModItems.RAW_CHROMIUM, "Raw Chromium");
    }
}
