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
            ModBlocks.DEEPSLATE_TIN_ORE.get()
    );
    public ModRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    protected void buildRecipes(RecipeOutput output) {
        // Smelting & blasting
        registerOreCooking(output, ModItems.RAW_TIN.get(), ModItems.TIN_INGOT.get(), 0.7F, 200, 100, "tin_ingot");
        registerOreCooking(output, ModBlocks.TIN_ORE.get(), ModItems.TIN_INGOT.get(), 0.7F, 200, 100, "tin_ingot");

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
