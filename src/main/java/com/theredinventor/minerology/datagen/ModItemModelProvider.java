package com.theredinventor.minerology.datagen;

import com.theredinventor.minerology.Minerology;
import com.theredinventor.minerology.registry.ModItems;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class ModItemModelProvider extends ItemModelProvider {
    public ModItemModelProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, Minerology.MODID, exFileHelper);
    }

    @Override
    protected void registerModels() {
        // Register item models here.
        basicItem(ModItems.RAW_TIN.get());
        basicItem(ModItems.TIN_INGOT.get());
        basicItem(ModItems.TIN_NUGGET.get());
        basicItem(ModItems.PEARL.get());
        basicItem(ModItems.RAW_ACTINIUM.get());
        basicItem(ModItems.ACTINIUM_INGOT.get());
        basicItem(ModItems.RAW_ALUMINUM.get());
        basicItem(ModItems.ALUMINUM_INGOT.get());
        basicItem(ModItems.RAW_ANTIMONY.get());
        basicItem(ModItems.ANTIMONY_INGOT.get());
        basicItem(ModItems.RAW_BISMUTH.get());
        basicItem(ModItems.BISMUTH_INGOT.get());
        basicItem(ModItems.RAW_CHROMIUM.get());
        basicItem(ModItems.CHROMIUM_INGOT.get());
        basicItem(ModItems.RAW_COBALT.get());
        basicItem(ModItems.COBALT_INGOT.get());
        basicItem(ModItems.RAW_INDIUM.get());
        basicItem(ModItems.INDIUM_INGOT.get());
        basicItem(ModItems.RAW_IRIDIUM.get());
        basicItem(ModItems.IRIDIUM_INGOT.get());
        basicItem(ModItems.RAW_LEAD.get());
        basicItem(ModItems.LEAD_INGOT.get());
        basicItem(ModItems.RAW_LITHIUM.get());
        basicItem(ModItems.LITHIUM_INGOT.get());
        basicItem(ModItems.RAW_MAGNESIUM.get());
        basicItem(ModItems.MAGNESIUM_INGOT.get());
        basicItem(ModItems.RAW_MANGANESE.get());
        basicItem(ModItems.MANGANESE_INGOT.get());
        basicItem(ModItems.RAW_MERCURY.get());
        basicItem(ModItems.MERCURY_INGOT.get());
        basicItem(ModItems.RAW_NICKEL.get());
        basicItem(ModItems.NICKEL_INGOT.get());
        basicItem(ModItems.RAW_OSMIUM.get());
        basicItem(ModItems.OSMIUM_INGOT.get());
        basicItem(ModItems.RAW_PLATINUM.get());
        basicItem(ModItems.PLATINUM_INGOT.get());
        basicItem(ModItems.RAW_PLUTONIUM.get());
        basicItem(ModItems.PLUTONIUM_INGOT.get());
        basicItem(ModItems.RAW_POLONIUM.get());
        basicItem(ModItems.POLONIUM_INGOT.get());
        basicItem(ModItems.RAW_PROMETHIUM.get());
        basicItem(ModItems.PROMETHIUM_INGOT.get());
        basicItem(ModItems.RAW_RADIUM.get());
        basicItem(ModItems.RADIUM_INGOT.get());
        basicItem(ModItems.RAW_RHODIUM.get());
        basicItem(ModItems.RHODIUM_INGOT.get());
        basicItem(ModItems.RAW_SILVER.get());
        basicItem(ModItems.SILVER_INGOT.get());
        basicItem(ModItems.RAW_TANTALUM.get());
        basicItem(ModItems.TANTALUM_INGOT.get());
        basicItem(ModItems.RAW_THORIUM.get());
        basicItem(ModItems.THORIUM_INGOT.get());
        basicItem(ModItems.RAW_TITANIUM.get());
        basicItem(ModItems.TITANIUM_INGOT.get());
        basicItem(ModItems.RAW_TUNGSTEN.get());
        basicItem(ModItems.TUNGSTEN_INGOT.get());
        basicItem(ModItems.RAW_URANIUM.get());
        basicItem(ModItems.URANIUM_INGOT.get());
        basicItem(ModItems.RAW_ZINC.get());
        basicItem(ModItems.ZINC_INGOT.get());
        basicItem(ModItems.RAW_ZIRCONIUM.get());
        basicItem(ModItems.ZIRCONIUM_INGOT.get());
    }
}
