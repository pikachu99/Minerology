package com.theredinventor.minerology.datagen;

import com.theredinventor.minerology.Minerology;
import com.theredinventor.minerology.registry.GemMaterials;
import com.theredinventor.minerology.registry.ModItems;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.PackType;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.client.model.generators.ModelFile;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class ModItemModelProvider extends ItemModelProvider {
    private final ExistingFileHelper existingFileHelper;

    public ModItemModelProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, Minerology.MODID, exFileHelper);
        this.existingFileHelper = exFileHelper;
    }

    @Override
    protected void registerModels() {
        for (var itemHolder : ModItems.ITEMS.getEntries()) {
            Item item = itemHolder.get();
            ResourceLocation itemId = BuiltInRegistries.ITEM.getKey(item);
            String path = itemId.getPath();

            if (path.endsWith("_block") || path.endsWith("_ore")) {
                continue;
            }

            GemMaterials.Gem gem = GemMaterials.BY_ID.get(path);
            if (gem != null) {
                materialItem(item, path, gemItemTexture(gem));
            } else if (path.startsWith("raw_") || path.endsWith("_ingot") || path.endsWith("_nugget")) {
                materialItem(item, path, materialItemTexture(path));
            }
        }
    }

    private void materialItem(Item item, String itemPath, ResourceLocation texture) {
        if (!hasTexture(texture)) {
            Minerology.LOGGER.warn("No item texture at {}; skipping model for {}", texture, itemPath);
            return;
        }

        ResourceLocation itemId = BuiltInRegistries.ITEM.getKey(item);
        getBuilder(itemId.toString())
                .parent(new ModelFile.UncheckedModelFile(mcLoc("item/generated")))
                .texture("layer0", texture);
    }

    private ResourceLocation gemItemTexture(GemMaterials.Gem gem) {
        return modLoc("item/" + gem.textureFolder() + "/" + gem.textureName());
    }

    private ResourceLocation materialItemTexture(String itemPath) {
        String material;
        if (itemPath.startsWith("raw_")) {
            material = itemPath.substring("raw_".length());
        } else if (itemPath.endsWith("_ingot")) {
            material = itemPath.substring(0, itemPath.length() - "_ingot".length());
        } else if (itemPath.endsWith("_nugget")) {
            material = itemPath.substring(0, itemPath.length() - "_nugget".length());
        } else {
            throw new IllegalArgumentException("Unsupported material item path: " + itemPath);
        }
        return modLoc("item/" + material + "/" + itemPath);
    }

    private boolean hasTexture(ResourceLocation texture) {
        ResourceLocation textureFile = ResourceLocation.fromNamespaceAndPath(
                texture.getNamespace(),
                "textures/" + texture.getPath() + ".png"
        );
        return existingFileHelper.exists(textureFile, PackType.CLIENT_RESOURCES);
    }
}
