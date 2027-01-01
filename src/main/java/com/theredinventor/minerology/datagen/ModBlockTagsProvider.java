package com.theredinventor.minerology.datagen;

import com.theredinventor.minerology.Minerology;
import com.theredinventor.minerology.registry.AlloyMaterials;
import com.theredinventor.minerology.registry.ModBlocks;
import com.theredinventor.minerology.registry.GemMaterials;
import com.theredinventor.minerology.registry.MysticalMetals;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;

public class ModBlockTagsProvider extends BlockTagsProvider {

    public static final TagKey<Block> C_ORES_ACTINIUM = cTag("ores/actinium");
    public static final TagKey<Block> C_ORES_DEEPSLATE_ACTINIUM = cTag("ores/deepslate_actinium");
    public static final TagKey<Block> C_BLOCK_RAW_ACTINIUM = cTag("storage_blocks/raw_actinium");
    public static final TagKey<Block> C_BLOCK_ACTINIUM = cTag("storage_blocks/actinium");
    public static final TagKey<Block> C_ORES_ALUMINUM = cTag("ores/aluminum");
    public static final TagKey<Block> C_ORES_DEEPSLATE_ALUMINUM = cTag("ores/deepslate_aluminum");
    public static final TagKey<Block> C_BLOCK_RAW_ALUMINUM = cTag("storage_blocks/raw_aluminum");
    public static final TagKey<Block> C_BLOCK_ALUMINUM = cTag("storage_blocks/aluminum");
    public static final TagKey<Block> C_ORES_ANTIMONY = cTag("ores/antimony");
    public static final TagKey<Block> C_ORES_DEEPSLATE_ANTIMONY = cTag("ores/deepslate_antimony");
    public static final TagKey<Block> C_BLOCK_RAW_ANTIMONY = cTag("storage_blocks/raw_antimony");
    public static final TagKey<Block> C_BLOCK_ANTIMONY = cTag("storage_blocks/antimony");
    public static final TagKey<Block> C_ORES_BISMUTH = cTag("ores/bismuth");
    public static final TagKey<Block> C_ORES_DEEPSLATE_BISMUTH = cTag("ores/deepslate_bismuth");
    public static final TagKey<Block> C_BLOCK_RAW_BISMUTH = cTag("storage_blocks/raw_bismuth");
    public static final TagKey<Block> C_BLOCK_BISMUTH = cTag("storage_blocks/bismuth");
    public static final TagKey<Block> C_ORES_CHROMIUM = cTag("ores/chromium");
    public static final TagKey<Block> C_ORES_DEEPSLATE_CHROMIUM = cTag("ores/deepslate_chromium");
    public static final TagKey<Block> C_BLOCK_RAW_CHROMIUM = cTag("storage_blocks/raw_chromium");
    public static final TagKey<Block> C_BLOCK_CHROMIUM = cTag("storage_blocks/chromium");
    public static final TagKey<Block> C_ORES_COBALT = cTag("ores/cobalt");
    public static final TagKey<Block> C_ORES_DEEPSLATE_COBALT = cTag("ores/deepslate_cobalt");
    public static final TagKey<Block> C_BLOCK_RAW_COBALT = cTag("storage_blocks/raw_cobalt");
    public static final TagKey<Block> C_BLOCK_COBALT = cTag("storage_blocks/cobalt");
    public static final TagKey<Block> C_ORES_INDIUM = cTag("ores/indium");
    public static final TagKey<Block> C_ORES_DEEPSLATE_INDIUM = cTag("ores/deepslate_indium");
    public static final TagKey<Block> C_BLOCK_RAW_INDIUM = cTag("storage_blocks/raw_indium");
    public static final TagKey<Block> C_BLOCK_INDIUM = cTag("storage_blocks/indium");
    public static final TagKey<Block> C_ORES_IRIDIUM = cTag("ores/iridium");
    public static final TagKey<Block> C_ORES_DEEPSLATE_IRIDIUM = cTag("ores/deepslate_iridium");
    public static final TagKey<Block> C_BLOCK_RAW_IRIDIUM = cTag("storage_blocks/raw_iridium");
    public static final TagKey<Block> C_BLOCK_IRIDIUM = cTag("storage_blocks/iridium");
    public static final TagKey<Block> C_ORES_LEAD = cTag("ores/lead");
    public static final TagKey<Block> C_ORES_DEEPSLATE_LEAD = cTag("ores/deepslate_lead");
    public static final TagKey<Block> C_BLOCK_RAW_LEAD = cTag("storage_blocks/raw_lead");
    public static final TagKey<Block> C_BLOCK_LEAD = cTag("storage_blocks/lead");
    public static final TagKey<Block> C_ORES_LITHIUM = cTag("ores/lithium");
    public static final TagKey<Block> C_ORES_DEEPSLATE_LITHIUM = cTag("ores/deepslate_lithium");
    public static final TagKey<Block> C_BLOCK_RAW_LITHIUM = cTag("storage_blocks/raw_lithium");
    public static final TagKey<Block> C_BLOCK_LITHIUM = cTag("storage_blocks/lithium");
    public static final TagKey<Block> C_ORES_MAGNESIUM = cTag("ores/magnesium");
    public static final TagKey<Block> C_ORES_DEEPSLATE_MAGNESIUM = cTag("ores/deepslate_magnesium");
    public static final TagKey<Block> C_BLOCK_RAW_MAGNESIUM = cTag("storage_blocks/raw_magnesium");
    public static final TagKey<Block> C_BLOCK_MAGNESIUM = cTag("storage_blocks/magnesium");
    public static final TagKey<Block> C_ORES_MANGANESE = cTag("ores/manganese");
    public static final TagKey<Block> C_ORES_DEEPSLATE_MANGANESE = cTag("ores/deepslate_manganese");
    public static final TagKey<Block> C_BLOCK_RAW_MANGANESE = cTag("storage_blocks/raw_manganese");
    public static final TagKey<Block> C_BLOCK_MANGANESE = cTag("storage_blocks/manganese");
    public static final TagKey<Block> C_ORES_NICKEL = cTag("ores/nickel");
    public static final TagKey<Block> C_ORES_DEEPSLATE_NICKEL = cTag("ores/deepslate_nickel");
    public static final TagKey<Block> C_BLOCK_RAW_NICKEL = cTag("storage_blocks/raw_nickel");
    public static final TagKey<Block> C_BLOCK_NICKEL = cTag("storage_blocks/nickel");
    public static final TagKey<Block> C_ORES_OSMIUM = cTag("ores/osmium");
    public static final TagKey<Block> C_ORES_DEEPSLATE_OSMIUM = cTag("ores/deepslate_osmium");
    public static final TagKey<Block> C_BLOCK_RAW_OSMIUM = cTag("storage_blocks/raw_osmium");
    public static final TagKey<Block> C_BLOCK_OSMIUM = cTag("storage_blocks/osmium");
    public static final TagKey<Block> C_ORES_PLATINUM = cTag("ores/platinum");
    public static final TagKey<Block> C_ORES_DEEPSLATE_PLATINUM = cTag("ores/deepslate_platinum");
    public static final TagKey<Block> C_BLOCK_RAW_PLATINUM = cTag("storage_blocks/raw_platinum");
    public static final TagKey<Block> C_BLOCK_PLATINUM = cTag("storage_blocks/platinum");
    public static final TagKey<Block> C_BLOCK_PLUTONIUM = cTag("storage_blocks/plutonium");
    public static final TagKey<Block> C_BLOCK_POLONIUM = cTag("storage_blocks/polonium");
    public static final TagKey<Block> C_ORES_PROMETHIUM = cTag("ores/promethium");
    public static final TagKey<Block> C_ORES_DEEPSLATE_PROMETHIUM = cTag("ores/deepslate_promethium");
    public static final TagKey<Block> C_BLOCK_RAW_PROMETHIUM = cTag("storage_blocks/raw_promethium");
    public static final TagKey<Block> C_BLOCK_PROMETHIUM = cTag("storage_blocks/promethium");
    public static final TagKey<Block> C_ORES_RADIUM = cTag("ores/radium");
    public static final TagKey<Block> C_ORES_DEEPSLATE_RADIUM = cTag("ores/deepslate_radium");
    public static final TagKey<Block> C_BLOCK_RAW_RADIUM = cTag("storage_blocks/raw_radium");
    public static final TagKey<Block> C_BLOCK_RADIUM = cTag("storage_blocks/radium");
    public static final TagKey<Block> C_ORES_RHODIUM = cTag("ores/rhodium");
    public static final TagKey<Block> C_ORES_DEEPSLATE_RHODIUM = cTag("ores/deepslate_rhodium");
    public static final TagKey<Block> C_BLOCK_RAW_RHODIUM = cTag("storage_blocks/raw_rhodium");
    public static final TagKey<Block> C_BLOCK_RHODIUM = cTag("storage_blocks/rhodium");
    public static final TagKey<Block> C_ORES_SILVER = cTag("ores/silver");
    public static final TagKey<Block> C_ORES_DEEPSLATE_SILVER = cTag("ores/deepslate_silver");
    public static final TagKey<Block> C_BLOCK_RAW_SILVER = cTag("storage_blocks/raw_silver");
    public static final TagKey<Block> C_BLOCK_SILVER = cTag("storage_blocks/silver");
    public static final TagKey<Block> C_ORES_TANTALUM = cTag("ores/tantalum");
    public static final TagKey<Block> C_ORES_DEEPSLATE_TANTALUM = cTag("ores/deepslate_tantalum");
    public static final TagKey<Block> C_BLOCK_RAW_TANTALUM = cTag("storage_blocks/raw_tantalum");
    public static final TagKey<Block> C_BLOCK_TANTALUM = cTag("storage_blocks/tantalum");
    public static final TagKey<Block> C_ORES_THORIUM = cTag("ores/thorium");
    public static final TagKey<Block> C_ORES_DEEPSLATE_THORIUM = cTag("ores/deepslate_thorium");
    public static final TagKey<Block> C_BLOCK_RAW_THORIUM = cTag("storage_blocks/raw_thorium");
    public static final TagKey<Block> C_BLOCK_THORIUM = cTag("storage_blocks/thorium");
    public static final TagKey<Block> C_ORES_TIN = cTag("ores/tin");
    public static final TagKey<Block> C_ORES_DEEPSLATE_TIN = cTag("ores/deepslate_tin");
    public static final TagKey<Block> C_BLOCK_RAW_TIN = cTag("storage_blocks/raw_tin");
    public static final TagKey<Block> C_BLOCK_TIN = cTag("storage_blocks/tin");
    public static final TagKey<Block> C_ORES_TITANIUM = cTag("ores/titanium");
    public static final TagKey<Block> C_ORES_DEEPSLATE_TITANIUM = cTag("ores/deepslate_titanium");
    public static final TagKey<Block> C_BLOCK_RAW_TITANIUM = cTag("storage_blocks/raw_titanium");
    public static final TagKey<Block> C_BLOCK_TITANIUM = cTag("storage_blocks/titanium");
    public static final TagKey<Block> C_ORES_TUNGSTEN = cTag("ores/tungsten");
    public static final TagKey<Block> C_ORES_DEEPSLATE_TUNGSTEN = cTag("ores/deepslate_tungsten");
    public static final TagKey<Block> C_BLOCK_RAW_TUNGSTEN = cTag("storage_blocks/raw_tungsten");
    public static final TagKey<Block> C_BLOCK_TUNGSTEN = cTag("storage_blocks/tungsten");
    public static final TagKey<Block> C_ORES_URANIUM = cTag("ores/uranium");
    public static final TagKey<Block> C_ORES_DEEPSLATE_URANIUM = cTag("ores/deepslate_uranium");
    public static final TagKey<Block> C_BLOCK_RAW_URANIUM = cTag("storage_blocks/raw_uranium");
    public static final TagKey<Block> C_BLOCK_URANIUM = cTag("storage_blocks/uranium");
    public static final TagKey<Block> C_ORES_ZINC = cTag("ores/zinc");
    public static final TagKey<Block> C_ORES_DEEPSLATE_ZINC = cTag("ores/deepslate_zinc");
    public static final TagKey<Block> C_BLOCK_RAW_ZINC = cTag("storage_blocks/raw_zinc");
    public static final TagKey<Block> C_BLOCK_ZINC = cTag("storage_blocks/zinc");
    public static final TagKey<Block> C_ORES_ZIRCONIUM = cTag("ores/zirconium");
    public static final TagKey<Block> C_ORES_DEEPSLATE_ZIRCONIUM = cTag("ores/deepslate_zirconium");
    public static final TagKey<Block> C_BLOCK_RAW_ZIRCONIUM = cTag("storage_blocks/raw_zirconium");
    public static final TagKey<Block> C_BLOCK_ZIRCONIUM = cTag("storage_blocks/zirconium");

    public ModBlockTagsProvider(
            PackOutput output,
            CompletableFuture<HolderLookup.Provider> lookupProvider,
            @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, Minerology.MODID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(C_ORES_ACTINIUM).add(ModBlocks.ACTINIUM_ORE.get(), ModBlocks.NETHER_ACTINIUM_ORE.get(), ModBlocks.END_ACTINIUM_ORE.get());
        tag(C_ORES_DEEPSLATE_ACTINIUM).add(ModBlocks.DEEPSLATE_ACTINIUM_ORE.get());
        tag(C_BLOCK_RAW_ACTINIUM).add(ModBlocks.RAW_ACTINIUM_BLOCK.get());
        tag(C_BLOCK_ACTINIUM).add(ModBlocks.ACTINIUM_BLOCK.get());
        tag(C_ORES_ALUMINUM).add(ModBlocks.ALUMINUM_ORE.get(), ModBlocks.NETHER_ALUMINUM_ORE.get(), ModBlocks.END_ALUMINUM_ORE.get());
        tag(C_ORES_DEEPSLATE_ALUMINUM).add(ModBlocks.DEEPSLATE_ALUMINUM_ORE.get());
        tag(C_BLOCK_RAW_ALUMINUM).add(ModBlocks.RAW_ALUMINUM_BLOCK.get());
        tag(C_BLOCK_ALUMINUM).add(ModBlocks.ALUMINUM_BLOCK.get());
        tag(C_ORES_ANTIMONY).add(ModBlocks.ANTIMONY_ORE.get(), ModBlocks.NETHER_ANTIMONY_ORE.get(), ModBlocks.END_ANTIMONY_ORE.get());
        tag(C_ORES_DEEPSLATE_ANTIMONY).add(ModBlocks.DEEPSLATE_ANTIMONY_ORE.get());
        tag(C_BLOCK_RAW_ANTIMONY).add(ModBlocks.RAW_ANTIMONY_BLOCK.get());
        tag(C_BLOCK_ANTIMONY).add(ModBlocks.ANTIMONY_BLOCK.get());
        tag(C_ORES_BISMUTH).add(ModBlocks.BISMUTH_ORE.get(), ModBlocks.NETHER_BISMUTH_ORE.get(), ModBlocks.END_BISMUTH_ORE.get());
        tag(C_ORES_DEEPSLATE_BISMUTH).add(ModBlocks.DEEPSLATE_BISMUTH_ORE.get());
        tag(C_BLOCK_RAW_BISMUTH).add(ModBlocks.RAW_BISMUTH_BLOCK.get());
        tag(C_BLOCK_BISMUTH).add(ModBlocks.BISMUTH_BLOCK.get());
        tag(C_ORES_CHROMIUM).add(ModBlocks.CHROMIUM_ORE.get(), ModBlocks.NETHER_CHROMIUM_ORE.get(), ModBlocks.END_CHROMIUM_ORE.get());
        tag(C_ORES_DEEPSLATE_CHROMIUM).add(ModBlocks.DEEPSLATE_CHROMIUM_ORE.get());
        tag(C_BLOCK_RAW_CHROMIUM).add(ModBlocks.RAW_CHROMIUM_BLOCK.get());
        tag(C_BLOCK_CHROMIUM).add(ModBlocks.CHROMIUM_BLOCK.get());
        tag(C_ORES_COBALT).add(ModBlocks.COBALT_ORE.get(), ModBlocks.NETHER_COBALT_ORE.get(), ModBlocks.END_COBALT_ORE.get());
        tag(C_ORES_DEEPSLATE_COBALT).add(ModBlocks.DEEPSLATE_COBALT_ORE.get());
        tag(C_BLOCK_RAW_COBALT).add(ModBlocks.RAW_COBALT_BLOCK.get());
        tag(C_BLOCK_COBALT).add(ModBlocks.COBALT_BLOCK.get());
        tag(C_ORES_INDIUM).add(ModBlocks.INDIUM_ORE.get(), ModBlocks.NETHER_INDIUM_ORE.get(), ModBlocks.END_INDIUM_ORE.get());
        tag(C_ORES_DEEPSLATE_INDIUM).add(ModBlocks.DEEPSLATE_INDIUM_ORE.get());
        tag(C_BLOCK_RAW_INDIUM).add(ModBlocks.RAW_INDIUM_BLOCK.get());
        tag(C_BLOCK_INDIUM).add(ModBlocks.INDIUM_BLOCK.get());
        tag(C_ORES_IRIDIUM).add(ModBlocks.IRIDIUM_ORE.get(), ModBlocks.NETHER_IRIDIUM_ORE.get(), ModBlocks.END_IRIDIUM_ORE.get());
        tag(C_ORES_DEEPSLATE_IRIDIUM).add(ModBlocks.DEEPSLATE_IRIDIUM_ORE.get());
        tag(C_BLOCK_RAW_IRIDIUM).add(ModBlocks.RAW_IRIDIUM_BLOCK.get());
        tag(C_BLOCK_IRIDIUM).add(ModBlocks.IRIDIUM_BLOCK.get());
        tag(C_ORES_LEAD).add(ModBlocks.LEAD_ORE.get(), ModBlocks.NETHER_LEAD_ORE.get(), ModBlocks.END_LEAD_ORE.get());
        tag(C_ORES_DEEPSLATE_LEAD).add(ModBlocks.DEEPSLATE_LEAD_ORE.get());
        tag(C_BLOCK_RAW_LEAD).add(ModBlocks.RAW_LEAD_BLOCK.get());
        tag(C_BLOCK_LEAD).add(ModBlocks.LEAD_BLOCK.get());
        tag(C_ORES_LITHIUM).add(ModBlocks.LITHIUM_ORE.get(), ModBlocks.NETHER_LITHIUM_ORE.get(), ModBlocks.END_LITHIUM_ORE.get());
        tag(C_ORES_DEEPSLATE_LITHIUM).add(ModBlocks.DEEPSLATE_LITHIUM_ORE.get());
        tag(C_BLOCK_RAW_LITHIUM).add(ModBlocks.RAW_LITHIUM_BLOCK.get());
        tag(C_BLOCK_LITHIUM).add(ModBlocks.LITHIUM_BLOCK.get());
        tag(C_ORES_MAGNESIUM).add(ModBlocks.MAGNESIUM_ORE.get(), ModBlocks.NETHER_MAGNESIUM_ORE.get(), ModBlocks.END_MAGNESIUM_ORE.get());
        tag(C_ORES_DEEPSLATE_MAGNESIUM).add(ModBlocks.DEEPSLATE_MAGNESIUM_ORE.get());
        tag(C_BLOCK_RAW_MAGNESIUM).add(ModBlocks.RAW_MAGNESIUM_BLOCK.get());
        tag(C_BLOCK_MAGNESIUM).add(ModBlocks.MAGNESIUM_BLOCK.get());
        tag(C_ORES_MANGANESE).add(ModBlocks.MANGANESE_ORE.get(), ModBlocks.NETHER_MANGANESE_ORE.get(), ModBlocks.END_MANGANESE_ORE.get());
        tag(C_ORES_DEEPSLATE_MANGANESE).add(ModBlocks.DEEPSLATE_MANGANESE_ORE.get());
        tag(C_BLOCK_RAW_MANGANESE).add(ModBlocks.RAW_MANGANESE_BLOCK.get());
        tag(C_BLOCK_MANGANESE).add(ModBlocks.MANGANESE_BLOCK.get());
        tag(C_ORES_NICKEL).add(ModBlocks.NICKEL_ORE.get(), ModBlocks.NETHER_NICKEL_ORE.get(), ModBlocks.END_NICKEL_ORE.get());
        tag(C_ORES_DEEPSLATE_NICKEL).add(ModBlocks.DEEPSLATE_NICKEL_ORE.get());
        tag(C_BLOCK_RAW_NICKEL).add(ModBlocks.RAW_NICKEL_BLOCK.get());
        tag(C_BLOCK_NICKEL).add(ModBlocks.NICKEL_BLOCK.get());
        tag(C_ORES_OSMIUM).add(ModBlocks.OSMIUM_ORE.get(), ModBlocks.NETHER_OSMIUM_ORE.get(), ModBlocks.END_OSMIUM_ORE.get());
        tag(C_ORES_DEEPSLATE_OSMIUM).add(ModBlocks.DEEPSLATE_OSMIUM_ORE.get());
        tag(C_BLOCK_RAW_OSMIUM).add(ModBlocks.RAW_OSMIUM_BLOCK.get());
        tag(C_BLOCK_OSMIUM).add(ModBlocks.OSMIUM_BLOCK.get());
        tag(C_ORES_PLATINUM).add(ModBlocks.PLATINUM_ORE.get(), ModBlocks.NETHER_PLATINUM_ORE.get(), ModBlocks.END_PLATINUM_ORE.get());
        tag(C_ORES_DEEPSLATE_PLATINUM).add(ModBlocks.DEEPSLATE_PLATINUM_ORE.get());
        tag(C_BLOCK_RAW_PLATINUM).add(ModBlocks.RAW_PLATINUM_BLOCK.get());
        tag(C_BLOCK_PLATINUM).add(ModBlocks.PLATINUM_BLOCK.get());
        tag(C_BLOCK_PLUTONIUM).add(ModBlocks.PLUTONIUM_BLOCK.get());
        tag(C_BLOCK_POLONIUM).add(ModBlocks.POLONIUM_BLOCK.get());
        tag(C_ORES_PROMETHIUM).add(ModBlocks.PROMETHIUM_ORE.get(), ModBlocks.NETHER_PROMETHIUM_ORE.get(), ModBlocks.END_PROMETHIUM_ORE.get());
        tag(C_ORES_DEEPSLATE_PROMETHIUM).add(ModBlocks.DEEPSLATE_PROMETHIUM_ORE.get());
        tag(C_BLOCK_RAW_PROMETHIUM).add(ModBlocks.RAW_PROMETHIUM_BLOCK.get());
        tag(C_BLOCK_PROMETHIUM).add(ModBlocks.PROMETHIUM_BLOCK.get());
        tag(C_ORES_RADIUM).add(ModBlocks.RADIUM_ORE.get(), ModBlocks.NETHER_RADIUM_ORE.get(), ModBlocks.END_RADIUM_ORE.get());
        tag(C_ORES_DEEPSLATE_RADIUM).add(ModBlocks.DEEPSLATE_RADIUM_ORE.get());
        tag(C_BLOCK_RAW_RADIUM).add(ModBlocks.RAW_RADIUM_BLOCK.get());
        tag(C_BLOCK_RADIUM).add(ModBlocks.RADIUM_BLOCK.get());
        tag(C_ORES_RHODIUM).add(ModBlocks.RHODIUM_ORE.get(), ModBlocks.NETHER_RHODIUM_ORE.get(), ModBlocks.END_RHODIUM_ORE.get());
        tag(C_ORES_DEEPSLATE_RHODIUM).add(ModBlocks.DEEPSLATE_RHODIUM_ORE.get());
        tag(C_BLOCK_RAW_RHODIUM).add(ModBlocks.RAW_RHODIUM_BLOCK.get());
        tag(C_BLOCK_RHODIUM).add(ModBlocks.RHODIUM_BLOCK.get());
        tag(C_ORES_SILVER).add(ModBlocks.SILVER_ORE.get(), ModBlocks.NETHER_SILVER_ORE.get(), ModBlocks.END_SILVER_ORE.get());
        tag(C_ORES_DEEPSLATE_SILVER).add(ModBlocks.DEEPSLATE_SILVER_ORE.get());
        tag(C_BLOCK_RAW_SILVER).add(ModBlocks.RAW_SILVER_BLOCK.get());
        tag(C_BLOCK_SILVER).add(ModBlocks.SILVER_BLOCK.get());
        tag(C_ORES_TANTALUM).add(ModBlocks.TANTALUM_ORE.get(), ModBlocks.NETHER_TANTALUM_ORE.get(), ModBlocks.END_TANTALUM_ORE.get());
        tag(C_ORES_DEEPSLATE_TANTALUM).add(ModBlocks.DEEPSLATE_TANTALUM_ORE.get());
        tag(C_BLOCK_RAW_TANTALUM).add(ModBlocks.RAW_TANTALUM_BLOCK.get());
        tag(C_BLOCK_TANTALUM).add(ModBlocks.TANTALUM_BLOCK.get());
        tag(C_ORES_THORIUM).add(ModBlocks.THORIUM_ORE.get(), ModBlocks.NETHER_THORIUM_ORE.get(), ModBlocks.END_THORIUM_ORE.get());
        tag(C_ORES_DEEPSLATE_THORIUM).add(ModBlocks.DEEPSLATE_THORIUM_ORE.get());
        tag(C_BLOCK_RAW_THORIUM).add(ModBlocks.RAW_THORIUM_BLOCK.get());
        tag(C_BLOCK_THORIUM).add(ModBlocks.THORIUM_BLOCK.get());
        tag(C_ORES_TIN).add(ModBlocks.TIN_ORE.get(), ModBlocks.NETHER_TIN_ORE.get(), ModBlocks.END_TIN_ORE.get());
        tag(C_ORES_DEEPSLATE_TIN).add(ModBlocks.DEEPSLATE_TIN_ORE.get());
        tag(C_BLOCK_RAW_TIN).add(ModBlocks.RAW_TIN_BLOCK.get());
        tag(C_BLOCK_TIN).add(ModBlocks.TIN_BLOCK.get());
        tag(C_ORES_TITANIUM).add(ModBlocks.TITANIUM_ORE.get(), ModBlocks.NETHER_TITANIUM_ORE.get(), ModBlocks.END_TITANIUM_ORE.get());
        tag(C_ORES_DEEPSLATE_TITANIUM).add(ModBlocks.DEEPSLATE_TITANIUM_ORE.get());
        tag(C_BLOCK_RAW_TITANIUM).add(ModBlocks.RAW_TITANIUM_BLOCK.get());
        tag(C_BLOCK_TITANIUM).add(ModBlocks.TITANIUM_BLOCK.get());
        tag(C_ORES_TUNGSTEN).add(ModBlocks.TUNGSTEN_ORE.get(), ModBlocks.NETHER_TUNGSTEN_ORE.get(), ModBlocks.END_TUNGSTEN_ORE.get());
        tag(C_ORES_DEEPSLATE_TUNGSTEN).add(ModBlocks.DEEPSLATE_TUNGSTEN_ORE.get());
        tag(C_BLOCK_RAW_TUNGSTEN).add(ModBlocks.RAW_TUNGSTEN_BLOCK.get());
        tag(C_BLOCK_TUNGSTEN).add(ModBlocks.TUNGSTEN_BLOCK.get());
        tag(C_ORES_URANIUM).add(ModBlocks.URANIUM_ORE.get(), ModBlocks.NETHER_URANIUM_ORE.get(), ModBlocks.END_URANIUM_ORE.get());
        tag(C_ORES_DEEPSLATE_URANIUM).add(ModBlocks.DEEPSLATE_URANIUM_ORE.get());
        tag(C_BLOCK_RAW_URANIUM).add(ModBlocks.RAW_URANIUM_BLOCK.get());
        tag(C_BLOCK_URANIUM).add(ModBlocks.URANIUM_BLOCK.get());
        tag(C_ORES_ZINC).add(ModBlocks.ZINC_ORE.get(), ModBlocks.NETHER_ZINC_ORE.get(), ModBlocks.END_ZINC_ORE.get());
        tag(C_ORES_DEEPSLATE_ZINC).add(ModBlocks.DEEPSLATE_ZINC_ORE.get());
        tag(C_BLOCK_RAW_ZINC).add(ModBlocks.RAW_ZINC_BLOCK.get());
        tag(C_BLOCK_ZINC).add(ModBlocks.ZINC_BLOCK.get());
        tag(C_ORES_ZIRCONIUM).add(ModBlocks.ZIRCONIUM_ORE.get(), ModBlocks.NETHER_ZIRCONIUM_ORE.get(), ModBlocks.END_ZIRCONIUM_ORE.get());
        tag(C_ORES_DEEPSLATE_ZIRCONIUM).add(ModBlocks.DEEPSLATE_ZIRCONIUM_ORE.get());
        tag(C_BLOCK_RAW_ZIRCONIUM).add(ModBlocks.RAW_ZIRCONIUM_BLOCK.get());
        tag(C_BLOCK_ZIRCONIUM).add(ModBlocks.ZIRCONIUM_BLOCK.get());

        tag(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(ModBlocks.ACTINIUM_ORE.get(), ModBlocks.DEEPSLATE_ACTINIUM_ORE.get(), ModBlocks.NETHER_ACTINIUM_ORE.get(), ModBlocks.END_ACTINIUM_ORE.get(), ModBlocks.RAW_ACTINIUM_BLOCK.get(), ModBlocks.ACTINIUM_BLOCK.get())
                .add(ModBlocks.ALUMINUM_ORE.get(), ModBlocks.DEEPSLATE_ALUMINUM_ORE.get(), ModBlocks.NETHER_ALUMINUM_ORE.get(), ModBlocks.END_ALUMINUM_ORE.get(), ModBlocks.RAW_ALUMINUM_BLOCK.get(), ModBlocks.ALUMINUM_BLOCK.get())
                .add(ModBlocks.ANTIMONY_ORE.get(), ModBlocks.DEEPSLATE_ANTIMONY_ORE.get(), ModBlocks.NETHER_ANTIMONY_ORE.get(), ModBlocks.END_ANTIMONY_ORE.get(), ModBlocks.RAW_ANTIMONY_BLOCK.get(), ModBlocks.ANTIMONY_BLOCK.get())
                .add(ModBlocks.BISMUTH_ORE.get(), ModBlocks.DEEPSLATE_BISMUTH_ORE.get(), ModBlocks.NETHER_BISMUTH_ORE.get(), ModBlocks.END_BISMUTH_ORE.get(), ModBlocks.RAW_BISMUTH_BLOCK.get(), ModBlocks.BISMUTH_BLOCK.get())
                .add(ModBlocks.CHROMIUM_ORE.get(), ModBlocks.DEEPSLATE_CHROMIUM_ORE.get(), ModBlocks.NETHER_CHROMIUM_ORE.get(), ModBlocks.END_CHROMIUM_ORE.get(), ModBlocks.RAW_CHROMIUM_BLOCK.get(), ModBlocks.CHROMIUM_BLOCK.get())
                .add(ModBlocks.COBALT_ORE.get(), ModBlocks.DEEPSLATE_COBALT_ORE.get(), ModBlocks.NETHER_COBALT_ORE.get(), ModBlocks.END_COBALT_ORE.get(), ModBlocks.RAW_COBALT_BLOCK.get(), ModBlocks.COBALT_BLOCK.get())
                .add(ModBlocks.INDIUM_ORE.get(), ModBlocks.DEEPSLATE_INDIUM_ORE.get(), ModBlocks.NETHER_INDIUM_ORE.get(), ModBlocks.END_INDIUM_ORE.get(), ModBlocks.RAW_INDIUM_BLOCK.get(), ModBlocks.INDIUM_BLOCK.get())
                .add(ModBlocks.IRIDIUM_ORE.get(), ModBlocks.DEEPSLATE_IRIDIUM_ORE.get(), ModBlocks.NETHER_IRIDIUM_ORE.get(), ModBlocks.END_IRIDIUM_ORE.get(), ModBlocks.RAW_IRIDIUM_BLOCK.get(), ModBlocks.IRIDIUM_BLOCK.get())
                .add(ModBlocks.LEAD_ORE.get(), ModBlocks.DEEPSLATE_LEAD_ORE.get(), ModBlocks.NETHER_LEAD_ORE.get(), ModBlocks.END_LEAD_ORE.get(), ModBlocks.RAW_LEAD_BLOCK.get(), ModBlocks.LEAD_BLOCK.get())
                .add(ModBlocks.LITHIUM_ORE.get(), ModBlocks.DEEPSLATE_LITHIUM_ORE.get(), ModBlocks.NETHER_LITHIUM_ORE.get(), ModBlocks.END_LITHIUM_ORE.get(), ModBlocks.RAW_LITHIUM_BLOCK.get(), ModBlocks.LITHIUM_BLOCK.get())
                .add(ModBlocks.MAGNESIUM_ORE.get(), ModBlocks.DEEPSLATE_MAGNESIUM_ORE.get(), ModBlocks.NETHER_MAGNESIUM_ORE.get(), ModBlocks.END_MAGNESIUM_ORE.get(), ModBlocks.RAW_MAGNESIUM_BLOCK.get(), ModBlocks.MAGNESIUM_BLOCK.get())
                .add(ModBlocks.MANGANESE_ORE.get(), ModBlocks.DEEPSLATE_MANGANESE_ORE.get(), ModBlocks.NETHER_MANGANESE_ORE.get(), ModBlocks.END_MANGANESE_ORE.get(), ModBlocks.RAW_MANGANESE_BLOCK.get(), ModBlocks.MANGANESE_BLOCK.get())
                .add(ModBlocks.NICKEL_ORE.get(), ModBlocks.DEEPSLATE_NICKEL_ORE.get(), ModBlocks.NETHER_NICKEL_ORE.get(), ModBlocks.END_NICKEL_ORE.get(), ModBlocks.RAW_NICKEL_BLOCK.get(), ModBlocks.NICKEL_BLOCK.get())
                .add(ModBlocks.OSMIUM_ORE.get(), ModBlocks.DEEPSLATE_OSMIUM_ORE.get(), ModBlocks.NETHER_OSMIUM_ORE.get(), ModBlocks.END_OSMIUM_ORE.get(), ModBlocks.RAW_OSMIUM_BLOCK.get(), ModBlocks.OSMIUM_BLOCK.get())
                .add(ModBlocks.PLATINUM_ORE.get(), ModBlocks.DEEPSLATE_PLATINUM_ORE.get(), ModBlocks.NETHER_PLATINUM_ORE.get(), ModBlocks.END_PLATINUM_ORE.get(), ModBlocks.RAW_PLATINUM_BLOCK.get(), ModBlocks.PLATINUM_BLOCK.get())
                .add(ModBlocks.PLUTONIUM_BLOCK.get())
                .add(ModBlocks.POLONIUM_BLOCK.get())
                .add(ModBlocks.PROMETHIUM_ORE.get(), ModBlocks.DEEPSLATE_PROMETHIUM_ORE.get(), ModBlocks.NETHER_PROMETHIUM_ORE.get(), ModBlocks.END_PROMETHIUM_ORE.get(), ModBlocks.RAW_PROMETHIUM_BLOCK.get(), ModBlocks.PROMETHIUM_BLOCK.get())
                .add(ModBlocks.RADIUM_ORE.get(), ModBlocks.DEEPSLATE_RADIUM_ORE.get(), ModBlocks.NETHER_RADIUM_ORE.get(), ModBlocks.END_RADIUM_ORE.get(), ModBlocks.RAW_RADIUM_BLOCK.get(), ModBlocks.RADIUM_BLOCK.get())
                .add(ModBlocks.RHODIUM_ORE.get(), ModBlocks.DEEPSLATE_RHODIUM_ORE.get(), ModBlocks.NETHER_RHODIUM_ORE.get(), ModBlocks.END_RHODIUM_ORE.get(), ModBlocks.RAW_RHODIUM_BLOCK.get(), ModBlocks.RHODIUM_BLOCK.get())
                .add(ModBlocks.SILVER_ORE.get(), ModBlocks.DEEPSLATE_SILVER_ORE.get(), ModBlocks.NETHER_SILVER_ORE.get(), ModBlocks.END_SILVER_ORE.get(), ModBlocks.RAW_SILVER_BLOCK.get(), ModBlocks.SILVER_BLOCK.get())
                .add(ModBlocks.TANTALUM_ORE.get(), ModBlocks.DEEPSLATE_TANTALUM_ORE.get(), ModBlocks.NETHER_TANTALUM_ORE.get(), ModBlocks.END_TANTALUM_ORE.get(), ModBlocks.RAW_TANTALUM_BLOCK.get(), ModBlocks.TANTALUM_BLOCK.get())
                .add(ModBlocks.THORIUM_ORE.get(), ModBlocks.DEEPSLATE_THORIUM_ORE.get(), ModBlocks.NETHER_THORIUM_ORE.get(), ModBlocks.END_THORIUM_ORE.get(), ModBlocks.RAW_THORIUM_BLOCK.get(), ModBlocks.THORIUM_BLOCK.get())
                .add(ModBlocks.TIN_ORE.get(), ModBlocks.DEEPSLATE_TIN_ORE.get(), ModBlocks.NETHER_TIN_ORE.get(), ModBlocks.END_TIN_ORE.get(), ModBlocks.RAW_TIN_BLOCK.get(), ModBlocks.TIN_BLOCK.get())
                .add(ModBlocks.TITANIUM_ORE.get(), ModBlocks.DEEPSLATE_TITANIUM_ORE.get(), ModBlocks.NETHER_TITANIUM_ORE.get(), ModBlocks.END_TITANIUM_ORE.get(), ModBlocks.RAW_TITANIUM_BLOCK.get(), ModBlocks.TITANIUM_BLOCK.get())
                .add(ModBlocks.TUNGSTEN_ORE.get(), ModBlocks.DEEPSLATE_TUNGSTEN_ORE.get(), ModBlocks.NETHER_TUNGSTEN_ORE.get(), ModBlocks.END_TUNGSTEN_ORE.get(), ModBlocks.RAW_TUNGSTEN_BLOCK.get(), ModBlocks.TUNGSTEN_BLOCK.get())
                .add(ModBlocks.URANIUM_ORE.get(), ModBlocks.DEEPSLATE_URANIUM_ORE.get(), ModBlocks.NETHER_URANIUM_ORE.get(), ModBlocks.END_URANIUM_ORE.get(), ModBlocks.RAW_URANIUM_BLOCK.get(), ModBlocks.URANIUM_BLOCK.get())
                .add(ModBlocks.ZINC_ORE.get(), ModBlocks.DEEPSLATE_ZINC_ORE.get(), ModBlocks.NETHER_ZINC_ORE.get(), ModBlocks.END_ZINC_ORE.get(), ModBlocks.RAW_ZINC_BLOCK.get(), ModBlocks.ZINC_BLOCK.get())
                .add(ModBlocks.ZIRCONIUM_ORE.get(), ModBlocks.DEEPSLATE_ZIRCONIUM_ORE.get(), ModBlocks.NETHER_ZIRCONIUM_ORE.get(), ModBlocks.END_ZIRCONIUM_ORE.get(), ModBlocks.RAW_ZIRCONIUM_BLOCK.get(), ModBlocks.ZIRCONIUM_BLOCK.get());

        tag(BlockTags.NEEDS_STONE_TOOL)
                .add(ModBlocks.ALUMINUM_ORE.get(), ModBlocks.DEEPSLATE_ALUMINUM_ORE.get(), ModBlocks.NETHER_ALUMINUM_ORE.get(), ModBlocks.END_ALUMINUM_ORE.get(), ModBlocks.RAW_ALUMINUM_BLOCK.get(), ModBlocks.ALUMINUM_BLOCK.get())
                .add(ModBlocks.ANTIMONY_ORE.get(), ModBlocks.DEEPSLATE_ANTIMONY_ORE.get(), ModBlocks.NETHER_ANTIMONY_ORE.get(), ModBlocks.END_ANTIMONY_ORE.get(), ModBlocks.RAW_ANTIMONY_BLOCK.get(), ModBlocks.ANTIMONY_BLOCK.get())
                .add(ModBlocks.BISMUTH_ORE.get(), ModBlocks.DEEPSLATE_BISMUTH_ORE.get(), ModBlocks.NETHER_BISMUTH_ORE.get(), ModBlocks.END_BISMUTH_ORE.get(), ModBlocks.RAW_BISMUTH_BLOCK.get(), ModBlocks.BISMUTH_BLOCK.get())
                .add(ModBlocks.LITHIUM_ORE.get(), ModBlocks.DEEPSLATE_LITHIUM_ORE.get(), ModBlocks.NETHER_LITHIUM_ORE.get(), ModBlocks.END_LITHIUM_ORE.get(), ModBlocks.RAW_LITHIUM_BLOCK.get(), ModBlocks.LITHIUM_BLOCK.get())
                .add(ModBlocks.MAGNESIUM_ORE.get(), ModBlocks.DEEPSLATE_MAGNESIUM_ORE.get(), ModBlocks.NETHER_MAGNESIUM_ORE.get(), ModBlocks.END_MAGNESIUM_ORE.get(), ModBlocks.RAW_MAGNESIUM_BLOCK.get(), ModBlocks.MAGNESIUM_BLOCK.get())
                .add(ModBlocks.RHODIUM_ORE.get(), ModBlocks.DEEPSLATE_RHODIUM_ORE.get(), ModBlocks.NETHER_RHODIUM_ORE.get(), ModBlocks.END_RHODIUM_ORE.get(), ModBlocks.RAW_RHODIUM_BLOCK.get(), ModBlocks.RHODIUM_BLOCK.get())
                .add(ModBlocks.TANTALUM_ORE.get(), ModBlocks.DEEPSLATE_TANTALUM_ORE.get(), ModBlocks.NETHER_TANTALUM_ORE.get(), ModBlocks.END_TANTALUM_ORE.get(), ModBlocks.RAW_TANTALUM_BLOCK.get(), ModBlocks.TANTALUM_BLOCK.get())
                .add(ModBlocks.TIN_ORE.get(), ModBlocks.DEEPSLATE_TIN_ORE.get(), ModBlocks.NETHER_TIN_ORE.get(), ModBlocks.END_TIN_ORE.get(), ModBlocks.RAW_TIN_BLOCK.get(), ModBlocks.TIN_BLOCK.get())
                .add(ModBlocks.ZINC_ORE.get(), ModBlocks.DEEPSLATE_ZINC_ORE.get(), ModBlocks.NETHER_ZINC_ORE.get(), ModBlocks.END_ZINC_ORE.get(), ModBlocks.RAW_ZINC_BLOCK.get(), ModBlocks.ZINC_BLOCK.get());

        tag(BlockTags.NEEDS_IRON_TOOL)
                .add(ModBlocks.CHROMIUM_ORE.get(), ModBlocks.DEEPSLATE_CHROMIUM_ORE.get(), ModBlocks.NETHER_CHROMIUM_ORE.get(), ModBlocks.END_CHROMIUM_ORE.get(), ModBlocks.RAW_CHROMIUM_BLOCK.get(), ModBlocks.CHROMIUM_BLOCK.get())
                .add(ModBlocks.INDIUM_ORE.get(), ModBlocks.DEEPSLATE_INDIUM_ORE.get(), ModBlocks.NETHER_INDIUM_ORE.get(), ModBlocks.END_INDIUM_ORE.get(), ModBlocks.RAW_INDIUM_BLOCK.get(), ModBlocks.INDIUM_BLOCK.get())
                .add(ModBlocks.LEAD_ORE.get(), ModBlocks.DEEPSLATE_LEAD_ORE.get(), ModBlocks.NETHER_LEAD_ORE.get(), ModBlocks.END_LEAD_ORE.get(), ModBlocks.RAW_LEAD_BLOCK.get(), ModBlocks.LEAD_BLOCK.get())
                .add(ModBlocks.MANGANESE_ORE.get(), ModBlocks.DEEPSLATE_MANGANESE_ORE.get(), ModBlocks.NETHER_MANGANESE_ORE.get(), ModBlocks.END_MANGANESE_ORE.get(), ModBlocks.RAW_MANGANESE_BLOCK.get(), ModBlocks.MANGANESE_BLOCK.get())
                .add(ModBlocks.NICKEL_ORE.get(), ModBlocks.DEEPSLATE_NICKEL_ORE.get(), ModBlocks.NETHER_NICKEL_ORE.get(), ModBlocks.END_NICKEL_ORE.get(), ModBlocks.RAW_NICKEL_BLOCK.get(), ModBlocks.NICKEL_BLOCK.get())
                .add(ModBlocks.OSMIUM_ORE.get(), ModBlocks.DEEPSLATE_OSMIUM_ORE.get(), ModBlocks.NETHER_OSMIUM_ORE.get(), ModBlocks.END_OSMIUM_ORE.get(), ModBlocks.RAW_OSMIUM_BLOCK.get(), ModBlocks.OSMIUM_BLOCK.get())
                .add(ModBlocks.SILVER_ORE.get(), ModBlocks.DEEPSLATE_SILVER_ORE.get(), ModBlocks.NETHER_SILVER_ORE.get(), ModBlocks.END_SILVER_ORE.get(), ModBlocks.RAW_SILVER_BLOCK.get(), ModBlocks.SILVER_BLOCK.get())
                .add(ModBlocks.THORIUM_ORE.get(), ModBlocks.DEEPSLATE_THORIUM_ORE.get(), ModBlocks.NETHER_THORIUM_ORE.get(), ModBlocks.END_THORIUM_ORE.get(), ModBlocks.RAW_THORIUM_BLOCK.get(), ModBlocks.THORIUM_BLOCK.get())
                .add(ModBlocks.ZIRCONIUM_ORE.get(), ModBlocks.DEEPSLATE_ZIRCONIUM_ORE.get(), ModBlocks.NETHER_ZIRCONIUM_ORE.get(), ModBlocks.END_ZIRCONIUM_ORE.get(), ModBlocks.RAW_ZIRCONIUM_BLOCK.get(), ModBlocks.ZIRCONIUM_BLOCK.get());

        tag(BlockTags.NEEDS_DIAMOND_TOOL)
                .add(ModBlocks.ACTINIUM_ORE.get(), ModBlocks.DEEPSLATE_ACTINIUM_ORE.get(), ModBlocks.NETHER_ACTINIUM_ORE.get(), ModBlocks.END_ACTINIUM_ORE.get(), ModBlocks.RAW_ACTINIUM_BLOCK.get(), ModBlocks.ACTINIUM_BLOCK.get())
                .add(ModBlocks.COBALT_ORE.get(), ModBlocks.DEEPSLATE_COBALT_ORE.get(), ModBlocks.NETHER_COBALT_ORE.get(), ModBlocks.END_COBALT_ORE.get(), ModBlocks.RAW_COBALT_BLOCK.get(), ModBlocks.COBALT_BLOCK.get())
                .add(ModBlocks.IRIDIUM_ORE.get(), ModBlocks.DEEPSLATE_IRIDIUM_ORE.get(), ModBlocks.NETHER_IRIDIUM_ORE.get(), ModBlocks.END_IRIDIUM_ORE.get(), ModBlocks.RAW_IRIDIUM_BLOCK.get(), ModBlocks.IRIDIUM_BLOCK.get())
                .add(ModBlocks.PLATINUM_ORE.get(), ModBlocks.DEEPSLATE_PLATINUM_ORE.get(), ModBlocks.NETHER_PLATINUM_ORE.get(), ModBlocks.END_PLATINUM_ORE.get(), ModBlocks.RAW_PLATINUM_BLOCK.get(), ModBlocks.PLATINUM_BLOCK.get())
                .add(ModBlocks.PLUTONIUM_BLOCK.get())
                .add(ModBlocks.POLONIUM_BLOCK.get())
                .add(ModBlocks.PROMETHIUM_ORE.get(), ModBlocks.DEEPSLATE_PROMETHIUM_ORE.get(), ModBlocks.NETHER_PROMETHIUM_ORE.get(), ModBlocks.END_PROMETHIUM_ORE.get(), ModBlocks.RAW_PROMETHIUM_BLOCK.get(), ModBlocks.PROMETHIUM_BLOCK.get())
                .add(ModBlocks.RADIUM_ORE.get(), ModBlocks.DEEPSLATE_RADIUM_ORE.get(), ModBlocks.NETHER_RADIUM_ORE.get(), ModBlocks.END_RADIUM_ORE.get(), ModBlocks.RAW_RADIUM_BLOCK.get(), ModBlocks.RADIUM_BLOCK.get())
                .add(ModBlocks.RHODIUM_ORE.get(), ModBlocks.DEEPSLATE_RHODIUM_ORE.get(), ModBlocks.NETHER_RHODIUM_ORE.get(), ModBlocks.END_RHODIUM_ORE.get(), ModBlocks.RAW_RHODIUM_BLOCK.get(), ModBlocks.RHODIUM_BLOCK.get())
                .add(ModBlocks.TANTALUM_ORE.get(), ModBlocks.DEEPSLATE_TANTALUM_ORE.get(), ModBlocks.NETHER_TANTALUM_ORE.get(), ModBlocks.END_TANTALUM_ORE.get(), ModBlocks.RAW_TANTALUM_BLOCK.get(), ModBlocks.TANTALUM_BLOCK.get())
                .add(ModBlocks.TITANIUM_ORE.get(), ModBlocks.DEEPSLATE_TITANIUM_ORE.get(), ModBlocks.NETHER_TITANIUM_ORE.get(), ModBlocks.END_TITANIUM_ORE.get(), ModBlocks.RAW_TITANIUM_BLOCK.get(), ModBlocks.TITANIUM_BLOCK.get())
                .add(ModBlocks.TUNGSTEN_ORE.get(), ModBlocks.DEEPSLATE_TUNGSTEN_ORE.get(), ModBlocks.NETHER_TUNGSTEN_ORE.get(), ModBlocks.END_TUNGSTEN_ORE.get(), ModBlocks.RAW_TUNGSTEN_BLOCK.get(), ModBlocks.TUNGSTEN_BLOCK.get())
                .add(ModBlocks.URANIUM_ORE.get(), ModBlocks.DEEPSLATE_URANIUM_ORE.get(), ModBlocks.NETHER_URANIUM_ORE.get(), ModBlocks.END_URANIUM_ORE.get(), ModBlocks.RAW_URANIUM_BLOCK.get(), ModBlocks.URANIUM_BLOCK.get());

        addGemTags();
        addMysticalMetalTags();
        addAlloyTags();
    }

    private void addGemTags() {
        for (GemMaterials.Gem gem : GemMaterials.ALL) {
            ModBlocks.GemBlocks gemBlocks = ModBlocks.GEMS.get(gem.id());
            List<Block> materialBlocks = new ArrayList<>();

            if (gem.oreBearing()) {
                Block ore = gemBlocks.ores().get("ore").get();
                Block deepslateOre = gemBlocks.ores().get("deepslate_ore").get();
                Block netherOre = gemBlocks.ores().get("nether_ore").get();
                Block endOre = gemBlocks.ores().get("end_ore").get();
                tag(cTag("ores/" + gem.id())).add(ore, netherOre, endOre);
                tag(cTag("ores/deepslate_" + gem.id())).add(deepslateOre);
                materialBlocks.addAll(List.of(ore, deepslateOre, netherOre, endOre));
            }

            Block storage = gemBlocks.storage().get();
            tag(cTag("storage_blocks/" + gem.id())).add(storage);
            materialBlocks.add(storage);
            tag(BlockTags.MINEABLE_WITH_PICKAXE).add(materialBlocks.toArray(Block[]::new));

            TagKey<Block> harvestTag = switch (gem.harvestLevel()) {
                case WOOD -> null;
                case STONE -> BlockTags.NEEDS_STONE_TOOL;
                case IRON -> BlockTags.NEEDS_IRON_TOOL;
                case DIAMOND, NETHERITE -> BlockTags.NEEDS_DIAMOND_TOOL;
            };
            if (harvestTag != null) {
                tag(harvestTag).add(materialBlocks.toArray(Block[]::new));
            }
        }
    }

    private void addMysticalMetalTags() {
        for (MysticalMetals.Metal metal : MysticalMetals.ALL) {
            ModBlocks.MysticalMetalBlocks metalBlocks = ModBlocks.MYSTICAL_METALS.get(metal.id());
            List<Block> materialBlocks = new ArrayList<>();

            if (metal.oreBearing()) {
                Block ore = metalBlocks.ores().get("ore").get();
                Block deepslateOre = metalBlocks.ores().get("deepslate_ore").get();
                Block netherOre = metalBlocks.ores().get("nether_ore").get();
                Block endOre = metalBlocks.ores().get("end_ore").get();
                tag(cTag("ores/" + metal.id())).add(ore, netherOre, endOre);
                tag(cTag("ores/deepslate_" + metal.id())).add(deepslateOre);
                tag(cTag("storage_blocks/raw_" + metal.id())).add(metalBlocks.rawStorage().orElseThrow().get());
                materialBlocks.addAll(List.of(ore, deepslateOre, netherOre, endOre, metalBlocks.rawStorage().orElseThrow().get()));
            }

            Block storage = metalBlocks.storage().get();
            tag(cTag("storage_blocks/" + metal.id())).add(storage);
            materialBlocks.add(storage);
            tag(BlockTags.MINEABLE_WITH_PICKAXE).add(materialBlocks.toArray(Block[]::new));

            TagKey<Block> harvestTag = switch (metal.harvestLevel()) {
                case DIAMOND, NETHERITE -> BlockTags.NEEDS_DIAMOND_TOOL;
                case CUSTOM -> null;
            };
            if (harvestTag != null) {
                tag(harvestTag).add(materialBlocks.toArray(Block[]::new));
            }
        }
    }

    private void addAlloyTags() {
        for (AlloyMaterials.Alloy alloy : AlloyMaterials.ALL) {
            Block storage = ModBlocks.ALLOYS.get(alloy.id()).get();
            tag(cTag("storage_blocks/" + alloy.id())).add(storage);
            tag(BlockTags.MINEABLE_WITH_PICKAXE).add(storage);

            TagKey<Block> harvestTag = switch (alloy.harvestLevel()) {
                case STONE -> BlockTags.NEEDS_STONE_TOOL;
                case IRON -> BlockTags.NEEDS_IRON_TOOL;
                case DIAMOND, NETHERITE -> BlockTags.NEEDS_DIAMOND_TOOL;
            };
            tag(harvestTag).add(storage);
        }
    }

    private static TagKey<Block> cTag(String path) {
        return TagKey.create(Registries.BLOCK, ResourceLocation.fromNamespaceAndPath("c", path));
    }
}