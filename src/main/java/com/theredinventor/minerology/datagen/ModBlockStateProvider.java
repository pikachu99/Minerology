package com.theredinventor.minerology.datagen;

import com.theredinventor.minerology.Minerology;
import com.theredinventor.minerology.registry.ModBlocks;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.client.model.generators.BlockModelBuilder;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.client.model.generators.ModelFile;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

import java.util.function.Supplier;

public class ModBlockStateProvider extends BlockStateProvider {

    public ModBlockStateProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, Minerology.MODID, exFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
        // 1. Create the shared two-layer parent model once
        ModelFile oreBaseParent = createLayeredOreParent();

        // 2. Define your overlay texture (expects textures/block/overlay/tin_ore.png)
        ResourceLocation tinOverlay = modLoc("block/overlay/tin_ore");

        // 3. Register all Tin Ore stone variants (update block field names if yours differ)
        layeredOreBlock(ModBlocks.TIN_ORE, oreBaseParent, mcLoc("block/stone"), tinOverlay);
        layeredOreBlock(ModBlocks.DEEPSLATE_TIN_ORE, oreBaseParent, mcLoc("block/deepslate"), tinOverlay);
        layeredOreBlock(ModBlocks.NETHER_TIN_ORE, oreBaseParent, mcLoc("block/netherrack"), tinOverlay);
        layeredOreBlock(ModBlocks.END_TIN_ORE, oreBaseParent, mcLoc("block/end_stone"), tinOverlay);

        layeredOreBlock(ModBlocks.ACTINIUM_ORE, oreBaseParent, mcLoc("block/stone"), tinOverlay);
        layeredOreBlock(ModBlocks.DEEPSLATE_ACTINIUM_ORE, oreBaseParent, mcLoc("block/deepslate"), tinOverlay);
        layeredOreBlock(ModBlocks.NETHER_ACTINIUM_ORE, oreBaseParent, mcLoc("block/netherrack"), tinOverlay);
        layeredOreBlock(ModBlocks.END_ACTINIUM_ORE, oreBaseParent, mcLoc("block/end_stone"), tinOverlay);
        layeredOreBlock(ModBlocks.ALUMINUM_ORE, oreBaseParent, mcLoc("block/stone"), tinOverlay);
        layeredOreBlock(ModBlocks.DEEPSLATE_ALUMINUM_ORE, oreBaseParent, mcLoc("block/deepslate"), tinOverlay);
        layeredOreBlock(ModBlocks.NETHER_ALUMINUM_ORE, oreBaseParent, mcLoc("block/netherrack"), tinOverlay);
        layeredOreBlock(ModBlocks.END_ALUMINUM_ORE, oreBaseParent, mcLoc("block/end_stone"), tinOverlay);
        layeredOreBlock(ModBlocks.ANTIMONY_ORE, oreBaseParent, mcLoc("block/stone"), tinOverlay);
        layeredOreBlock(ModBlocks.DEEPSLATE_ANTIMONY_ORE, oreBaseParent, mcLoc("block/deepslate"), tinOverlay);
        layeredOreBlock(ModBlocks.NETHER_ANTIMONY_ORE, oreBaseParent, mcLoc("block/netherrack"), tinOverlay);
        layeredOreBlock(ModBlocks.END_ANTIMONY_ORE, oreBaseParent, mcLoc("block/end_stone"), tinOverlay);
        layeredOreBlock(ModBlocks.BISMUTH_ORE, oreBaseParent, mcLoc("block/stone"), tinOverlay);
        layeredOreBlock(ModBlocks.DEEPSLATE_BISMUTH_ORE, oreBaseParent, mcLoc("block/deepslate"), tinOverlay);
        layeredOreBlock(ModBlocks.NETHER_BISMUTH_ORE, oreBaseParent, mcLoc("block/netherrack"), tinOverlay);
        layeredOreBlock(ModBlocks.END_BISMUTH_ORE, oreBaseParent, mcLoc("block/end_stone"), tinOverlay);
        layeredOreBlock(ModBlocks.CHROMIUM_ORE, oreBaseParent, mcLoc("block/stone"), tinOverlay);
        layeredOreBlock(ModBlocks.DEEPSLATE_CHROMIUM_ORE, oreBaseParent, mcLoc("block/deepslate"), tinOverlay);
        layeredOreBlock(ModBlocks.NETHER_CHROMIUM_ORE, oreBaseParent, mcLoc("block/netherrack"), tinOverlay);
        layeredOreBlock(ModBlocks.END_CHROMIUM_ORE, oreBaseParent, mcLoc("block/end_stone"), tinOverlay);
        layeredOreBlock(ModBlocks.COBALT_ORE, oreBaseParent, mcLoc("block/stone"), tinOverlay);
        layeredOreBlock(ModBlocks.DEEPSLATE_COBALT_ORE, oreBaseParent, mcLoc("block/deepslate"), tinOverlay);
        layeredOreBlock(ModBlocks.NETHER_COBALT_ORE, oreBaseParent, mcLoc("block/netherrack"), tinOverlay);
        layeredOreBlock(ModBlocks.END_COBALT_ORE, oreBaseParent, mcLoc("block/end_stone"), tinOverlay);
        layeredOreBlock(ModBlocks.INDIUM_ORE, oreBaseParent, mcLoc("block/stone"), tinOverlay);
        layeredOreBlock(ModBlocks.DEEPSLATE_INDIUM_ORE, oreBaseParent, mcLoc("block/deepslate"), tinOverlay);
        layeredOreBlock(ModBlocks.NETHER_INDIUM_ORE, oreBaseParent, mcLoc("block/netherrack"), tinOverlay);
        layeredOreBlock(ModBlocks.END_INDIUM_ORE, oreBaseParent, mcLoc("block/end_stone"), tinOverlay);
        layeredOreBlock(ModBlocks.IRIDIUM_ORE, oreBaseParent, mcLoc("block/stone"), tinOverlay);
        layeredOreBlock(ModBlocks.DEEPSLATE_IRIDIUM_ORE, oreBaseParent, mcLoc("block/deepslate"), tinOverlay);
        layeredOreBlock(ModBlocks.NETHER_IRIDIUM_ORE, oreBaseParent, mcLoc("block/netherrack"), tinOverlay);
        layeredOreBlock(ModBlocks.END_IRIDIUM_ORE, oreBaseParent, mcLoc("block/end_stone"), tinOverlay);
        layeredOreBlock(ModBlocks.LEAD_ORE, oreBaseParent, mcLoc("block/stone"), tinOverlay);
        layeredOreBlock(ModBlocks.DEEPSLATE_LEAD_ORE, oreBaseParent, mcLoc("block/deepslate"), tinOverlay);
        layeredOreBlock(ModBlocks.NETHER_LEAD_ORE, oreBaseParent, mcLoc("block/netherrack"), tinOverlay);
        layeredOreBlock(ModBlocks.END_LEAD_ORE, oreBaseParent, mcLoc("block/end_stone"), tinOverlay);
        layeredOreBlock(ModBlocks.LITHIUM_ORE, oreBaseParent, mcLoc("block/stone"), tinOverlay);
        layeredOreBlock(ModBlocks.DEEPSLATE_LITHIUM_ORE, oreBaseParent, mcLoc("block/deepslate"), tinOverlay);
        layeredOreBlock(ModBlocks.NETHER_LITHIUM_ORE, oreBaseParent, mcLoc("block/netherrack"), tinOverlay);
        layeredOreBlock(ModBlocks.END_LITHIUM_ORE, oreBaseParent, mcLoc("block/end_stone"), tinOverlay);
        layeredOreBlock(ModBlocks.MAGNESIUM_ORE, oreBaseParent, mcLoc("block/stone"), tinOverlay);
        layeredOreBlock(ModBlocks.DEEPSLATE_MAGNESIUM_ORE, oreBaseParent, mcLoc("block/deepslate"), tinOverlay);
        layeredOreBlock(ModBlocks.NETHER_MAGNESIUM_ORE, oreBaseParent, mcLoc("block/netherrack"), tinOverlay);
        layeredOreBlock(ModBlocks.END_MAGNESIUM_ORE, oreBaseParent, mcLoc("block/end_stone"), tinOverlay);
        layeredOreBlock(ModBlocks.MANGANESE_ORE, oreBaseParent, mcLoc("block/stone"), tinOverlay);
        layeredOreBlock(ModBlocks.DEEPSLATE_MANGANESE_ORE, oreBaseParent, mcLoc("block/deepslate"), tinOverlay);
        layeredOreBlock(ModBlocks.NETHER_MANGANESE_ORE, oreBaseParent, mcLoc("block/netherrack"), tinOverlay);
        layeredOreBlock(ModBlocks.END_MANGANESE_ORE, oreBaseParent, mcLoc("block/end_stone"), tinOverlay);
        layeredOreBlock(ModBlocks.MERCURY_ORE, oreBaseParent, mcLoc("block/stone"), tinOverlay);
        layeredOreBlock(ModBlocks.DEEPSLATE_MERCURY_ORE, oreBaseParent, mcLoc("block/deepslate"), tinOverlay);
        layeredOreBlock(ModBlocks.NETHER_MERCURY_ORE, oreBaseParent, mcLoc("block/netherrack"), tinOverlay);
        layeredOreBlock(ModBlocks.END_MERCURY_ORE, oreBaseParent, mcLoc("block/end_stone"), tinOverlay);
        layeredOreBlock(ModBlocks.NICKEL_ORE, oreBaseParent, mcLoc("block/stone"), tinOverlay);
        layeredOreBlock(ModBlocks.DEEPSLATE_NICKEL_ORE, oreBaseParent, mcLoc("block/deepslate"), tinOverlay);
        layeredOreBlock(ModBlocks.NETHER_NICKEL_ORE, oreBaseParent, mcLoc("block/netherrack"), tinOverlay);
        layeredOreBlock(ModBlocks.END_NICKEL_ORE, oreBaseParent, mcLoc("block/end_stone"), tinOverlay);
        layeredOreBlock(ModBlocks.OSMIUM_ORE, oreBaseParent, mcLoc("block/stone"), tinOverlay);
        layeredOreBlock(ModBlocks.DEEPSLATE_OSMIUM_ORE, oreBaseParent, mcLoc("block/deepslate"), tinOverlay);
        layeredOreBlock(ModBlocks.NETHER_OSMIUM_ORE, oreBaseParent, mcLoc("block/netherrack"), tinOverlay);
        layeredOreBlock(ModBlocks.END_OSMIUM_ORE, oreBaseParent, mcLoc("block/end_stone"), tinOverlay);
        layeredOreBlock(ModBlocks.PLATINUM_ORE, oreBaseParent, mcLoc("block/stone"), tinOverlay);
        layeredOreBlock(ModBlocks.DEEPSLATE_PLATINUM_ORE, oreBaseParent, mcLoc("block/deepslate"), tinOverlay);
        layeredOreBlock(ModBlocks.NETHER_PLATINUM_ORE, oreBaseParent, mcLoc("block/netherrack"), tinOverlay);
        layeredOreBlock(ModBlocks.END_PLATINUM_ORE, oreBaseParent, mcLoc("block/end_stone"), tinOverlay);
        layeredOreBlock(ModBlocks.PLUTONIUM_ORE, oreBaseParent, mcLoc("block/stone"), tinOverlay);
        layeredOreBlock(ModBlocks.DEEPSLATE_PLUTONIUM_ORE, oreBaseParent, mcLoc("block/deepslate"), tinOverlay);
        layeredOreBlock(ModBlocks.NETHER_PLUTONIUM_ORE, oreBaseParent, mcLoc("block/netherrack"), tinOverlay);
        layeredOreBlock(ModBlocks.END_PLUTONIUM_ORE, oreBaseParent, mcLoc("block/end_stone"), tinOverlay);
        layeredOreBlock(ModBlocks.POLONIUM_ORE, oreBaseParent, mcLoc("block/stone"), tinOverlay);
        layeredOreBlock(ModBlocks.DEEPSLATE_POLONIUM_ORE, oreBaseParent, mcLoc("block/deepslate"), tinOverlay);
        layeredOreBlock(ModBlocks.NETHER_POLONIUM_ORE, oreBaseParent, mcLoc("block/netherrack"), tinOverlay);
        layeredOreBlock(ModBlocks.END_POLONIUM_ORE, oreBaseParent, mcLoc("block/end_stone"), tinOverlay);
        layeredOreBlock(ModBlocks.PROMETHIUM_ORE, oreBaseParent, mcLoc("block/stone"), tinOverlay);
        layeredOreBlock(ModBlocks.DEEPSLATE_PROMETHIUM_ORE, oreBaseParent, mcLoc("block/deepslate"), tinOverlay);
        layeredOreBlock(ModBlocks.NETHER_PROMETHIUM_ORE, oreBaseParent, mcLoc("block/netherrack"), tinOverlay);
        layeredOreBlock(ModBlocks.END_PROMETHIUM_ORE, oreBaseParent, mcLoc("block/end_stone"), tinOverlay);
        layeredOreBlock(ModBlocks.RADIUM_ORE, oreBaseParent, mcLoc("block/stone"), tinOverlay);
        layeredOreBlock(ModBlocks.DEEPSLATE_RADIUM_ORE, oreBaseParent, mcLoc("block/deepslate"), tinOverlay);
        layeredOreBlock(ModBlocks.NETHER_RADIUM_ORE, oreBaseParent, mcLoc("block/netherrack"), tinOverlay);
        layeredOreBlock(ModBlocks.END_RADIUM_ORE, oreBaseParent, mcLoc("block/end_stone"), tinOverlay);
        layeredOreBlock(ModBlocks.RHODIUM_ORE, oreBaseParent, mcLoc("block/stone"), tinOverlay);
        layeredOreBlock(ModBlocks.DEEPSLATE_RHODIUM_ORE, oreBaseParent, mcLoc("block/deepslate"), tinOverlay);
        layeredOreBlock(ModBlocks.NETHER_RHODIUM_ORE, oreBaseParent, mcLoc("block/netherrack"), tinOverlay);
        layeredOreBlock(ModBlocks.END_RHODIUM_ORE, oreBaseParent, mcLoc("block/end_stone"), tinOverlay);
        layeredOreBlock(ModBlocks.SILVER_ORE, oreBaseParent, mcLoc("block/stone"), tinOverlay);
        layeredOreBlock(ModBlocks.DEEPSLATE_SILVER_ORE, oreBaseParent, mcLoc("block/deepslate"), tinOverlay);
        layeredOreBlock(ModBlocks.NETHER_SILVER_ORE, oreBaseParent, mcLoc("block/netherrack"), tinOverlay);
        layeredOreBlock(ModBlocks.END_SILVER_ORE, oreBaseParent, mcLoc("block/end_stone"), tinOverlay);
        layeredOreBlock(ModBlocks.TANTALUM_ORE, oreBaseParent, mcLoc("block/stone"), tinOverlay);
        layeredOreBlock(ModBlocks.DEEPSLATE_TANTALUM_ORE, oreBaseParent, mcLoc("block/deepslate"), tinOverlay);
        layeredOreBlock(ModBlocks.NETHER_TANTALUM_ORE, oreBaseParent, mcLoc("block/netherrack"), tinOverlay);
        layeredOreBlock(ModBlocks.END_TANTALUM_ORE, oreBaseParent, mcLoc("block/end_stone"), tinOverlay);
        layeredOreBlock(ModBlocks.THORIUM_ORE, oreBaseParent, mcLoc("block/stone"), tinOverlay);
        layeredOreBlock(ModBlocks.DEEPSLATE_THORIUM_ORE, oreBaseParent, mcLoc("block/deepslate"), tinOverlay);
        layeredOreBlock(ModBlocks.NETHER_THORIUM_ORE, oreBaseParent, mcLoc("block/netherrack"), tinOverlay);
        layeredOreBlock(ModBlocks.END_THORIUM_ORE, oreBaseParent, mcLoc("block/end_stone"), tinOverlay);
        layeredOreBlock(ModBlocks.TITANIUM_ORE, oreBaseParent, mcLoc("block/stone"), tinOverlay);
        layeredOreBlock(ModBlocks.DEEPSLATE_TITANIUM_ORE, oreBaseParent, mcLoc("block/deepslate"), tinOverlay);
        layeredOreBlock(ModBlocks.NETHER_TITANIUM_ORE, oreBaseParent, mcLoc("block/netherrack"), tinOverlay);
        layeredOreBlock(ModBlocks.END_TITANIUM_ORE, oreBaseParent, mcLoc("block/end_stone"), tinOverlay);
        layeredOreBlock(ModBlocks.TUNGSTEN_ORE, oreBaseParent, mcLoc("block/stone"), tinOverlay);
        layeredOreBlock(ModBlocks.DEEPSLATE_TUNGSTEN_ORE, oreBaseParent, mcLoc("block/deepslate"), tinOverlay);
        layeredOreBlock(ModBlocks.NETHER_TUNGSTEN_ORE, oreBaseParent, mcLoc("block/netherrack"), tinOverlay);
        layeredOreBlock(ModBlocks.END_TUNGSTEN_ORE, oreBaseParent, mcLoc("block/end_stone"), tinOverlay);
        layeredOreBlock(ModBlocks.URANIUM_ORE, oreBaseParent, mcLoc("block/stone"), tinOverlay);
        layeredOreBlock(ModBlocks.DEEPSLATE_URANIUM_ORE, oreBaseParent, mcLoc("block/deepslate"), tinOverlay);
        layeredOreBlock(ModBlocks.NETHER_URANIUM_ORE, oreBaseParent, mcLoc("block/netherrack"), tinOverlay);
        layeredOreBlock(ModBlocks.END_URANIUM_ORE, oreBaseParent, mcLoc("block/end_stone"), tinOverlay);
        layeredOreBlock(ModBlocks.ZINC_ORE, oreBaseParent, mcLoc("block/stone"), tinOverlay);
        layeredOreBlock(ModBlocks.DEEPSLATE_ZINC_ORE, oreBaseParent, mcLoc("block/deepslate"), tinOverlay);
        layeredOreBlock(ModBlocks.NETHER_ZINC_ORE, oreBaseParent, mcLoc("block/netherrack"), tinOverlay);
        layeredOreBlock(ModBlocks.END_ZINC_ORE, oreBaseParent, mcLoc("block/end_stone"), tinOverlay);
        layeredOreBlock(ModBlocks.ZIRCONIUM_ORE, oreBaseParent, mcLoc("block/stone"), tinOverlay);
        layeredOreBlock(ModBlocks.DEEPSLATE_ZIRCONIUM_ORE, oreBaseParent, mcLoc("block/deepslate"), tinOverlay);
        layeredOreBlock(ModBlocks.NETHER_ZIRCONIUM_ORE, oreBaseParent, mcLoc("block/netherrack"), tinOverlay);
        layeredOreBlock(ModBlocks.END_ZIRCONIUM_ORE, oreBaseParent, mcLoc("block/end_stone"), tinOverlay);

        // 4. Keep your existing solid storage blocks
        simpleBlockWithItem(ModBlocks.RAW_TIN_BLOCK.get(), cubeAll(ModBlocks.RAW_TIN_BLOCK.get()));
        simpleBlockWithItem(ModBlocks.TIN_BLOCK.get(), cubeAll(ModBlocks.TIN_BLOCK.get()));
        simpleBlockWithItem(ModBlocks.RAW_ACTINIUM_BLOCK.get(), cubeAll(ModBlocks.RAW_ACTINIUM_BLOCK.get()));
        simpleBlockWithItem(ModBlocks.ACTINIUM_BLOCK.get(), cubeAll(ModBlocks.ACTINIUM_BLOCK.get()));
        simpleBlockWithItem(ModBlocks.RAW_ALUMINUM_BLOCK.get(), cubeAll(ModBlocks.RAW_ALUMINUM_BLOCK.get()));
        simpleBlockWithItem(ModBlocks.ALUMINUM_BLOCK.get(), cubeAll(ModBlocks.ALUMINUM_BLOCK.get()));
        simpleBlockWithItem(ModBlocks.RAW_ANTIMONY_BLOCK.get(), cubeAll(ModBlocks.RAW_ANTIMONY_BLOCK.get()));
        simpleBlockWithItem(ModBlocks.ANTIMONY_BLOCK.get(), cubeAll(ModBlocks.ANTIMONY_BLOCK.get()));
        simpleBlockWithItem(ModBlocks.RAW_BISMUTH_BLOCK.get(), cubeAll(ModBlocks.RAW_BISMUTH_BLOCK.get()));
        simpleBlockWithItem(ModBlocks.BISMUTH_BLOCK.get(), cubeAll(ModBlocks.BISMUTH_BLOCK.get()));
        simpleBlockWithItem(ModBlocks.RAW_CHROMIUM_BLOCK.get(), cubeAll(ModBlocks.RAW_CHROMIUM_BLOCK.get()));
        simpleBlockWithItem(ModBlocks.CHROMIUM_BLOCK.get(), cubeAll(ModBlocks.CHROMIUM_BLOCK.get()));
        simpleBlockWithItem(ModBlocks.RAW_COBALT_BLOCK.get(), cubeAll(ModBlocks.RAW_COBALT_BLOCK.get()));
        simpleBlockWithItem(ModBlocks.COBALT_BLOCK.get(), cubeAll(ModBlocks.COBALT_BLOCK.get()));
        simpleBlockWithItem(ModBlocks.RAW_INDIUM_BLOCK.get(), cubeAll(ModBlocks.RAW_INDIUM_BLOCK.get()));
        simpleBlockWithItem(ModBlocks.INDIUM_BLOCK.get(), cubeAll(ModBlocks.INDIUM_BLOCK.get()));
        simpleBlockWithItem(ModBlocks.RAW_IRIDIUM_BLOCK.get(), cubeAll(ModBlocks.RAW_IRIDIUM_BLOCK.get()));
        simpleBlockWithItem(ModBlocks.IRIDIUM_BLOCK.get(), cubeAll(ModBlocks.IRIDIUM_BLOCK.get()));
        simpleBlockWithItem(ModBlocks.RAW_LEAD_BLOCK.get(), cubeAll(ModBlocks.RAW_LEAD_BLOCK.get()));
        simpleBlockWithItem(ModBlocks.LEAD_BLOCK.get(), cubeAll(ModBlocks.LEAD_BLOCK.get()));
        simpleBlockWithItem(ModBlocks.RAW_LITHIUM_BLOCK.get(), cubeAll(ModBlocks.RAW_LITHIUM_BLOCK.get()));
        simpleBlockWithItem(ModBlocks.LITHIUM_BLOCK.get(), cubeAll(ModBlocks.LITHIUM_BLOCK.get()));
        simpleBlockWithItem(ModBlocks.RAW_MAGNESIUM_BLOCK.get(), cubeAll(ModBlocks.RAW_MAGNESIUM_BLOCK.get()));
        simpleBlockWithItem(ModBlocks.MAGNESIUM_BLOCK.get(), cubeAll(ModBlocks.MAGNESIUM_BLOCK.get()));
        simpleBlockWithItem(ModBlocks.RAW_MANGANESE_BLOCK.get(), cubeAll(ModBlocks.RAW_MANGANESE_BLOCK.get()));
        simpleBlockWithItem(ModBlocks.MANGANESE_BLOCK.get(), cubeAll(ModBlocks.MANGANESE_BLOCK.get()));
        simpleBlockWithItem(ModBlocks.RAW_MERCURY_BLOCK.get(), cubeAll(ModBlocks.RAW_MERCURY_BLOCK.get()));
        simpleBlockWithItem(ModBlocks.MERCURY_BLOCK.get(), cubeAll(ModBlocks.MERCURY_BLOCK.get()));
        simpleBlockWithItem(ModBlocks.RAW_NICKEL_BLOCK.get(), cubeAll(ModBlocks.RAW_NICKEL_BLOCK.get()));
        simpleBlockWithItem(ModBlocks.NICKEL_BLOCK.get(), cubeAll(ModBlocks.NICKEL_BLOCK.get()));
        simpleBlockWithItem(ModBlocks.RAW_OSMIUM_BLOCK.get(), cubeAll(ModBlocks.RAW_OSMIUM_BLOCK.get()));
        simpleBlockWithItem(ModBlocks.OSMIUM_BLOCK.get(), cubeAll(ModBlocks.OSMIUM_BLOCK.get()));
        simpleBlockWithItem(ModBlocks.RAW_PLATINUM_BLOCK.get(), cubeAll(ModBlocks.RAW_PLATINUM_BLOCK.get()));
        simpleBlockWithItem(ModBlocks.PLATINUM_BLOCK.get(), cubeAll(ModBlocks.PLATINUM_BLOCK.get()));
        simpleBlockWithItem(ModBlocks.RAW_PLUTONIUM_BLOCK.get(), cubeAll(ModBlocks.RAW_PLUTONIUM_BLOCK.get()));
        simpleBlockWithItem(ModBlocks.PLUTONIUM_BLOCK.get(), cubeAll(ModBlocks.PLUTONIUM_BLOCK.get()));
        simpleBlockWithItem(ModBlocks.RAW_POLONIUM_BLOCK.get(), cubeAll(ModBlocks.RAW_POLONIUM_BLOCK.get()));
        simpleBlockWithItem(ModBlocks.POLONIUM_BLOCK.get(), cubeAll(ModBlocks.POLONIUM_BLOCK.get()));
        simpleBlockWithItem(ModBlocks.RAW_PROMETHIUM_BLOCK.get(), cubeAll(ModBlocks.RAW_PROMETHIUM_BLOCK.get()));
        simpleBlockWithItem(ModBlocks.PROMETHIUM_BLOCK.get(), cubeAll(ModBlocks.PROMETHIUM_BLOCK.get()));
        simpleBlockWithItem(ModBlocks.RAW_RADIUM_BLOCK.get(), cubeAll(ModBlocks.RAW_RADIUM_BLOCK.get()));
        simpleBlockWithItem(ModBlocks.RADIUM_BLOCK.get(), cubeAll(ModBlocks.RADIUM_BLOCK.get()));
        simpleBlockWithItem(ModBlocks.RAW_RHODIUM_BLOCK.get(), cubeAll(ModBlocks.RAW_RHODIUM_BLOCK.get()));
        simpleBlockWithItem(ModBlocks.RHODIUM_BLOCK.get(), cubeAll(ModBlocks.RHODIUM_BLOCK.get()));
        simpleBlockWithItem(ModBlocks.RAW_SILVER_BLOCK.get(), cubeAll(ModBlocks.RAW_SILVER_BLOCK.get()));
        simpleBlockWithItem(ModBlocks.SILVER_BLOCK.get(), cubeAll(ModBlocks.SILVER_BLOCK.get()));
        simpleBlockWithItem(ModBlocks.RAW_TANTALUM_BLOCK.get(), cubeAll(ModBlocks.RAW_TANTALUM_BLOCK.get()));
        simpleBlockWithItem(ModBlocks.TANTALUM_BLOCK.get(), cubeAll(ModBlocks.TANTALUM_BLOCK.get()));
        simpleBlockWithItem(ModBlocks.RAW_THORIUM_BLOCK.get(), cubeAll(ModBlocks.RAW_THORIUM_BLOCK.get()));
        simpleBlockWithItem(ModBlocks.THORIUM_BLOCK.get(), cubeAll(ModBlocks.THORIUM_BLOCK.get()));
        simpleBlockWithItem(ModBlocks.RAW_TITANIUM_BLOCK.get(), cubeAll(ModBlocks.RAW_TITANIUM_BLOCK.get()));
        simpleBlockWithItem(ModBlocks.TITANIUM_BLOCK.get(), cubeAll(ModBlocks.TITANIUM_BLOCK.get()));
        simpleBlockWithItem(ModBlocks.RAW_TUNGSTEN_BLOCK.get(), cubeAll(ModBlocks.RAW_TUNGSTEN_BLOCK.get()));
        simpleBlockWithItem(ModBlocks.TUNGSTEN_BLOCK.get(), cubeAll(ModBlocks.TUNGSTEN_BLOCK.get()));
        simpleBlockWithItem(ModBlocks.RAW_URANIUM_BLOCK.get(), cubeAll(ModBlocks.RAW_URANIUM_BLOCK.get()));
        simpleBlockWithItem(ModBlocks.URANIUM_BLOCK.get(), cubeAll(ModBlocks.URANIUM_BLOCK.get()));
        simpleBlockWithItem(ModBlocks.RAW_ZINC_BLOCK.get(), cubeAll(ModBlocks.RAW_ZINC_BLOCK.get()));
        simpleBlockWithItem(ModBlocks.ZINC_BLOCK.get(), cubeAll(ModBlocks.ZINC_BLOCK.get()));
        simpleBlockWithItem(ModBlocks.RAW_ZIRCONIUM_BLOCK.get(), cubeAll(ModBlocks.RAW_ZIRCONIUM_BLOCK.get()));
        simpleBlockWithItem(ModBlocks.ZIRCONIUM_BLOCK.get(), cubeAll(ModBlocks.ZIRCONIUM_BLOCK.get()));
    }

    private ModelFile createLayeredOreParent() {
        BlockModelBuilder builder = models().withExistingParent("block/ore_base", mcLoc("block/block"))
                .renderType("minecraft:cutout_mipped")
                .texture("particle", "#base");

        // Base Stone Layer
        builder.element()
                .from(0, 0, 0)
                .to(16, 16, 16)
                .allFaces((direction, faceBuilder) -> faceBuilder
                        .texture("#base")
                        .cullface(direction))
                .end();

        // Transparent Ore Vein Overlay Layer
        builder.element()
                .from(0, 0, 0)
                .to(16, 16, 16)
                .allFaces((direction, faceBuilder) -> faceBuilder
                        .texture("#overlay")
                        .cullface(direction))
                .end();

        return builder;
    }

    private void layeredOreBlock(Supplier<? extends Block> blockSupplier, ModelFile parentModel, ResourceLocation baseTexture, ResourceLocation overlayTexture) {
        Block block = blockSupplier.get();
        String path = BuiltInRegistries.BLOCK.getKey(block).getPath();

        ModelFile variantModel = models().withExistingParent(path, parentModel.getLocation())
                .texture("base", baseTexture)
                .texture("overlay", overlayTexture);

        simpleBlockWithItem(block, variantModel);
    }
}