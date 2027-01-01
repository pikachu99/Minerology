package com.theredinventor.minerology.datagen;

import com.theredinventor.minerology.Minerology;
import com.theredinventor.minerology.registry.AlloyMaterials;
import com.theredinventor.minerology.registry.ModBlocks;
import com.theredinventor.minerology.registry.GemMaterials;
import com.theredinventor.minerology.registry.MysticalMetals;
import com.theredinventor.minerology.registry.MetalMaterials;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;

public class ModBlockTagsProvider extends BlockTagsProvider {

    public ModBlockTagsProvider(
            PackOutput output,
            CompletableFuture<HolderLookup.Provider> lookupProvider,
            @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, Minerology.MODID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        addMetalTags();
        addGemTags();
        addMysticalMetalTags();
        addAlloyTags();
    }

    private void addMetalTags() {
        for (MetalMaterials.Metal metal : MetalMaterials.ALL) {
            ModBlocks.MetalBlocks metalBlocks = ModBlocks.METALS.get(metal.id());
            List<Block> materialBlocks = new ArrayList<>();
            if (metal.oreBearing()) {
                Block ore = metalBlocks.ores().get("ore").get();
                Block deepslateOre = metalBlocks.ores().get("deepslate_ore").get();
                Block netherOre = metalBlocks.ores().get("nether_ore").get();
                Block endOre = metalBlocks.ores().get("end_ore").get();
                tag(cTag("ores/" + metal.id())).add(ore, netherOre, endOre);
                tag(cTag("ores/deepslate_" + metal.id())).add(deepslateOre);
                Block rawStorage = metalBlocks.rawStorage().orElseThrow().get();
                tag(cTag("storage_blocks/raw_" + metal.id())).add(rawStorage);
                materialBlocks.addAll(List.of(ore, deepslateOre, netherOre, endOre, rawStorage));
            }
            Block storage = metalBlocks.storage().get();
            tag(cTag("storage_blocks/" + metal.id())).add(storage);
            materialBlocks.add(storage);
            tag(BlockTags.MINEABLE_WITH_PICKAXE).add(materialBlocks.toArray(Block[]::new));

            for (MetalMaterials.HarvestLevel harvestLevel : metal.harvestLevels()) {
                TagKey<Block> harvestTag = switch (harvestLevel) {
                    case STONE -> BlockTags.NEEDS_STONE_TOOL;
                    case IRON -> BlockTags.NEEDS_IRON_TOOL;
                    case DIAMOND -> BlockTags.NEEDS_DIAMOND_TOOL;
                };
                tag(harvestTag).add(materialBlocks.toArray(Block[]::new));
            }
        }
    }

    private void addGemTags() {
        for (GemMaterials.Gem gem : GemMaterials.ALL) {
            ModBlocks.GemBlocks gemBlocks = ModBlocks.GEMS.get(gem.id());
            List<Block> materialBlocks = new ArrayList<>();

            if (gem.oreBearing()) {
                Block ore = gemBlocks.ores().get("ore").get();
                Block deepslateOre = gemBlocks.ores().get("deepslate_ore").get();
                Block netherOre = gemBlocks.ores().get("nether_ore").get();
                Block endOre = gemBlocks.ores().get("end_ore").get();
                tag(cTag("ores/" + gem.id())).add(ore, netherOre, endOre);
                tag(cTag("ores/deepslate_" + gem.id())).add(deepslateOre);
                materialBlocks.addAll(List.of(ore, deepslateOre, netherOre, endOre));
            }

            Block storage = gemBlocks.storage().get();
            tag(cTag("storage_blocks/" + gem.id())).add(storage);
            materialBlocks.add(storage);
            tag(BlockTags.MINEABLE_WITH_PICKAXE).add(materialBlocks.toArray(Block[]::new));

            TagKey<Block> harvestTag = switch (gem.harvestLevel()) {
                case WOOD -> null;
                case STONE -> BlockTags.NEEDS_STONE_TOOL;
                case IRON -> BlockTags.NEEDS_IRON_TOOL;
                case DIAMOND, NETHERITE -> BlockTags.NEEDS_DIAMOND_TOOL;
            };
            if (harvestTag != null) {
                tag(harvestTag).add(materialBlocks.toArray(Block[]::new));
            }
        }
    }

    private void addMysticalMetalTags() {
        for (MysticalMetals.Metal metal : MysticalMetals.ALL) {
            ModBlocks.MysticalMetalBlocks metalBlocks = ModBlocks.MYSTICAL_METALS.get(metal.id());
            List<Block> materialBlocks = new ArrayList<>();

            if (metal.oreBearing()) {
                Block ore = metalBlocks.ores().get("ore").get();
                Block deepslateOre = metalBlocks.ores().get("deepslate_ore").get();
                Block netherOre = metalBlocks.ores().get("nether_ore").get();
                Block endOre = metalBlocks.ores().get("end_ore").get();
                tag(cTag("ores/" + metal.id())).add(ore, netherOre, endOre);
                tag(cTag("ores/deepslate_" + metal.id())).add(deepslateOre);
                tag(cTag("storage_blocks/raw_" + metal.id())).add(metalBlocks.rawStorage().orElseThrow().get());
                materialBlocks.addAll(List.of(ore, deepslateOre, netherOre, endOre, metalBlocks.rawStorage().orElseThrow().get()));
            }

            Block storage = metalBlocks.storage().get();
            tag(cTag("storage_blocks/" + metal.id())).add(storage);
            materialBlocks.add(storage);
            tag(BlockTags.MINEABLE_WITH_PICKAXE).add(materialBlocks.toArray(Block[]::new));

            TagKey<Block> harvestTag = switch (metal.harvestLevel()) {
                case DIAMOND, NETHERITE -> BlockTags.NEEDS_DIAMOND_TOOL;
                case CUSTOM -> null;
            };
            if (harvestTag != null) {
                tag(harvestTag).add(materialBlocks.toArray(Block[]::new));
            }
        }
    }

    private void addAlloyTags() {
        for (AlloyMaterials.Alloy alloy : AlloyMaterials.ALL) {
            Block storage = ModBlocks.ALLOYS.get(alloy.id()).get();
            tag(cTag("storage_blocks/" + alloy.id())).add(storage);
            tag(BlockTags.MINEABLE_WITH_PICKAXE).add(storage);

            TagKey<Block> harvestTag = switch (alloy.harvestLevel()) {
                case STONE -> BlockTags.NEEDS_STONE_TOOL;
                case IRON -> BlockTags.NEEDS_IRON_TOOL;
                case DIAMOND, NETHERITE -> BlockTags.NEEDS_DIAMOND_TOOL;
            };
            tag(harvestTag).add(storage);
        }
    }

    private static TagKey<Block> cTag(String path) {
        return TagKey.create(Registries.BLOCK, ResourceLocation.fromNamespaceAndPath("c", path));
    }
}