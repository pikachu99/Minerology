package com.theredinventor.minerology.datagen;

import com.theredinventor.minerology.Minerology;
import com.theredinventor.minerology.registry.AlloyMaterials;
import com.theredinventor.minerology.registry.ComponentMaterials;
import com.theredinventor.minerology.registry.GemMaterials;
import com.theredinventor.minerology.registry.MysticalMetals;
import com.theredinventor.minerology.registry.MetalMaterials;
import com.theredinventor.minerology.registry.ModItemTags;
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
        for (MetalMaterials.Metal metal : MetalMaterials.ALL) {
            String id = metal.id();
            ModItems.MetalItems metalItems = ModItems.METALS.get(id);
            tag(cTag("ingots/" + id)).add(metalItems.ingot().get());
            copy(cBlockTag("storage_blocks/" + id), cTag("storage_blocks/" + id));
            if (metal.oreBearing()) {
                tag(cTag("raw_materials/" + id)).add(metalItems.raw().orElseThrow().get());
                copy(cBlockTag("storage_blocks/raw_" + id), cTag("storage_blocks/raw_" + id));
                copy(cBlockTag("ores/" + id), cTag("ores/" + id));
                copy(cBlockTag("ores/deepslate_" + id), cTag("ores/deepslate_" + id));
            }
        }

        for (GemMaterials.Gem gem : GemMaterials.ALL) {
            String id = gem.id();
            tag(cTag("gems/" + id)).add(ModItems.GEMS.get(id).get());
            copy(cBlockTag("storage_blocks/" + id), cTag("storage_blocks/" + id));
            if (gem.oreBearing()) {
                copy(cBlockTag("ores/" + id), cTag("ores/" + id));
                copy(cBlockTag("ores/deepslate_" + id), cTag("ores/deepslate_" + id));
            }
        }

        for (MysticalMetals.Metal metal : MysticalMetals.ALL) {
            String id = metal.id();
            ModItems.MysticalMetalItems metalItems = ModItems.MYSTICAL_METALS.get(id);
            tag(cTag("ingots/" + id)).add(metalItems.ingot().get());
            copy(cBlockTag("storage_blocks/" + id), cTag("storage_blocks/" + id));
            if (metal.oreBearing()) {
                tag(cTag("raw_materials/" + id)).add(metalItems.raw().orElseThrow().get());
                copy(cBlockTag("storage_blocks/raw_" + id), cTag("storage_blocks/raw_" + id));
                copy(cBlockTag("ores/" + id), cTag("ores/" + id));
                copy(cBlockTag("ores/deepslate_" + id), cTag("ores/deepslate_" + id));
            }
        }

        for (AlloyMaterials.Alloy alloy : AlloyMaterials.ALL) {
            String id = alloy.id();
            tag(cTag("ingots/" + id)).add(ModItems.ALLOYS.get(id).get());
            copy(cBlockTag("storage_blocks/" + id), cTag("storage_blocks/" + id));
        }

        for (ComponentMaterials.ComponentItem component : ComponentMaterials.ALL) {
            Item item = ModItems.COMPONENTS.get(component.id()).get();
            tag(cTag(component.component().tagPath() + "/" + component.material())).add(item);
            MetalMaterials.Metal material = MetalMaterials.BY_ID.get(component.material());
            if (material != null && material.radioactive()) {
                tag(ModItemTags.RADIOACTIVE).add(item);
            }
        }

        tag(ItemTags.TRIM_MATERIALS);
        tag(ModItemTags.RADIOACTIVE);
    }

    private static TagKey<Block> cBlockTag(String path) {
        return TagKey.create(Registries.BLOCK, ResourceLocation.fromNamespaceAndPath("c", path));
    }

    private static TagKey<Item> cTag(String path) {
        return TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", path));
    }
}
