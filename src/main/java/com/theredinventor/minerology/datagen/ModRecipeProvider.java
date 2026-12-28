package com.theredinventor.minerology.datagen;

import com.theredinventor.minerology.Minerology;
import com.theredinventor.minerology.registry.ModBlocks;
import com.theredinventor.minerology.registry.ModItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends RecipeProvider {
    private static final List<ItemLike> TIN_SMELTABLES = List.of(
            ModBlocks.TIN_ORE.get(),
            ModBlocks.DEEPSLATE_TIN_ORE.get(),
            ModBlocks.NETHER_TIN_ORE.get(),
            ModBlocks.END_TIN_ORE.get()
    );
    public ModRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    protected void buildRecipes(RecipeOutput output) {
        // Smelting & blasting
        registerOreCooking(output, ModItems.RAW_TIN.get(), ModItems.TIN_INGOT.get(), 0.7F, 200, 100, "tin_ingot");
        registerOreCooking(output, ModBlocks.TIN_ORE.get(), ModItems.TIN_INGOT.get(), 0.7F, 200, 100, "tin_ingot");
        registerOreCooking(output, ModBlocks.DEEPSLATE_TIN_ORE.get(), ModItems.TIN_INGOT.get(), 0.7F, 200, 100, "tin_ingot");
        registerOreCooking(output, ModBlocks.NETHER_TIN_ORE.get(), ModItems.TIN_INGOT.get(), 0.7F, 200, 100, "tin_ingot");
        registerOreCooking(output, ModBlocks.END_TIN_ORE.get(), ModItems.TIN_INGOT.get(), 0.7F, 200, 100, "tin_ingot");

        // 3x3 packing & unpacking
        storageBlockRecipes(
                output,
                ModItemTagsProvider.C_INGOTS_TIN,
                ModItems.TIN_INGOT.get(),
                ModBlocks.TIN_BLOCK.get(),
                RecipeCategory.BUILDING_BLOCKS,
                RecipeCategory.MISC,
                "tin_ingot"
        );
        storageBlockRecipes(
                output,
                ModItemTagsProvider.C_RAW_MATERIALS_TIN,
                ModItems.RAW_TIN.get(),
                ModBlocks.RAW_TIN_BLOCK.get(),
                RecipeCategory.BUILDING_BLOCKS,
                RecipeCategory.MISC,
                "raw_tin"
        );

        registerMaterialRecipes(output, "actinium", ModItems.RAW_ACTINIUM.get(), ModItems.ACTINIUM_INGOT.get(),
                List.of(ModBlocks.ACTINIUM_ORE.get(), ModBlocks.DEEPSLATE_ACTINIUM_ORE.get(), ModBlocks.NETHER_ACTINIUM_ORE.get(), ModBlocks.END_ACTINIUM_ORE.get()),
                ModItemTagsProvider.C_INGOTS_ACTINIUM, ModBlocks.ACTINIUM_BLOCK.get(),
                ModItemTagsProvider.C_RAW_MATERIALS_ACTINIUM, ModBlocks.RAW_ACTINIUM_BLOCK.get());
        registerMaterialRecipes(output, "aluminum", ModItems.RAW_ALUMINUM.get(), ModItems.ALUMINUM_INGOT.get(),
                List.of(ModBlocks.ALUMINUM_ORE.get(), ModBlocks.DEEPSLATE_ALUMINUM_ORE.get(), ModBlocks.NETHER_ALUMINUM_ORE.get(), ModBlocks.END_ALUMINUM_ORE.get()),
                ModItemTagsProvider.C_INGOTS_ALUMINUM, ModBlocks.ALUMINUM_BLOCK.get(),
                ModItemTagsProvider.C_RAW_MATERIALS_ALUMINUM, ModBlocks.RAW_ALUMINUM_BLOCK.get());
        registerMaterialRecipes(output, "antimony", ModItems.RAW_ANTIMONY.get(), ModItems.ANTIMONY_INGOT.get(),
                List.of(ModBlocks.ANTIMONY_ORE.get(), ModBlocks.DEEPSLATE_ANTIMONY_ORE.get(), ModBlocks.NETHER_ANTIMONY_ORE.get(), ModBlocks.END_ANTIMONY_ORE.get()),
                ModItemTagsProvider.C_INGOTS_ANTIMONY, ModBlocks.ANTIMONY_BLOCK.get(),
                ModItemTagsProvider.C_RAW_MATERIALS_ANTIMONY, ModBlocks.RAW_ANTIMONY_BLOCK.get());
        registerMaterialRecipes(output, "bismuth", ModItems.RAW_BISMUTH.get(), ModItems.BISMUTH_INGOT.get(),
                List.of(ModBlocks.BISMUTH_ORE.get(), ModBlocks.DEEPSLATE_BISMUTH_ORE.get(), ModBlocks.NETHER_BISMUTH_ORE.get(), ModBlocks.END_BISMUTH_ORE.get()),
                ModItemTagsProvider.C_INGOTS_BISMUTH, ModBlocks.BISMUTH_BLOCK.get(),
                ModItemTagsProvider.C_RAW_MATERIALS_BISMUTH, ModBlocks.RAW_BISMUTH_BLOCK.get());
        registerMaterialRecipes(output, "chromium", ModItems.RAW_CHROMIUM.get(), ModItems.CHROMIUM_INGOT.get(),
                List.of(ModBlocks.CHROMIUM_ORE.get(), ModBlocks.DEEPSLATE_CHROMIUM_ORE.get(), ModBlocks.NETHER_CHROMIUM_ORE.get(), ModBlocks.END_CHROMIUM_ORE.get()),
                ModItemTagsProvider.C_INGOTS_CHROMIUM, ModBlocks.CHROMIUM_BLOCK.get(),
                ModItemTagsProvider.C_RAW_MATERIALS_CHROMIUM, ModBlocks.RAW_CHROMIUM_BLOCK.get());
    }

    private static void registerMaterialRecipes(
            RecipeOutput output,
            String name,
            ItemLike rawMaterial,
            ItemLike ingot,
            List<ItemLike> ores,
            TagKey<Item> ingotTag,
            ItemLike ingotBlock,
            TagKey<Item> rawMaterialTag,
            ItemLike rawMaterialBlock
    ) {
        registerOreCooking(output, rawMaterial, ingot, 0.7F, 200, 100, name + "_ingot");
        for (ItemLike ore : ores) {
            registerOreCooking(output, ore, ingot, 0.7F, 200, 100, name + "_ingot");
        }
        storageBlockRecipes(output, ingotTag, ingot, ingotBlock, RecipeCategory.BUILDING_BLOCKS, RecipeCategory.MISC, name + "_ingot");
        storageBlockRecipes(output, rawMaterialTag, rawMaterial, rawMaterialBlock, RecipeCategory.BUILDING_BLOCKS, RecipeCategory.MISC, "raw_" + name);
    }

    private static void registerOreCooking(
            RecipeOutput output,
            ItemLike input,
            ItemLike result,
            float experience,
            int smeltingTime,
            int blastingTime,
            String group
    ) {
        String inputName = getItemName(input);
        String resultName = getItemName(result);

        SimpleCookingRecipeBuilder.smelting(Ingredient.of(input), RecipeCategory.MISC, result, experience, smeltingTime)
                .group(group)
                .unlockedBy(getHasName(input), has(input))
                .save(output, Minerology.MODID + ":" + resultName + "_from_smelting_" + inputName);

        SimpleCookingRecipeBuilder.blasting(Ingredient.of(input), RecipeCategory.MISC, result, experience, blastingTime)
                .group(group)
                .unlockedBy(getHasName(input), has(input))
                .save(output, Minerology.MODID + ":" + resultName + "_from_blasting_" + inputName);
    }

    private static void storageBlockRecipes(
            RecipeOutput output,
            TagKey<Item> ingredientTag,
            ItemLike unpackedItem,
            ItemLike storageBlock,
            RecipeCategory blockCategory,
            RecipeCategory itemCategory,
            String baseName
    ) {
        // 9x item -> 1x storage block
        ShapedRecipeBuilder.shaped(blockCategory, storageBlock)
                .pattern("###")
                .pattern("###")
                .pattern("###")
                .define('#', ingredientTag)
                .unlockedBy("has_" + baseName, has(ingredientTag))
                .save(output, Minerology.MODID + ":" + getItemName(storageBlock) + "_from_" + baseName);

        // 1x storage block -> 9x item
        ShapelessRecipeBuilder.shapeless(itemCategory, unpackedItem, 9)
                .requires(storageBlock)
                .unlockedBy("has_" + getItemName(storageBlock), has(storageBlock))
                .save(output, Minerology.MODID + ":" + baseName + "_from_" + getItemName(storageBlock));
    }
}
