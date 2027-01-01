package com.theredinventor.minerology.datagen;

import com.theredinventor.minerology.Minerology;
import com.theredinventor.minerology.registry.AlloyMaterials;
import com.theredinventor.minerology.registry.ComponentMaterials;
import com.theredinventor.minerology.registry.GemMaterials;
import com.theredinventor.minerology.registry.MysticalMetals;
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
        registerMaterialRecipes(output, "cobalt", ModItems.RAW_COBALT.get(), ModItems.COBALT_INGOT.get(),
                List.of(ModBlocks.COBALT_ORE.get(), ModBlocks.DEEPSLATE_COBALT_ORE.get(), ModBlocks.NETHER_COBALT_ORE.get(), ModBlocks.END_COBALT_ORE.get()),
                ModItemTagsProvider.C_INGOTS_COBALT, ModBlocks.COBALT_BLOCK.get(),
                ModItemTagsProvider.C_RAW_MATERIALS_COBALT, ModBlocks.RAW_COBALT_BLOCK.get());
        registerMaterialRecipes(output, "indium", ModItems.RAW_INDIUM.get(), ModItems.INDIUM_INGOT.get(),
                List.of(ModBlocks.INDIUM_ORE.get(), ModBlocks.DEEPSLATE_INDIUM_ORE.get(), ModBlocks.NETHER_INDIUM_ORE.get(), ModBlocks.END_INDIUM_ORE.get()),
                ModItemTagsProvider.C_INGOTS_INDIUM, ModBlocks.INDIUM_BLOCK.get(),
                ModItemTagsProvider.C_RAW_MATERIALS_INDIUM, ModBlocks.RAW_INDIUM_BLOCK.get());
        registerMaterialRecipes(output, "iridium", ModItems.RAW_IRIDIUM.get(), ModItems.IRIDIUM_INGOT.get(),
                List.of(ModBlocks.IRIDIUM_ORE.get(), ModBlocks.DEEPSLATE_IRIDIUM_ORE.get(), ModBlocks.NETHER_IRIDIUM_ORE.get(), ModBlocks.END_IRIDIUM_ORE.get()),
                ModItemTagsProvider.C_INGOTS_IRIDIUM, ModBlocks.IRIDIUM_BLOCK.get(),
                ModItemTagsProvider.C_RAW_MATERIALS_IRIDIUM, ModBlocks.RAW_IRIDIUM_BLOCK.get());
        registerMaterialRecipes(output, "lead", ModItems.RAW_LEAD.get(), ModItems.LEAD_INGOT.get(),
                List.of(ModBlocks.LEAD_ORE.get(), ModBlocks.DEEPSLATE_LEAD_ORE.get(), ModBlocks.NETHER_LEAD_ORE.get(), ModBlocks.END_LEAD_ORE.get()),
                ModItemTagsProvider.C_INGOTS_LEAD, ModBlocks.LEAD_BLOCK.get(),
                ModItemTagsProvider.C_RAW_MATERIALS_LEAD, ModBlocks.RAW_LEAD_BLOCK.get());
        registerMaterialRecipes(output, "lithium", ModItems.RAW_LITHIUM.get(), ModItems.LITHIUM_INGOT.get(),
                List.of(ModBlocks.LITHIUM_ORE.get(), ModBlocks.DEEPSLATE_LITHIUM_ORE.get(), ModBlocks.NETHER_LITHIUM_ORE.get(), ModBlocks.END_LITHIUM_ORE.get()),
                ModItemTagsProvider.C_INGOTS_LITHIUM, ModBlocks.LITHIUM_BLOCK.get(),
                ModItemTagsProvider.C_RAW_MATERIALS_LITHIUM, ModBlocks.RAW_LITHIUM_BLOCK.get());
        registerMaterialRecipes(output, "magnesium", ModItems.RAW_MAGNESIUM.get(), ModItems.MAGNESIUM_INGOT.get(),
                List.of(ModBlocks.MAGNESIUM_ORE.get(), ModBlocks.DEEPSLATE_MAGNESIUM_ORE.get(), ModBlocks.NETHER_MAGNESIUM_ORE.get(), ModBlocks.END_MAGNESIUM_ORE.get()),
                ModItemTagsProvider.C_INGOTS_MAGNESIUM, ModBlocks.MAGNESIUM_BLOCK.get(),
                ModItemTagsProvider.C_RAW_MATERIALS_MAGNESIUM, ModBlocks.RAW_MAGNESIUM_BLOCK.get());
        registerMaterialRecipes(output, "manganese", ModItems.RAW_MANGANESE.get(), ModItems.MANGANESE_INGOT.get(),
                List.of(ModBlocks.MANGANESE_ORE.get(), ModBlocks.DEEPSLATE_MANGANESE_ORE.get(), ModBlocks.NETHER_MANGANESE_ORE.get(), ModBlocks.END_MANGANESE_ORE.get()),
                ModItemTagsProvider.C_INGOTS_MANGANESE, ModBlocks.MANGANESE_BLOCK.get(),
                ModItemTagsProvider.C_RAW_MATERIALS_MANGANESE, ModBlocks.RAW_MANGANESE_BLOCK.get());
        registerMaterialRecipes(output, "nickel", ModItems.RAW_NICKEL.get(), ModItems.NICKEL_INGOT.get(),
                List.of(ModBlocks.NICKEL_ORE.get(), ModBlocks.DEEPSLATE_NICKEL_ORE.get(), ModBlocks.NETHER_NICKEL_ORE.get(), ModBlocks.END_NICKEL_ORE.get()),
                ModItemTagsProvider.C_INGOTS_NICKEL, ModBlocks.NICKEL_BLOCK.get(),
                ModItemTagsProvider.C_RAW_MATERIALS_NICKEL, ModBlocks.RAW_NICKEL_BLOCK.get());
        registerMaterialRecipes(output, "osmium", ModItems.RAW_OSMIUM.get(), ModItems.OSMIUM_INGOT.get(),
                List.of(ModBlocks.OSMIUM_ORE.get(), ModBlocks.DEEPSLATE_OSMIUM_ORE.get(), ModBlocks.NETHER_OSMIUM_ORE.get(), ModBlocks.END_OSMIUM_ORE.get()),
                ModItemTagsProvider.C_INGOTS_OSMIUM, ModBlocks.OSMIUM_BLOCK.get(),
                ModItemTagsProvider.C_RAW_MATERIALS_OSMIUM, ModBlocks.RAW_OSMIUM_BLOCK.get());
        registerMaterialRecipes(output, "platinum", ModItems.RAW_PLATINUM.get(), ModItems.PLATINUM_INGOT.get(),
                List.of(ModBlocks.PLATINUM_ORE.get(), ModBlocks.DEEPSLATE_PLATINUM_ORE.get(), ModBlocks.NETHER_PLATINUM_ORE.get(), ModBlocks.END_PLATINUM_ORE.get()),
                ModItemTagsProvider.C_INGOTS_PLATINUM, ModBlocks.PLATINUM_BLOCK.get(),
                ModItemTagsProvider.C_RAW_MATERIALS_PLATINUM, ModBlocks.RAW_PLATINUM_BLOCK.get());
        storageBlockRecipes(output, ModItemTagsProvider.C_INGOTS_PLUTONIUM, ModItems.PLUTONIUM_INGOT.get(),
                ModBlocks.PLUTONIUM_BLOCK.get(), RecipeCategory.BUILDING_BLOCKS, RecipeCategory.MISC, "plutonium_ingot");
        storageBlockRecipes(output, ModItemTagsProvider.C_INGOTS_POLONIUM, ModItems.POLONIUM_INGOT.get(),
                ModBlocks.POLONIUM_BLOCK.get(), RecipeCategory.BUILDING_BLOCKS, RecipeCategory.MISC, "polonium_ingot");
        registerMaterialRecipes(output, "promethium", ModItems.RAW_PROMETHIUM.get(), ModItems.PROMETHIUM_INGOT.get(),
                List.of(ModBlocks.PROMETHIUM_ORE.get(), ModBlocks.DEEPSLATE_PROMETHIUM_ORE.get(), ModBlocks.NETHER_PROMETHIUM_ORE.get(), ModBlocks.END_PROMETHIUM_ORE.get()),
                ModItemTagsProvider.C_INGOTS_PROMETHIUM, ModBlocks.PROMETHIUM_BLOCK.get(),
                ModItemTagsProvider.C_RAW_MATERIALS_PROMETHIUM, ModBlocks.RAW_PROMETHIUM_BLOCK.get());
        registerMaterialRecipes(output, "radium", ModItems.RAW_RADIUM.get(), ModItems.RADIUM_INGOT.get(),
                List.of(ModBlocks.RADIUM_ORE.get(), ModBlocks.DEEPSLATE_RADIUM_ORE.get(), ModBlocks.NETHER_RADIUM_ORE.get(), ModBlocks.END_RADIUM_ORE.get()),
                ModItemTagsProvider.C_INGOTS_RADIUM, ModBlocks.RADIUM_BLOCK.get(),
                ModItemTagsProvider.C_RAW_MATERIALS_RADIUM, ModBlocks.RAW_RADIUM_BLOCK.get());
        registerMaterialRecipes(output, "rhodium", ModItems.RAW_RHODIUM.get(), ModItems.RHODIUM_INGOT.get(),
                List.of(ModBlocks.RHODIUM_ORE.get(), ModBlocks.DEEPSLATE_RHODIUM_ORE.get(), ModBlocks.NETHER_RHODIUM_ORE.get(), ModBlocks.END_RHODIUM_ORE.get()),
                ModItemTagsProvider.C_INGOTS_RHODIUM, ModBlocks.RHODIUM_BLOCK.get(),
                ModItemTagsProvider.C_RAW_MATERIALS_RHODIUM, ModBlocks.RAW_RHODIUM_BLOCK.get());
        registerMaterialRecipes(output, "silver", ModItems.RAW_SILVER.get(), ModItems.SILVER_INGOT.get(),
                List.of(ModBlocks.SILVER_ORE.get(), ModBlocks.DEEPSLATE_SILVER_ORE.get(), ModBlocks.NETHER_SILVER_ORE.get(), ModBlocks.END_SILVER_ORE.get()),
                ModItemTagsProvider.C_INGOTS_SILVER, ModBlocks.SILVER_BLOCK.get(),
                ModItemTagsProvider.C_RAW_MATERIALS_SILVER, ModBlocks.RAW_SILVER_BLOCK.get());
        registerMaterialRecipes(output, "tantalum", ModItems.RAW_TANTALUM.get(), ModItems.TANTALUM_INGOT.get(),
                List.of(ModBlocks.TANTALUM_ORE.get(), ModBlocks.DEEPSLATE_TANTALUM_ORE.get(), ModBlocks.NETHER_TANTALUM_ORE.get(), ModBlocks.END_TANTALUM_ORE.get()),
                ModItemTagsProvider.C_INGOTS_TANTALUM, ModBlocks.TANTALUM_BLOCK.get(),
                ModItemTagsProvider.C_RAW_MATERIALS_TANTALUM, ModBlocks.RAW_TANTALUM_BLOCK.get());
        registerMaterialRecipes(output, "thorium", ModItems.RAW_THORIUM.get(), ModItems.THORIUM_INGOT.get(),
                List.of(ModBlocks.THORIUM_ORE.get(), ModBlocks.DEEPSLATE_THORIUM_ORE.get(), ModBlocks.NETHER_THORIUM_ORE.get(), ModBlocks.END_THORIUM_ORE.get()),
                ModItemTagsProvider.C_INGOTS_THORIUM, ModBlocks.THORIUM_BLOCK.get(),
                ModItemTagsProvider.C_RAW_MATERIALS_THORIUM, ModBlocks.RAW_THORIUM_BLOCK.get());
        registerMaterialRecipes(output, "tin", ModItems.RAW_TIN.get(), ModItems.TIN_INGOT.get(),
                List.of(ModBlocks.TIN_ORE.get(), ModBlocks.DEEPSLATE_TIN_ORE.get(), ModBlocks.NETHER_TIN_ORE.get(), ModBlocks.END_TIN_ORE.get()),
                ModItemTagsProvider.C_INGOTS_TIN, ModBlocks.TIN_BLOCK.get(),
                ModItemTagsProvider.C_RAW_MATERIALS_TIN, ModBlocks.RAW_TIN_BLOCK.get());
        registerMaterialRecipes(output, "titanium", ModItems.RAW_TITANIUM.get(), ModItems.TITANIUM_INGOT.get(),
                List.of(ModBlocks.TITANIUM_ORE.get(), ModBlocks.DEEPSLATE_TITANIUM_ORE.get(), ModBlocks.NETHER_TITANIUM_ORE.get(), ModBlocks.END_TITANIUM_ORE.get()),
                ModItemTagsProvider.C_INGOTS_TITANIUM, ModBlocks.TITANIUM_BLOCK.get(),
                ModItemTagsProvider.C_RAW_MATERIALS_TITANIUM, ModBlocks.RAW_TITANIUM_BLOCK.get());
        registerMaterialRecipes(output, "tungsten", ModItems.RAW_TUNGSTEN.get(), ModItems.TUNGSTEN_INGOT.get(),
                List.of(ModBlocks.TUNGSTEN_ORE.get(), ModBlocks.DEEPSLATE_TUNGSTEN_ORE.get(), ModBlocks.NETHER_TUNGSTEN_ORE.get(), ModBlocks.END_TUNGSTEN_ORE.get()),
                ModItemTagsProvider.C_INGOTS_TUNGSTEN, ModBlocks.TUNGSTEN_BLOCK.get(),
                ModItemTagsProvider.C_RAW_MATERIALS_TUNGSTEN, ModBlocks.RAW_TUNGSTEN_BLOCK.get());
        registerMaterialRecipes(output, "uranium", ModItems.RAW_URANIUM.get(), ModItems.URANIUM_INGOT.get(),
                List.of(ModBlocks.URANIUM_ORE.get(), ModBlocks.DEEPSLATE_URANIUM_ORE.get(), ModBlocks.NETHER_URANIUM_ORE.get(), ModBlocks.END_URANIUM_ORE.get()),
                ModItemTagsProvider.C_INGOTS_URANIUM, ModBlocks.URANIUM_BLOCK.get(),
                ModItemTagsProvider.C_RAW_MATERIALS_URANIUM, ModBlocks.RAW_URANIUM_BLOCK.get());
        registerMaterialRecipes(output, "zinc", ModItems.RAW_ZINC.get(), ModItems.ZINC_INGOT.get(),
                List.of(ModBlocks.ZINC_ORE.get(), ModBlocks.DEEPSLATE_ZINC_ORE.get(), ModBlocks.NETHER_ZINC_ORE.get(), ModBlocks.END_ZINC_ORE.get()),
                ModItemTagsProvider.C_INGOTS_ZINC, ModBlocks.ZINC_BLOCK.get(),
                ModItemTagsProvider.C_RAW_MATERIALS_ZINC, ModBlocks.RAW_ZINC_BLOCK.get());
        registerMaterialRecipes(output, "zirconium", ModItems.RAW_ZIRCONIUM.get(), ModItems.ZIRCONIUM_INGOT.get(),
                List.of(ModBlocks.ZIRCONIUM_ORE.get(), ModBlocks.DEEPSLATE_ZIRCONIUM_ORE.get(), ModBlocks.NETHER_ZIRCONIUM_ORE.get(), ModBlocks.END_ZIRCONIUM_ORE.get()),
                ModItemTagsProvider.C_INGOTS_ZIRCONIUM, ModBlocks.ZIRCONIUM_BLOCK.get(),
                ModItemTagsProvider.C_RAW_MATERIALS_ZIRCONIUM, ModBlocks.RAW_ZIRCONIUM_BLOCK.get());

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
