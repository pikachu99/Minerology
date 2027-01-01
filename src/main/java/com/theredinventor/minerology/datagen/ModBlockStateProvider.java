package com.theredinventor.minerology.datagen;

import com.theredinventor.minerology.Minerology;
import com.theredinventor.minerology.registry.GemMaterials;
import com.theredinventor.minerology.registry.ModBlocks;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.PackType;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.client.model.generators.BlockModelBuilder;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.client.model.generators.ModelFile;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class ModBlockStateProvider extends BlockStateProvider {
    private final ExistingFileHelper existingFileHelper;

    public ModBlockStateProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, Minerology.MODID, exFileHelper);
        this.existingFileHelper = exFileHelper;
    }

    @Override
    protected void registerStatesAndModels() {
        ModelFile oreBaseParent = createLayeredOreParent();

        for (var blockHolder : ModBlocks.BLOCKS.getEntries()) {
            Block block = blockHolder.get();
            String path = BuiltInRegistries.BLOCK.getKey(block).getPath();
            if (path.endsWith("_ore")) {
                registerOre(block, path, oreBaseParent);
            } else if (path.endsWith("_block")) {
                registerStorageBlock(block, path);
            }
        }
    }

    private void registerOre(Block block, String path, ModelFile parentModel) {
        ResourceLocation baseTexture = oreBaseTexture(path);
        ResourceLocation overlayTexture = overlayTexture(path);

        if (!hasTexture(overlayTexture)) {
            Minerology.LOGGER.warn("No ore overlay texture at {}; generating {} with its base texture only", overlayTexture, path);
            simpleBlockWithItem(block, models().cubeAll(path, baseTexture));
            return;
        }

        ModelFile variantModel = models().withExistingParent(path, parentModel.getLocation())
                .texture("base", baseTexture)
                .texture("overlay", overlayTexture);
        simpleBlockWithItem(block, variantModel);
    }

    private void registerStorageBlock(Block block, String path) {
        ResourceLocation texture = storageTexture(path);
        if (!hasTexture(texture)) {
            Minerology.LOGGER.warn("No storage texture at {}; skipping models for {}", texture, path);
            return;
        }
        simpleBlockWithItem(block, models().cubeAll(path, texture));
    }

    private ResourceLocation oreBaseTexture(String path) {
        if (path.startsWith("deepslate_")) {
            return mcLoc("block/deepslate");
        }
        if (path.startsWith("nether_")) {
            return mcLoc("block/netherrack");
        }
        if (path.startsWith("end_")) {
            return mcLoc("block/end_stone");
        }
        return mcLoc("block/stone");
    }

    private ResourceLocation overlayTexture(String oreBlockPath) {
        String oreTextureName = oreBlockPath;
        for (String prefix : new String[] {"deepslate_", "nether_", "end_"}) {
            if (oreTextureName.startsWith(prefix)) {
                oreTextureName = oreTextureName.substring(prefix.length());
                break;
            }
        }
        if (oreTextureName.endsWith("_ore")) {
            String gemId = oreTextureName.substring(0, oreTextureName.length() - "_ore".length());
            GemMaterials.Gem gem = GemMaterials.BY_ID.get(gemId);
            if (gem != null) {
                oreTextureName = gem.textureName() + "_ore";
            }
        }
        return modLoc("block/overlays/" + oreTextureName);
    }

    private ResourceLocation storageTexture(String blockPath) {
        String textureName = blockPath.substring(0, blockPath.length() - "_block".length());
        GemMaterials.Gem gem = GemMaterials.BY_ID.get(textureName);
        return modLoc("block/storage/" + (gem == null ? textureName : gem.textureName()) + "_block");
    }

    private boolean hasTexture(ResourceLocation texture) {
        ResourceLocation textureFile = ResourceLocation.fromNamespaceAndPath(
                texture.getNamespace(),
                "textures/" + texture.getPath() + ".png"
        );
        return existingFileHelper.exists(textureFile, PackType.CLIENT_RESOURCES);
    }

    private ModelFile createLayeredOreParent() {
        BlockModelBuilder builder = models().withExistingParent("block/ore_base", mcLoc("block/block"))
                .renderType("minecraft:cutout_mipped")
                .texture("particle", "#base");

        builder.element()
                .from(0, 0, 0)
                .to(16, 16, 16)
                .allFaces((direction, faceBuilder) -> faceBuilder
                        .texture("#base")
                        .cullface(direction))
                .end();

        builder.element()
                .from(0, 0, 0)
                .to(16, 16, 16)
                .allFaces((direction, faceBuilder) -> faceBuilder
                        .texture("#overlay")
                        .cullface(direction))
                .end();

        return builder;
    }
}
