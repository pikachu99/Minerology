package com.theredinventor.minerology.datagen;

import com.theredinventor.minerology.Minerology;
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

    public static final TagKey<Item> C_INGOTS_TIN = cTag("ingots/tin");
    public static final TagKey<Item> C_NUGGET_TIN = cTag("nuggets/tin");
    public static final TagKey<Item> C_ORES_TIN = cTag("ores/tin");
    public static final TagKey<Item> C_ORES_DEEPSLATE_TIN = cTag("ores/deepslate_tin");
    public static final TagKey<Item> C_RAW_MATERIALS_TIN = cTag("raw_materials/tin");
    public static final TagKey<Item> C_BLOCK_RAW_TIN = cTag("storage_blocks/raw_tin");
    public static final TagKey<Item> C_BLOCK_TIN = cTag("storage_blocks/tin");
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
        copy(ModBlockTagsProvider.C_ORES_TIN, C_ORES_TIN);
        copy(ModBlockTagsProvider.C_ORES_DEEPSLATE_TIN, C_ORES_DEEPSLATE_TIN);
        copy(ModBlockTagsProvider.C_BLOCK_RAW_TIN, C_BLOCK_RAW_TIN);
        copy(ModBlockTagsProvider.C_BLOCK_TIN, C_BLOCK_TIN);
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

        tag(C_INGOTS_TIN).add(ModItems.TIN_INGOT.get());
        tag(C_NUGGET_TIN).add(ModItems.TIN_NUGGET.get());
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

        tag(ItemTags.TRIM_MATERIALS);
    }

    private static TagKey<Item> cTag(String path) {
        return TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", path));
    }
}
