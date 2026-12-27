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
        //layeredOreBlock(ModBlocks.NETHER_TIN_ORE, oreBaseParent, mcLoc("block/netherrack"), tinOverlay);
        //layeredOreBlock(ModBlocks.END_TIN_ORE, oreBaseParent, mcLoc("block/end_stone"), tinOverlay);

        // 4. Keep your existing solid storage blocks
        simpleBlockWithItem(ModBlocks.RAW_TIN_BLOCK.get(), cubeAll(ModBlocks.RAW_TIN_BLOCK.get()));
        simpleBlockWithItem(ModBlocks.TIN_BLOCK.get(), cubeAll(ModBlocks.TIN_BLOCK.get()));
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