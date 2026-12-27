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
        addBlock(ModBlocks.DEEPSLATE_TIN_ORE, "Deepslate Tin Ore");
        addBlock(ModBlocks.TIN_ORE, "Tin Ore");
        addBlock(ModBlocks.RAW_TIN_BLOCK, "Block of Raw Tin");
        addBlock(ModBlocks.TIN_BLOCK, "Block of Tin");

        addItem(ModItems.RAW_TIN, "Raw Tin");
        addItem(ModItems.TIN_INGOT, "Tin Ingot");
        addItem(ModItems.TIN_NUGGET, "Tin Nugget");
        addItem(ModItems.PEARL, "Pearl");
    }
}
