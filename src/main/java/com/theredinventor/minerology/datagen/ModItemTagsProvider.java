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

        tag(C_INGOTS_TIN).add(ModItems.TIN_INGOT.get());
        tag(C_NUGGET_TIN).add(ModItems.TIN_NUGGET.get());

        tag(ItemTags.TRIM_MATERIALS);
    }

    private static TagKey<Item> cTag(String path) {
        return TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", path));
    }
}
