package com.theredinventor.minerology.datagen;

import com.theredinventor.minerology.Minerology;
import com.theredinventor.minerology.registry.AlloyMaterials;
import com.theredinventor.minerology.registry.ComponentMaterials;
import com.theredinventor.minerology.registry.GemMaterials;
import com.theredinventor.minerology.registry.MysticalMetals;
import com.theredinventor.minerology.registry.ModItemTags;
import com.theredinventor.minerology.registry.ModItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

import javax.annotation.Nullable;
import java.util.concurrent.CompletableFuture;

public class ModItemTagsProvider extends ItemTagsProvider {

    public static final TagKey<Item> C_INGOTS_ACTINIUM = cTag("ingots/actinium");
    public static final TagKey<Item> C_RAW_MATERIALS_ACTINIUM = cTag("raw_materials/actinium");
    public static final TagKey<Item> C_BLOCK_RAW_ACTINIUM = cTag("storage_blocks/raw_actinium");
    public static final TagKey<Item> C_BLOCK_ACTINIUM = cTag("storage_blocks/actinium");
    public static final TagKey<Item> C_INGOTS_ALUMINUM = cTag("ingots/aluminum");
    public static final TagKey<Item> C_RAW_MATERIALS_ALUMINUM = cTag("raw_materials/aluminum");
    public static final TagKey<Item> C_BLOCK_RAW_ALUMINUM = cTag("storage_blocks/raw_aluminum");
    public static final TagKey<Item> C_BLOCK_ALUMINUM = cTag("storage_blocks/aluminum");
    public static final TagKey<Item> C_INGOTS_ANTIMONY = cTag("ingots/antimony");
    public static final TagKey<Item> C_RAW_MATERIALS_ANTIMONY = cTag("raw_materials/antimony");
    public static final TagKey<Item> C_BLOCK_RAW_ANTIMONY = cTag("storage_blocks/raw_antimony");
    public static final TagKey<Item> C_BLOCK_ANTIMONY = cTag("storage_blocks/antimony");
    public static final TagKey<Item> C_INGOTS_BISMUTH = cTag("ingots/bismuth");
    public static final TagKey<Item> C_RAW_MATERIALS_BISMUTH = cTag("raw_materials/bismuth");
    public static final TagKey<Item> C_BLOCK_RAW_BISMUTH = cTag("storage_blocks/raw_bismuth");
    public static final TagKey<Item> C_BLOCK_BISMUTH = cTag("storage_blocks/bismuth");
    public static final TagKey<Item> C_INGOTS_CHROMIUM = cTag("ingots/chromium");
    public static final TagKey<Item> C_RAW_MATERIALS_CHROMIUM = cTag("raw_materials/chromium");
    public static final TagKey<Item> C_BLOCK_RAW_CHROMIUM = cTag("storage_blocks/raw_chromium");
    public static final TagKey<Item> C_BLOCK_CHROMIUM = cTag("storage_blocks/chromium");
    public static final TagKey<Item> C_INGOTS_COBALT = cTag("ingots/cobalt");
    public static final TagKey<Item> C_RAW_MATERIALS_COBALT = cTag("raw_materials/cobalt");
    public static final TagKey<Item> C_BLOCK_RAW_COBALT = cTag("storage_blocks/raw_cobalt");
    public static final TagKey<Item> C_BLOCK_COBALT = cTag("storage_blocks/cobalt");
    public static final TagKey<Item> C_INGOTS_INDIUM = cTag("ingots/indium");
    public static final TagKey<Item> C_RAW_MATERIALS_INDIUM = cTag("raw_materials/indium");
    public static final TagKey<Item> C_BLOCK_RAW_INDIUM = cTag("storage_blocks/raw_indium");
    public static final TagKey<Item> C_BLOCK_INDIUM = cTag("storage_blocks/indium");
    public static final TagKey<Item> C_INGOTS_IRIDIUM = cTag("ingots/iridium");
    public static final TagKey<Item> C_RAW_MATERIALS_IRIDIUM = cTag("raw_materials/iridium");
    public static final TagKey<Item> C_BLOCK_RAW_IRIDIUM = cTag("storage_blocks/raw_iridium");
    public static final TagKey<Item> C_BLOCK_IRIDIUM = cTag("storage_blocks/iridium");
    public static final TagKey<Item> C_INGOTS_LEAD = cTag("ingots/lead");
    public static final TagKey<Item> C_RAW_MATERIALS_LEAD = cTag("raw_materials/lead");
    public static final TagKey<Item> C_BLOCK_RAW_LEAD = cTag("storage_blocks/raw_lead");
    public static final TagKey<Item> C_BLOCK_LEAD = cTag("storage_blocks/lead");
    public static final TagKey<Item> C_INGOTS_LITHIUM = cTag("ingots/lithium");
    public static final TagKey<Item> C_RAW_MATERIALS_LITHIUM = cTag("raw_materials/lithium");
    public static final TagKey<Item> C_BLOCK_RAW_LITHIUM = cTag("storage_blocks/raw_lithium");
    public static final TagKey<Item> C_BLOCK_LITHIUM = cTag("storage_blocks/lithium");
    public static final TagKey<Item> C_INGOTS_MAGNESIUM = cTag("ingots/magnesium");
    public static final TagKey<Item> C_RAW_MATERIALS_MAGNESIUM = cTag("raw_materials/magnesium");
    public static final TagKey<Item> C_BLOCK_RAW_MAGNESIUM = cTag("storage_blocks/raw_magnesium");
    public static final TagKey<Item> C_BLOCK_MAGNESIUM = cTag("storage_blocks/magnesium");
    public static final TagKey<Item> C_INGOTS_MANGANESE = cTag("ingots/manganese");
    public static final TagKey<Item> C_RAW_MATERIALS_MANGANESE = cTag("raw_materials/manganese");
    public static final TagKey<Item> C_BLOCK_RAW_MANGANESE = cTag("storage_blocks/raw_manganese");
    public static final TagKey<Item> C_BLOCK_MANGANESE = cTag("storage_blocks/manganese");
    public static final TagKey<Item> C_INGOTS_NICKEL = cTag("ingots/nickel");
    public static final TagKey<Item> C_RAW_MATERIALS_NICKEL = cTag("raw_materials/nickel");
    public static final TagKey<Item> C_BLOCK_RAW_NICKEL = cTag("storage_blocks/raw_nickel");
    public static final TagKey<Item> C_BLOCK_NICKEL = cTag("storage_blocks/nickel");
    public static final TagKey<Item> C_INGOTS_OSMIUM = cTag("ingots/osmium");
    public static final TagKey<Item> C_RAW_MATERIALS_OSMIUM = cTag("raw_materials/osmium");
    public static final TagKey<Item> C_BLOCK_RAW_OSMIUM = cTag("storage_blocks/raw_osmium");
    public static final TagKey<Item> C_BLOCK_OSMIUM = cTag("storage_blocks/osmium");
    public static final TagKey<Item> C_INGOTS_PLATINUM = cTag("ingots/platinum");
    public static final TagKey<Item> C_RAW_MATERIALS_PLATINUM = cTag("raw_materials/platinum");
    public static final TagKey<Item> C_BLOCK_RAW_PLATINUM = cTag("storage_blocks/raw_platinum");
    public static final TagKey<Item> C_BLOCK_PLATINUM = cTag("storage_blocks/platinum");
    public static final TagKey<Item> C_INGOTS_PLUTONIUM = cTag("ingots/plutonium");
    public static final TagKey<Item> C_BLOCK_PLUTONIUM = cTag("storage_blocks/plutonium");
    public static final TagKey<Item> C_INGOTS_POLONIUM = cTag("ingots/polonium");
    public static final TagKey<Item> C_BLOCK_POLONIUM = cTag("storage_blocks/polonium");
    public static final TagKey<Item> C_INGOTS_PROMETHIUM = cTag("ingots/promethium");
    public static final TagKey<Item> C_RAW_MATERIALS_PROMETHIUM = cTag("raw_materials/promethium");
    public static final TagKey<Item> C_BLOCK_RAW_PROMETHIUM = cTag("storage_blocks/raw_promethium");
    public static final TagKey<Item> C_BLOCK_PROMETHIUM = cTag("storage_blocks/promethium");
    public static final TagKey<Item> C_INGOTS_RADIUM = cTag("ingots/radium");
    public static final TagKey<Item> C_RAW_MATERIALS_RADIUM = cTag("raw_materials/radium");
    public static final TagKey<Item> C_BLOCK_RAW_RADIUM = cTag("storage_blocks/raw_radium");
    public static final TagKey<Item> C_BLOCK_RADIUM = cTag("storage_blocks/radium");
    public static final TagKey<Item> C_INGOTS_RHODIUM = cTag("ingots/rhodium");
    public static final TagKey<Item> C_RAW_MATERIALS_RHODIUM = cTag("raw_materials/rhodium");
    public static final TagKey<Item> C_BLOCK_RAW_RHODIUM = cTag("storage_blocks/raw_rhodium");
    public static final TagKey<Item> C_BLOCK_RHODIUM = cTag("storage_blocks/rhodium");
    public static final TagKey<Item> C_INGOTS_SILVER = cTag("ingots/silver");
    public static final TagKey<Item> C_RAW_MATERIALS_SILVER = cTag("raw_materials/silver");
    public static final TagKey<Item> C_BLOCK_RAW_SILVER = cTag("storage_blocks/raw_silver");
    public static final TagKey<Item> C_BLOCK_SILVER = cTag("storage_blocks/silver");
    public static final TagKey<Item> C_INGOTS_TANTALUM = cTag("ingots/tantalum");
    public static final TagKey<Item> C_RAW_MATERIALS_TANTALUM = cTag("raw_materials/tantalum");
    public static final TagKey<Item> C_BLOCK_RAW_TANTALUM = cTag("storage_blocks/raw_tantalum");
    public static final TagKey<Item> C_BLOCK_TANTALUM = cTag("storage_blocks/tantalum");
    public static final TagKey<Item> C_INGOTS_THORIUM = cTag("ingots/thorium");
    public static final TagKey<Item> C_RAW_MATERIALS_THORIUM = cTag("raw_materials/thorium");
    public static final TagKey<Item> C_BLOCK_RAW_THORIUM = cTag("storage_blocks/raw_thorium");
    public static final TagKey<Item> C_BLOCK_THORIUM = cTag("storage_blocks/thorium");
    public static final TagKey<Item> C_INGOTS_TIN = cTag("ingots/tin");
    public static final TagKey<Item> C_NUGGET_TIN = cTag("nuggets/tin");
    public static final TagKey<Item> C_ORES_TIN = cTag("ores/tin");
    public static final TagKey<Item> C_ORES_DEEPSLATE_TIN = cTag("ores/deepslate_tin");
    public static final TagKey<Item> C_RAW_MATERIALS_TIN = cTag("raw_materials/tin");
    public static final TagKey<Item> C_BLOCK_RAW_TIN = cTag("storage_blocks/raw_tin");
    public static final TagKey<Item> C_BLOCK_TIN = cTag("storage_blocks/tin");
    public static final TagKey<Item> C_INGOTS_TITANIUM = cTag("ingots/titanium");
    public static final TagKey<Item> C_RAW_MATERIALS_TITANIUM = cTag("raw_materials/titanium");
    public static final TagKey<Item> C_BLOCK_RAW_TITANIUM = cTag("storage_blocks/raw_titanium");
    public static final TagKey<Item> C_BLOCK_TITANIUM = cTag("storage_blocks/titanium");
    public static final TagKey<Item> C_INGOTS_TUNGSTEN = cTag("ingots/tungsten");
    public static final TagKey<Item> C_RAW_MATERIALS_TUNGSTEN = cTag("raw_materials/tungsten");
    public static final TagKey<Item> C_BLOCK_RAW_TUNGSTEN = cTag("storage_blocks/raw_tungsten");
    public static final TagKey<Item> C_BLOCK_TUNGSTEN = cTag("storage_blocks/tungsten");
    public static final TagKey<Item> C_INGOTS_URANIUM = cTag("ingots/uranium");
    public static final TagKey<Item> C_RAW_MATERIALS_URANIUM = cTag("raw_materials/uranium");
    public static final TagKey<Item> C_BLOCK_RAW_URANIUM = cTag("storage_blocks/raw_uranium");
    public static final TagKey<Item> C_BLOCK_URANIUM = cTag("storage_blocks/uranium");
    public static final TagKey<Item> C_INGOTS_ZINC = cTag("ingots/zinc");
    public static final TagKey<Item> C_RAW_MATERIALS_ZINC = cTag("raw_materials/zinc");
    public static final TagKey<Item> C_BLOCK_RAW_ZINC = cTag("storage_blocks/raw_zinc");
    public static final TagKey<Item> C_BLOCK_ZINC = cTag("storage_blocks/zinc");
    public static final TagKey<Item> C_INGOTS_ZIRCONIUM = cTag("ingots/zirconium");
    public static final TagKey<Item> C_RAW_MATERIALS_ZIRCONIUM = cTag("raw_materials/zirconium");
    public static final TagKey<Item> C_BLOCK_RAW_ZIRCONIUM = cTag("storage_blocks/raw_zirconium");
    public static final TagKey<Item> C_BLOCK_ZIRCONIUM = cTag("storage_blocks/zirconium");

    public ModItemTagsProvider(
            PackOutput output,
            CompletableFuture<HolderLookup.Provider> lookupProvider,
            CompletableFuture<TagLookup<Block>> blockTags,
            @Nullable ExistingFileHelper existingFileHelper
    ) {
        super(output, lookupProvider, blockTags, Minerology.MODID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        copy(ModBlockTagsProvider.C_ORES_ACTINIUM, cTag("ores/actinium"));
        copy(ModBlockTagsProvider.C_ORES_DEEPSLATE_ACTINIUM, cTag("ores/deepslate_actinium"));
        copy(ModBlockTagsProvider.C_BLOCK_RAW_ACTINIUM, C_BLOCK_RAW_ACTINIUM);
        copy(ModBlockTagsProvider.C_BLOCK_ACTINIUM, C_BLOCK_ACTINIUM);
        copy(ModBlockTagsProvider.C_ORES_ALUMINUM, cTag("ores/aluminum"));
        copy(ModBlockTagsProvider.C_ORES_DEEPSLATE_ALUMINUM, cTag("ores/deepslate_aluminum"));
        copy(ModBlockTagsProvider.C_BLOCK_RAW_ALUMINUM, C_BLOCK_RAW_ALUMINUM);
        copy(ModBlockTagsProvider.C_BLOCK_ALUMINUM, C_BLOCK_ALUMINUM);
        copy(ModBlockTagsProvider.C_ORES_ANTIMONY, cTag("ores/antimony"));
        copy(ModBlockTagsProvider.C_ORES_DEEPSLATE_ANTIMONY, cTag("ores/deepslate_antimony"));
        copy(ModBlockTagsProvider.C_BLOCK_RAW_ANTIMONY, C_BLOCK_RAW_ANTIMONY);
        copy(ModBlockTagsProvider.C_BLOCK_ANTIMONY, C_BLOCK_ANTIMONY);
        copy(ModBlockTagsProvider.C_ORES_BISMUTH, cTag("ores/bismuth"));
        copy(ModBlockTagsProvider.C_ORES_DEEPSLATE_BISMUTH, cTag("ores/deepslate_bismuth"));
        copy(ModBlockTagsProvider.C_BLOCK_RAW_BISMUTH, C_BLOCK_RAW_BISMUTH);
        copy(ModBlockTagsProvider.C_BLOCK_BISMUTH, C_BLOCK_BISMUTH);
        copy(ModBlockTagsProvider.C_ORES_CHROMIUM, cTag("ores/chromium"));
        copy(ModBlockTagsProvider.C_ORES_DEEPSLATE_CHROMIUM, cTag("ores/deepslate_chromium"));
        copy(ModBlockTagsProvider.C_BLOCK_RAW_CHROMIUM, C_BLOCK_RAW_CHROMIUM);
        copy(ModBlockTagsProvider.C_BLOCK_CHROMIUM, C_BLOCK_CHROMIUM);
        copy(ModBlockTagsProvider.C_ORES_COBALT, cTag("ores/cobalt"));
        copy(ModBlockTagsProvider.C_ORES_DEEPSLATE_COBALT, cTag("ores/deepslate_cobalt"));
        copy(ModBlockTagsProvider.C_BLOCK_RAW_COBALT, C_BLOCK_RAW_COBALT);
        copy(ModBlockTagsProvider.C_BLOCK_COBALT, C_BLOCK_COBALT);
        copy(ModBlockTagsProvider.C_ORES_INDIUM, cTag("ores/indium"));
        copy(ModBlockTagsProvider.C_ORES_DEEPSLATE_INDIUM, cTag("ores/deepslate_indium"));
        copy(ModBlockTagsProvider.C_BLOCK_RAW_INDIUM, C_BLOCK_RAW_INDIUM);
        copy(ModBlockTagsProvider.C_BLOCK_INDIUM, C_BLOCK_INDIUM);
        copy(ModBlockTagsProvider.C_ORES_IRIDIUM, cTag("ores/iridium"));
        copy(ModBlockTagsProvider.C_ORES_DEEPSLATE_IRIDIUM, cTag("ores/deepslate_iridium"));
        copy(ModBlockTagsProvider.C_BLOCK_RAW_IRIDIUM, C_BLOCK_RAW_IRIDIUM);
        copy(ModBlockTagsProvider.C_BLOCK_IRIDIUM, C_BLOCK_IRIDIUM);
        copy(ModBlockTagsProvider.C_ORES_LEAD, cTag("ores/lead"));
        copy(ModBlockTagsProvider.C_ORES_DEEPSLATE_LEAD, cTag("ores/deepslate_lead"));
        copy(ModBlockTagsProvider.C_BLOCK_RAW_LEAD, C_BLOCK_RAW_LEAD);
        copy(ModBlockTagsProvider.C_BLOCK_LEAD, C_BLOCK_LEAD);
        copy(ModBlockTagsProvider.C_ORES_LITHIUM, cTag("ores/lithium"));
        copy(ModBlockTagsProvider.C_ORES_DEEPSLATE_LITHIUM, cTag("ores/deepslate_lithium"));
        copy(ModBlockTagsProvider.C_BLOCK_RAW_LITHIUM, C_BLOCK_RAW_LITHIUM);
        copy(ModBlockTagsProvider.C_BLOCK_LITHIUM, C_BLOCK_LITHIUM);
        copy(ModBlockTagsProvider.C_ORES_MAGNESIUM, cTag("ores/magnesium"));
        copy(ModBlockTagsProvider.C_ORES_DEEPSLATE_MAGNESIUM, cTag("ores/deepslate_magnesium"));
        copy(ModBlockTagsProvider.C_BLOCK_RAW_MAGNESIUM, C_BLOCK_RAW_MAGNESIUM);
        copy(ModBlockTagsProvider.C_BLOCK_MAGNESIUM, C_BLOCK_MAGNESIUM);
        copy(ModBlockTagsProvider.C_ORES_MANGANESE, cTag("ores/manganese"));
        copy(ModBlockTagsProvider.C_ORES_DEEPSLATE_MANGANESE, cTag("ores/deepslate_manganese"));
        copy(ModBlockTagsProvider.C_BLOCK_RAW_MANGANESE, C_BLOCK_RAW_MANGANESE);
        copy(ModBlockTagsProvider.C_BLOCK_MANGANESE, C_BLOCK_MANGANESE);
        copy(ModBlockTagsProvider.C_ORES_NICKEL, cTag("ores/nickel"));
        copy(ModBlockTagsProvider.C_ORES_DEEPSLATE_NICKEL, cTag("ores/deepslate_nickel"));
        copy(ModBlockTagsProvider.C_BLOCK_RAW_NICKEL, C_BLOCK_RAW_NICKEL);
        copy(ModBlockTagsProvider.C_BLOCK_NICKEL, C_BLOCK_NICKEL);
        copy(ModBlockTagsProvider.C_ORES_OSMIUM, cTag("ores/osmium"));
        copy(ModBlockTagsProvider.C_ORES_DEEPSLATE_OSMIUM, cTag("ores/deepslate_osmium"));
        copy(ModBlockTagsProvider.C_BLOCK_RAW_OSMIUM, C_BLOCK_RAW_OSMIUM);
        copy(ModBlockTagsProvider.C_BLOCK_OSMIUM, C_BLOCK_OSMIUM);
        copy(ModBlockTagsProvider.C_ORES_PLATINUM, cTag("ores/platinum"));
        copy(ModBlockTagsProvider.C_ORES_DEEPSLATE_PLATINUM, cTag("ores/deepslate_platinum"));
        copy(ModBlockTagsProvider.C_BLOCK_RAW_PLATINUM, C_BLOCK_RAW_PLATINUM);
        copy(ModBlockTagsProvider.C_BLOCK_PLATINUM, C_BLOCK_PLATINUM);
        copy(ModBlockTagsProvider.C_BLOCK_PLUTONIUM, C_BLOCK_PLUTONIUM);
        copy(ModBlockTagsProvider.C_BLOCK_POLONIUM, C_BLOCK_POLONIUM);
        copy(ModBlockTagsProvider.C_ORES_PROMETHIUM, cTag("ores/promethium"));
        copy(ModBlockTagsProvider.C_ORES_DEEPSLATE_PROMETHIUM, cTag("ores/deepslate_promethium"));
        copy(ModBlockTagsProvider.C_BLOCK_RAW_PROMETHIUM, C_BLOCK_RAW_PROMETHIUM);
        copy(ModBlockTagsProvider.C_BLOCK_PROMETHIUM, C_BLOCK_PROMETHIUM);
        copy(ModBlockTagsProvider.C_ORES_RADIUM, cTag("ores/radium"));
        copy(ModBlockTagsProvider.C_ORES_DEEPSLATE_RADIUM, cTag("ores/deepslate_radium"));
        copy(ModBlockTagsProvider.C_BLOCK_RAW_RADIUM, C_BLOCK_RAW_RADIUM);
        copy(ModBlockTagsProvider.C_BLOCK_RADIUM, C_BLOCK_RADIUM);
        copy(ModBlockTagsProvider.C_ORES_RHODIUM, cTag("ores/rhodium"));
        copy(ModBlockTagsProvider.C_ORES_DEEPSLATE_RHODIUM, cTag("ores/deepslate_rhodium"));
        copy(ModBlockTagsProvider.C_BLOCK_RAW_RHODIUM, C_BLOCK_RAW_RHODIUM);
        copy(ModBlockTagsProvider.C_BLOCK_RHODIUM, C_BLOCK_RHODIUM);
        copy(ModBlockTagsProvider.C_ORES_SILVER, cTag("ores/silver"));
        copy(ModBlockTagsProvider.C_ORES_DEEPSLATE_SILVER, cTag("ores/deepslate_silver"));
        copy(ModBlockTagsProvider.C_BLOCK_RAW_SILVER, C_BLOCK_RAW_SILVER);
        copy(ModBlockTagsProvider.C_BLOCK_SILVER, C_BLOCK_SILVER);
        copy(ModBlockTagsProvider.C_ORES_TANTALUM, cTag("ores/tantalum"));
        copy(ModBlockTagsProvider.C_ORES_DEEPSLATE_TANTALUM, cTag("ores/deepslate_tantalum"));
        copy(ModBlockTagsProvider.C_BLOCK_RAW_TANTALUM, C_BLOCK_RAW_TANTALUM);
        copy(ModBlockTagsProvider.C_BLOCK_TANTALUM, C_BLOCK_TANTALUM);
        copy(ModBlockTagsProvider.C_ORES_THORIUM, cTag("ores/thorium"));
        copy(ModBlockTagsProvider.C_ORES_DEEPSLATE_THORIUM, cTag("ores/deepslate_thorium"));
        copy(ModBlockTagsProvider.C_BLOCK_RAW_THORIUM, C_BLOCK_RAW_THORIUM);
        copy(ModBlockTagsProvider.C_BLOCK_THORIUM, C_BLOCK_THORIUM);
        copy(ModBlockTagsProvider.C_ORES_TIN, C_ORES_TIN);
        copy(ModBlockTagsProvider.C_ORES_DEEPSLATE_TIN, C_ORES_DEEPSLATE_TIN);
        copy(ModBlockTagsProvider.C_BLOCK_RAW_TIN, C_BLOCK_RAW_TIN);
        copy(ModBlockTagsProvider.C_BLOCK_TIN, C_BLOCK_TIN);
        copy(ModBlockTagsProvider.C_ORES_TITANIUM, cTag("ores/titanium"));
        copy(ModBlockTagsProvider.C_ORES_DEEPSLATE_TITANIUM, cTag("ores/deepslate_titanium"));
        copy(ModBlockTagsProvider.C_BLOCK_RAW_TITANIUM, C_BLOCK_RAW_TITANIUM);
        copy(ModBlockTagsProvider.C_BLOCK_TITANIUM, C_BLOCK_TITANIUM);
        copy(ModBlockTagsProvider.C_ORES_TUNGSTEN, cTag("ores/tungsten"));
        copy(ModBlockTagsProvider.C_ORES_DEEPSLATE_TUNGSTEN, cTag("ores/deepslate_tungsten"));
        copy(ModBlockTagsProvider.C_BLOCK_RAW_TUNGSTEN, C_BLOCK_RAW_TUNGSTEN);
        copy(ModBlockTagsProvider.C_BLOCK_TUNGSTEN, C_BLOCK_TUNGSTEN);
        copy(ModBlockTagsProvider.C_ORES_URANIUM, cTag("ores/uranium"));
        copy(ModBlockTagsProvider.C_ORES_DEEPSLATE_URANIUM, cTag("ores/deepslate_uranium"));
        copy(ModBlockTagsProvider.C_BLOCK_RAW_URANIUM, C_BLOCK_RAW_URANIUM);
        copy(ModBlockTagsProvider.C_BLOCK_URANIUM, C_BLOCK_URANIUM);
        copy(ModBlockTagsProvider.C_ORES_ZINC, cTag("ores/zinc"));
        copy(ModBlockTagsProvider.C_ORES_DEEPSLATE_ZINC, cTag("ores/deepslate_zinc"));
        copy(ModBlockTagsProvider.C_BLOCK_RAW_ZINC, C_BLOCK_RAW_ZINC);
        copy(ModBlockTagsProvider.C_BLOCK_ZINC, C_BLOCK_ZINC);
        copy(ModBlockTagsProvider.C_ORES_ZIRCONIUM, cTag("ores/zirconium"));
        copy(ModBlockTagsProvider.C_ORES_DEEPSLATE_ZIRCONIUM, cTag("ores/deepslate_zirconium"));
        copy(ModBlockTagsProvider.C_BLOCK_RAW_ZIRCONIUM, C_BLOCK_RAW_ZIRCONIUM);
        copy(ModBlockTagsProvider.C_BLOCK_ZIRCONIUM, C_BLOCK_ZIRCONIUM);

        tag(C_INGOTS_ACTINIUM).add(ModItems.ACTINIUM_INGOT.get());
        tag(C_RAW_MATERIALS_ACTINIUM).add(ModItems.RAW_ACTINIUM.get());
        tag(C_INGOTS_ALUMINUM).add(ModItems.ALUMINUM_INGOT.get());
        tag(C_RAW_MATERIALS_ALUMINUM).add(ModItems.RAW_ALUMINUM.get());
        tag(C_INGOTS_ANTIMONY).add(ModItems.ANTIMONY_INGOT.get());
        tag(C_RAW_MATERIALS_ANTIMONY).add(ModItems.RAW_ANTIMONY.get());
        tag(C_INGOTS_BISMUTH).add(ModItems.BISMUTH_INGOT.get());
        tag(C_RAW_MATERIALS_BISMUTH).add(ModItems.RAW_BISMUTH.get());
        tag(C_INGOTS_CHROMIUM).add(ModItems.CHROMIUM_INGOT.get());
        tag(C_RAW_MATERIALS_CHROMIUM).add(ModItems.RAW_CHROMIUM.get());
        tag(C_INGOTS_COBALT).add(ModItems.COBALT_INGOT.get());
        tag(C_RAW_MATERIALS_COBALT).add(ModItems.RAW_COBALT.get());
        tag(C_INGOTS_INDIUM).add(ModItems.INDIUM_INGOT.get());
        tag(C_RAW_MATERIALS_INDIUM).add(ModItems.RAW_INDIUM.get());
        tag(C_INGOTS_IRIDIUM).add(ModItems.IRIDIUM_INGOT.get());
        tag(C_RAW_MATERIALS_IRIDIUM).add(ModItems.RAW_IRIDIUM.get());
        tag(C_INGOTS_LEAD).add(ModItems.LEAD_INGOT.get());
        tag(C_RAW_MATERIALS_LEAD).add(ModItems.RAW_LEAD.get());
        tag(C_INGOTS_LITHIUM).add(ModItems.LITHIUM_INGOT.get());
        tag(C_RAW_MATERIALS_LITHIUM).add(ModItems.RAW_LITHIUM.get());
        tag(C_INGOTS_MAGNESIUM).add(ModItems.MAGNESIUM_INGOT.get());
        tag(C_RAW_MATERIALS_MAGNESIUM).add(ModItems.RAW_MAGNESIUM.get());
        tag(C_INGOTS_MANGANESE).add(ModItems.MANGANESE_INGOT.get());
        tag(C_RAW_MATERIALS_MANGANESE).add(ModItems.RAW_MANGANESE.get());
        tag(C_INGOTS_NICKEL).add(ModItems.NICKEL_INGOT.get());
        tag(C_RAW_MATERIALS_NICKEL).add(ModItems.RAW_NICKEL.get());
        tag(C_INGOTS_OSMIUM).add(ModItems.OSMIUM_INGOT.get());
        tag(C_RAW_MATERIALS_OSMIUM).add(ModItems.RAW_OSMIUM.get());
        tag(C_INGOTS_PLATINUM).add(ModItems.PLATINUM_INGOT.get());
        tag(C_RAW_MATERIALS_PLATINUM).add(ModItems.RAW_PLATINUM.get());
        tag(C_INGOTS_PLUTONIUM).add(ModItems.PLUTONIUM_INGOT.get());
        tag(C_INGOTS_POLONIUM).add(ModItems.POLONIUM_INGOT.get());
        tag(C_INGOTS_PROMETHIUM).add(ModItems.PROMETHIUM_INGOT.get());
        tag(C_RAW_MATERIALS_PROMETHIUM).add(ModItems.RAW_PROMETHIUM.get());
        tag(C_INGOTS_RADIUM).add(ModItems.RADIUM_INGOT.get());
        tag(C_RAW_MATERIALS_RADIUM).add(ModItems.RAW_RADIUM.get());
        tag(C_INGOTS_RHODIUM).add(ModItems.RHODIUM_INGOT.get());
        tag(C_RAW_MATERIALS_RHODIUM).add(ModItems.RAW_RHODIUM.get());
        tag(C_INGOTS_SILVER).add(ModItems.SILVER_INGOT.get());
        tag(C_RAW_MATERIALS_SILVER).add(ModItems.RAW_SILVER.get());
        tag(C_INGOTS_TANTALUM).add(ModItems.TANTALUM_INGOT.get());
        tag(C_RAW_MATERIALS_TANTALUM).add(ModItems.RAW_TANTALUM.get());
        tag(C_INGOTS_THORIUM).add(ModItems.THORIUM_INGOT.get());
        tag(C_RAW_MATERIALS_THORIUM).add(ModItems.RAW_THORIUM.get());
        tag(C_INGOTS_TIN).add(ModItems.TIN_INGOT.get());
        tag(C_RAW_MATERIALS_TIN).add(ModItems.RAW_TIN.get());
        tag(C_INGOTS_TITANIUM).add(ModItems.TITANIUM_INGOT.get());
        tag(C_RAW_MATERIALS_TITANIUM).add(ModItems.RAW_TITANIUM.get());
        tag(C_INGOTS_TUNGSTEN).add(ModItems.TUNGSTEN_INGOT.get());
        tag(C_RAW_MATERIALS_TUNGSTEN).add(ModItems.RAW_TUNGSTEN.get());
        tag(C_INGOTS_URANIUM).add(ModItems.URANIUM_INGOT.get());
        tag(C_RAW_MATERIALS_URANIUM).add(ModItems.RAW_URANIUM.get());
        tag(C_INGOTS_ZINC).add(ModItems.ZINC_INGOT.get());
        tag(C_RAW_MATERIALS_ZINC).add(ModItems.RAW_ZINC.get());
        tag(C_INGOTS_ZIRCONIUM).add(ModItems.ZIRCONIUM_INGOT.get());
        tag(C_RAW_MATERIALS_ZIRCONIUM).add(ModItems.RAW_ZIRCONIUM.get());

        for (GemMaterials.Gem gem : GemMaterials.ALL) {
            String id = gem.id();
            tag(cTag("gems/" + id)).add(ModItems.GEMS.get(id).get());
            copy(cBlockTag("storage_blocks/" + id), cTag("storage_blocks/" + id));
            if (gem.oreBearing()) {
                copy(cBlockTag("ores/" + id), cTag("ores/" + id));
                copy(cBlockTag("ores/deepslate_" + id), cTag("ores/deepslate_" + id));
            }
        }

        for (MysticalMetals.Metal metal : MysticalMetals.ALL) {
            String id = metal.id();
            ModItems.MysticalMetalItems metalItems = ModItems.MYSTICAL_METALS.get(id);
            tag(cTag("ingots/" + id)).add(metalItems.ingot().get());
            copy(cBlockTag("storage_blocks/" + id), cTag("storage_blocks/" + id));
            if (metal.oreBearing()) {
                tag(cTag("raw_materials/" + id)).add(metalItems.raw().orElseThrow().get());
                copy(cBlockTag("storage_blocks/raw_" + id), cTag("storage_blocks/raw_" + id));
                copy(cBlockTag("ores/" + id), cTag("ores/" + id));
                copy(cBlockTag("ores/deepslate_" + id), cTag("ores/deepslate_" + id));
            }
        }

        for (AlloyMaterials.Alloy alloy : AlloyMaterials.ALL) {
            String id = alloy.id();
            tag(cTag("ingots/" + id)).add(ModItems.ALLOYS.get(id).get());
            copy(cBlockTag("storage_blocks/" + id), cTag("storage_blocks/" + id));
        }

        for (ComponentMaterials.ComponentItem component : ComponentMaterials.ALL) {
            Item item = ModItems.COMPONENTS.get(component.id()).get();
            tag(cTag(component.component().tagPath() + "/" + component.material())).add(item);
            if (ComponentMaterials.RADIOACTIVE_MATERIALS.contains(component.material())) {
                tag(ModItemTags.RADIOACTIVE).add(item);
            }
        }

        tag(ItemTags.TRIM_MATERIALS);
        tag(ModItemTags.RADIOACTIVE);
    }

    private static TagKey<Block> cBlockTag(String path) {
        return TagKey.create(Registries.BLOCK, ResourceLocation.fromNamespaceAndPath("c", path));
    }

    private static TagKey<Item> cTag(String path) {
        return TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", path));
    }
}
