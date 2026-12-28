package com.theredinventor.minerology.datagen;

import com.theredinventor.minerology.Minerology;
import com.theredinventor.minerology.registry.ModBlocks;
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

import java.util.concurrent.CompletableFuture;

public class ModBlockTagsProvider extends BlockTagsProvider {

    public static final TagKey<Block> C_ORES_TIN = cTag("ores/tin");
    public static final TagKey<Block> C_ORES_DEEPSLATE_TIN = cTag("ores/deepslate_tin");
    public static final TagKey<Block> C_BLOCK_RAW_TIN = cTag("storage_blocks/raw_tin");
    public static final TagKey<Block> C_BLOCK_TIN = cTag("storage_blocks/tin");
    public static final TagKey<Block> C_ORES_ACTINIUM = cTag("ores/actinium");
    public static final TagKey<Block> C_ORES_DEEPSLATE_ACTINIUM = cTag("ores/deepslate_actinium");
    public static final TagKey<Block> C_BLOCK_RAW_ACTINIUM = cTag("storage_blocks/raw_actinium");
    public static final TagKey<Block> C_BLOCK_ACTINIUM = cTag("storage_blocks/actinium");
    public static final TagKey<Block> C_ORES_ALUMINUM = cTag("ores/aluminum");
    public static final TagKey<Block> C_ORES_DEEPSLATE_ALUMINUM = cTag("ores/deepslate_aluminum");
    public static final TagKey<Block> C_BLOCK_RAW_ALUMINUM = cTag("storage_blocks/raw_aluminum");
    public static final TagKey<Block> C_BLOCK_ALUMINUM = cTag("storage_blocks/aluminum");
    public static final TagKey<Block> C_ORES_ANTIMONY = cTag("ores/antimony");
    public static final TagKey<Block> C_ORES_DEEPSLATE_ANTIMONY = cTag("ores/deepslate_antimony");
    public static final TagKey<Block> C_BLOCK_RAW_ANTIMONY = cTag("storage_blocks/raw_antimony");
    public static final TagKey<Block> C_BLOCK_ANTIMONY = cTag("storage_blocks/antimony");
    public static final TagKey<Block> C_ORES_BISMUTH = cTag("ores/bismuth");
    public static final TagKey<Block> C_ORES_DEEPSLATE_BISMUTH = cTag("ores/deepslate_bismuth");
    public static final TagKey<Block> C_BLOCK_RAW_BISMUTH = cTag("storage_blocks/raw_bismuth");
    public static final TagKey<Block> C_BLOCK_BISMUTH = cTag("storage_blocks/bismuth");
    public static final TagKey<Block> C_ORES_CHROMIUM = cTag("ores/chromium");
    public static final TagKey<Block> C_ORES_DEEPSLATE_CHROMIUM = cTag("ores/deepslate_chromium");
    public static final TagKey<Block> C_BLOCK_RAW_CHROMIUM = cTag("storage_blocks/raw_chromium");
    public static final TagKey<Block> C_BLOCK_CHROMIUM = cTag("storage_blocks/chromium");

    public ModBlockTagsProvider(
            PackOutput output,
            CompletableFuture<HolderLookup.Provider> lookupProvider,
            @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, Minerology.MODID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(C_ORES_TIN).add(ModBlocks.TIN_ORE.get());
        tag(C_ORES_DEEPSLATE_TIN).add(ModBlocks.DEEPSLATE_TIN_ORE.get());
        tag(C_ORES_TIN).add(ModBlocks.NETHER_TIN_ORE.get());
        tag(C_ORES_TIN).add(ModBlocks.END_TIN_ORE.get());
        tag(C_BLOCK_RAW_TIN).add(ModBlocks.RAW_TIN_BLOCK.get());
        tag(C_BLOCK_TIN).add(ModBlocks.TIN_BLOCK.get());

        tag(C_ORES_ACTINIUM).add(ModBlocks.ACTINIUM_ORE.get(), ModBlocks.NETHER_ACTINIUM_ORE.get(), ModBlocks.END_ACTINIUM_ORE.get());
        tag(C_ORES_DEEPSLATE_ACTINIUM).add(ModBlocks.DEEPSLATE_ACTINIUM_ORE.get());
        tag(C_BLOCK_RAW_ACTINIUM).add(ModBlocks.RAW_ACTINIUM_BLOCK.get());
        tag(C_BLOCK_ACTINIUM).add(ModBlocks.ACTINIUM_BLOCK.get());
        tag(C_ORES_ALUMINUM).add(ModBlocks.ALUMINUM_ORE.get(), ModBlocks.NETHER_ALUMINUM_ORE.get(), ModBlocks.END_ALUMINUM_ORE.get());
        tag(C_ORES_DEEPSLATE_ALUMINUM).add(ModBlocks.DEEPSLATE_ALUMINUM_ORE.get());
        tag(C_BLOCK_RAW_ALUMINUM).add(ModBlocks.RAW_ALUMINUM_BLOCK.get());
        tag(C_BLOCK_ALUMINUM).add(ModBlocks.ALUMINUM_BLOCK.get());
        tag(C_ORES_ANTIMONY).add(ModBlocks.ANTIMONY_ORE.get(), ModBlocks.NETHER_ANTIMONY_ORE.get(), ModBlocks.END_ANTIMONY_ORE.get());
        tag(C_ORES_DEEPSLATE_ANTIMONY).add(ModBlocks.DEEPSLATE_ANTIMONY_ORE.get());
        tag(C_BLOCK_RAW_ANTIMONY).add(ModBlocks.RAW_ANTIMONY_BLOCK.get());
        tag(C_BLOCK_ANTIMONY).add(ModBlocks.ANTIMONY_BLOCK.get());
        tag(C_ORES_BISMUTH).add(ModBlocks.BISMUTH_ORE.get(), ModBlocks.NETHER_BISMUTH_ORE.get(), ModBlocks.END_BISMUTH_ORE.get());
        tag(C_ORES_DEEPSLATE_BISMUTH).add(ModBlocks.DEEPSLATE_BISMUTH_ORE.get());
        tag(C_BLOCK_RAW_BISMUTH).add(ModBlocks.RAW_BISMUTH_BLOCK.get());
        tag(C_BLOCK_BISMUTH).add(ModBlocks.BISMUTH_BLOCK.get());
        tag(C_ORES_CHROMIUM).add(ModBlocks.CHROMIUM_ORE.get(), ModBlocks.NETHER_CHROMIUM_ORE.get(), ModBlocks.END_CHROMIUM_ORE.get());
        tag(C_ORES_DEEPSLATE_CHROMIUM).add(ModBlocks.DEEPSLATE_CHROMIUM_ORE.get());
        tag(C_BLOCK_RAW_CHROMIUM).add(ModBlocks.RAW_CHROMIUM_BLOCK.get());
        tag(C_BLOCK_CHROMIUM).add(ModBlocks.CHROMIUM_BLOCK.get());

        tag(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(ModBlocks.TIN_ORE.get())
                .add(ModBlocks.DEEPSLATE_TIN_ORE.get())
                .add(ModBlocks.NETHER_TIN_ORE.get())
                .add(ModBlocks.END_TIN_ORE.get())
                .add(ModBlocks.RAW_TIN_BLOCK.get())
                .add(ModBlocks.TIN_BLOCK.get())
                .add(ModBlocks.ACTINIUM_ORE.get(), ModBlocks.DEEPSLATE_ACTINIUM_ORE.get(), ModBlocks.NETHER_ACTINIUM_ORE.get(), ModBlocks.END_ACTINIUM_ORE.get(), ModBlocks.RAW_ACTINIUM_BLOCK.get(), ModBlocks.ACTINIUM_BLOCK.get())
                .add(ModBlocks.ALUMINUM_ORE.get(), ModBlocks.DEEPSLATE_ALUMINUM_ORE.get(), ModBlocks.NETHER_ALUMINUM_ORE.get(), ModBlocks.END_ALUMINUM_ORE.get(), ModBlocks.RAW_ALUMINUM_BLOCK.get(), ModBlocks.ALUMINUM_BLOCK.get())
                .add(ModBlocks.ANTIMONY_ORE.get(), ModBlocks.DEEPSLATE_ANTIMONY_ORE.get(), ModBlocks.NETHER_ANTIMONY_ORE.get(), ModBlocks.END_ANTIMONY_ORE.get(), ModBlocks.RAW_ANTIMONY_BLOCK.get(), ModBlocks.ANTIMONY_BLOCK.get())
                .add(ModBlocks.BISMUTH_ORE.get(), ModBlocks.DEEPSLATE_BISMUTH_ORE.get(), ModBlocks.NETHER_BISMUTH_ORE.get(), ModBlocks.END_BISMUTH_ORE.get(), ModBlocks.RAW_BISMUTH_BLOCK.get(), ModBlocks.BISMUTH_BLOCK.get())
                .add(ModBlocks.CHROMIUM_ORE.get(), ModBlocks.DEEPSLATE_CHROMIUM_ORE.get(), ModBlocks.NETHER_CHROMIUM_ORE.get(), ModBlocks.END_CHROMIUM_ORE.get(), ModBlocks.RAW_CHROMIUM_BLOCK.get(), ModBlocks.CHROMIUM_BLOCK.get());

        tag(BlockTags.NEEDS_STONE_TOOL)
                .add(ModBlocks.TIN_ORE.get())
                .add(ModBlocks.DEEPSLATE_TIN_ORE.get())
                .add(ModBlocks.NETHER_TIN_ORE.get())
                .add(ModBlocks.END_TIN_ORE.get())
                .add(ModBlocks.RAW_TIN_BLOCK.get())
                .add(ModBlocks.TIN_BLOCK.get())
                .add(ModBlocks.ALUMINUM_ORE.get(), ModBlocks.DEEPSLATE_ALUMINUM_ORE.get(), ModBlocks.NETHER_ALUMINUM_ORE.get(), ModBlocks.END_ALUMINUM_ORE.get(), ModBlocks.RAW_ALUMINUM_BLOCK.get(), ModBlocks.ALUMINUM_BLOCK.get())
                .add(ModBlocks.ANTIMONY_ORE.get(), ModBlocks.DEEPSLATE_ANTIMONY_ORE.get(), ModBlocks.NETHER_ANTIMONY_ORE.get(), ModBlocks.END_ANTIMONY_ORE.get(), ModBlocks.RAW_ANTIMONY_BLOCK.get(), ModBlocks.ANTIMONY_BLOCK.get())
                .add(ModBlocks.BISMUTH_ORE.get(), ModBlocks.DEEPSLATE_BISMUTH_ORE.get(), ModBlocks.NETHER_BISMUTH_ORE.get(), ModBlocks.END_BISMUTH_ORE.get(), ModBlocks.RAW_BISMUTH_BLOCK.get(), ModBlocks.BISMUTH_BLOCK.get());

        tag(BlockTags.NEEDS_IRON_TOOL)
                .add(ModBlocks.CHROMIUM_ORE.get(), ModBlocks.DEEPSLATE_CHROMIUM_ORE.get(), ModBlocks.NETHER_CHROMIUM_ORE.get(), ModBlocks.END_CHROMIUM_ORE.get(), ModBlocks.RAW_CHROMIUM_BLOCK.get(), ModBlocks.CHROMIUM_BLOCK.get());

        tag(BlockTags.NEEDS_DIAMOND_TOOL)
                .add(ModBlocks.ACTINIUM_ORE.get(), ModBlocks.DEEPSLATE_ACTINIUM_ORE.get(), ModBlocks.NETHER_ACTINIUM_ORE.get(), ModBlocks.END_ACTINIUM_ORE.get(), ModBlocks.RAW_ACTINIUM_BLOCK.get(), ModBlocks.ACTINIUM_BLOCK.get());
    }

    private static TagKey<Block> cTag(String path) {
        return TagKey.create(Registries.BLOCK, ResourceLocation.fromNamespaceAndPath("c", path));
    }
}