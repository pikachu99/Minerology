package com.theredinventor.minerology.datagen;

import com.theredinventor.minerology.Minerology;
import com.theredinventor.minerology.registry.AlloyMaterials;
import com.theredinventor.minerology.registry.ComponentMaterials;
import com.theredinventor.minerology.registry.GemMaterials;
import com.theredinventor.minerology.registry.MysticalMetals;
import com.theredinventor.minerology.registry.MetalMaterials;
import com.theredinventor.minerology.registry.ModBlocks;
import com.theredinventor.minerology.registry.ModItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends RecipeProvider {
    public ModRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    protected void buildRecipes(RecipeOutput output) {
        for (MetalMaterials.Metal metal : MetalMaterials.ALL) {
            ModItems.MetalItems metalItems = ModItems.METALS.get(metal.id());
            ModBlocks.MetalBlocks metalBlocks = ModBlocks.METALS.get(metal.id());
            ItemLike ingot = metalItems.ingot().get();
            TagKey<Item> ingotTag = cTag("ingots/" + metal.id());
            if (metal.oreBearing()) {
                registerMetalRecipes(output, metal, metalItems, metalBlocks, ingotTag);
            } else {
                storageBlockRecipes(output, ingotTag, ingot, metalBlocks.storage().get(),
                        RecipeCategory.BUILDING_BLOCKS, RecipeCategory.MISC, metal.id() + "_ingot");
            }
        }

        for (GemMaterials.Gem gem : GemMaterials.ALL) {
            ItemLike gemItem = ModItems.GEMS.get(gem.id()).get();
            ModBlocks.GemBlocks gemBlocks = ModBlocks.GEMS.get(gem.id());
            if (gem.oreBearing()) {
                for (var ore : gemBlocks.ores().values()) {
                    registerOreCooking(output, ore.get(), gemItem, 0.7F, 200, 100, gem.id());
                }
            }
            storageBlockRecipes(output, cGemTag(gem.id()), gemItem, gemBlocks.storage().get(),
                    RecipeCategory.BUILDING_BLOCKS, RecipeCategory.MISC, gem.id());
        }

        for (MysticalMetals.Metal metal : MysticalMetals.ALL) {
            ModBlocks.MysticalMetalBlocks metalBlocks = ModBlocks.MYSTICAL_METALS.get(metal.id());
            ModItems.MysticalMetalItems metalItems = ModItems.MYSTICAL_METALS.get(metal.id());
            ItemLike ingot = metalItems.ingot().get();

            if (metal.oreBearing()) {
                ItemLike raw = metalItems.raw().orElseThrow().get();
                registerOreCooking(output, raw, ingot, 0.7F, 200, 100, metal.id() + "_ingot");
                for (var ore : metalBlocks.ores().values()) {
                    registerOreCooking(output, ore.get(), ingot, 0.7F, 200, 100, metal.id() + "_ingot");
                }
                storageBlockRecipes(output, cTag("ingots/" + metal.id()), ingot, metalBlocks.storage().get(),
                        RecipeCategory.BUILDING_BLOCKS, RecipeCategory.MISC, metal.id() + "_ingot");
                storageBlockRecipes(output, cTag("raw_materials/" + metal.id()), raw,
                        metalBlocks.rawStorage().orElseThrow().get(),
                        RecipeCategory.BUILDING_BLOCKS, RecipeCategory.MISC, "raw_" + metal.id());
            } else {
                storageBlockRecipes(output, cTag("ingots/" + metal.id()), ingot, metalBlocks.storage().get(),
                        RecipeCategory.BUILDING_BLOCKS, RecipeCategory.MISC, metal.id() + "_ingot");
            }
        }

        for (AlloyMaterials.Alloy alloy : AlloyMaterials.ALL) {
            ItemLike ingot = ModItems.ALLOYS.get(alloy.id()).get();
            ShapelessRecipeBuilder alloying = ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ingot);
            for (AlloyMaterials.IngredientSpec ingredient : alloy.ingredients()) {
                if (ingredient.tag() != null) {
                    alloying.requires(Ingredient.of(ingredient.tag()), ingredient.count());
                } else {
                    alloying.requires(ingredient.item(), ingredient.count());
                }
            }

            AlloyMaterials.IngredientSpec unlockIngredient = alloy.ingredients().get(0);
            if (unlockIngredient.tag() != null) {
                alloying.unlockedBy("has_" + alloy.id() + "_ingredient", has(unlockIngredient.tag()));
            } else {
                alloying.unlockedBy("has_" + alloy.id() + "_ingredient", has(unlockIngredient.item()));
            }
            alloying.save(output, Minerology.MODID + ":" + alloy.id() + "_from_alloying");

            storageBlockRecipes(output, cTag("ingots/" + alloy.id()), ingot,
                    ModBlocks.ALLOYS.get(alloy.id()).get(),
                    RecipeCategory.BUILDING_BLOCKS, RecipeCategory.MISC, alloy.id() + "_ingot");
        }

        for (ComponentMaterials.ComponentItem component : ComponentMaterials.ALL) {
            ItemLike item = ModItems.COMPONENTS.get(component.id()).get();
            Optional<ItemLike> ingot = findMaterialIngot(component.material());
            if (component.component() == ComponentMaterials.Component.NUGGET) {
                ItemLike materialIngot = ingot.orElseThrow(() ->
                        new IllegalStateException("No matching ingot registered for " + component.id()));
                registerNuggetRecipes(output, component.material(), item, materialIngot);
            } else if (component.component() == ComponentMaterials.Component.DUST && ingot.isPresent()) {
                registerOreCooking(output, item, ingot.get(), 0.7F, 200, 100,
                        component.material() + "_ingot");
            }
        }
    }

    private static TagKey<Item> cGemTag(String gemId) {
        return TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "gems/" + gemId));
    }

    private static TagKey<Item> cTag(String path) {
        return TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", path));
    }

    private static Optional<ItemLike> findMaterialIngot(String material) {
        ResourceLocation modIngot = ResourceLocation.fromNamespaceAndPath(
                Minerology.MODID,
                material + "_ingot"
        );
        Optional<ItemLike> registeredIngot = BuiltInRegistries.ITEM.getOptional(modIngot)
                .map(item -> (ItemLike) item);
        if (registeredIngot.isPresent()) {
            return registeredIngot;
        }

        ResourceLocation vanillaIngot = ResourceLocation.fromNamespaceAndPath(
                "minecraft",
                material + "_ingot"
        );
        return BuiltInRegistries.ITEM.getOptional(vanillaIngot).map(item -> (ItemLike) item);
    }

    private static void registerNuggetRecipes(
            RecipeOutput output,
            String material,
            ItemLike nugget,
            ItemLike ingot
    ) {
        TagKey<Item> nuggetTag = cTag("nuggets/" + material);
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ingot)
                .pattern("###")
                .pattern("###")
                .pattern("###")
                .define('#', nuggetTag)
                .unlockedBy("has_nugget", has(nuggetTag))
                .save(output, Minerology.MODID + ":" + material + "_ingot_from_nuggets");

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, nugget, 9)
                .requires(ingot)
                .unlockedBy("has_ingot", has(ingot))
                .save(output, Minerology.MODID + ":" + material + "_nuggets_from_ingot");
    }

    private static void registerMetalRecipes(
            RecipeOutput output,
            MetalMaterials.Metal metal,
            ModItems.MetalItems metalItems,
            ModBlocks.MetalBlocks metalBlocks,
            TagKey<Item> ingotTag
    ) {
        ItemLike raw = metalItems.raw().orElseThrow().get();
        ItemLike ingot = metalItems.ingot().get();
        registerOreCooking(output, raw, ingot, metal.cookingExperience(), metal.smeltingTime(), metal.blastingTime(), metal.id() + "_ingot");
        for (var ore : metalBlocks.ores().values()) {
            registerOreCooking(output, ore.get(), ingot, metal.cookingExperience(), metal.smeltingTime(), metal.blastingTime(), metal.id() + "_ingot");
        }
        storageBlockRecipes(output, ingotTag, ingot, metalBlocks.storage().get(),
                RecipeCategory.BUILDING_BLOCKS, RecipeCategory.MISC, metal.id() + "_ingot");
        storageBlockRecipes(output, cTag("raw_materials/" + metal.id()), raw,
                metalBlocks.rawStorage().orElseThrow().get(),
                RecipeCategory.BUILDING_BLOCKS, RecipeCategory.MISC, "raw_" + metal.id());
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
