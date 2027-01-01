package com.theredinventor.minerology.registry;

import com.theredinventor.minerology.Minerology;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;

public final class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS =
            DeferredRegister.createBlocks(Minerology.MODID);

    // TODO: Add Actinium radioactive effects when radioactive gameplay is implemented.
    public static final DeferredBlock<Block> ACTINIUM_ORE = registerBlock("actinium_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(5.5f, 8.0f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> DEEPSLATE_ACTINIUM_ORE = registerBlock("deepslate_actinium_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(5.5f, 8.0f).requiresCorrectToolForDrops().sound(SoundType.DEEPSLATE)));
    public static final DeferredBlock<Block> NETHER_ACTINIUM_ORE = registerBlock("nether_actinium_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(5.5f, 8.0f).requiresCorrectToolForDrops().sound(SoundType.NETHERRACK)));
    public static final DeferredBlock<Block> END_ACTINIUM_ORE = registerBlock("end_actinium_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(5.5f, 8.0f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> RAW_ACTINIUM_BLOCK = registerBlock("raw_actinium_block",
            () -> new Block(BlockBehaviour.Properties.of().strength(5.5f, 8.0f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> ACTINIUM_BLOCK = registerBlock("actinium_block",
            () -> new Block(BlockBehaviour.Properties.of().strength(5.5f, 8.0f).requiresCorrectToolForDrops().sound(SoundType.METAL)));

    public static final DeferredBlock<Block> ALUMINUM_ORE = registerBlock("aluminum_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(3.0f, 3.0f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> DEEPSLATE_ALUMINUM_ORE = registerBlock("deepslate_aluminum_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(3.0f, 3.0f).requiresCorrectToolForDrops().sound(SoundType.DEEPSLATE)));
    public static final DeferredBlock<Block> NETHER_ALUMINUM_ORE = registerBlock("nether_aluminum_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(3.0f, 3.0f).requiresCorrectToolForDrops().sound(SoundType.NETHERRACK)));
    public static final DeferredBlock<Block> END_ALUMINUM_ORE = registerBlock("end_aluminum_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(3.0f, 3.0f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> RAW_ALUMINUM_BLOCK = registerBlock("raw_aluminum_block",
            () -> new Block(BlockBehaviour.Properties.of().strength(3.0f, 3.0f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> ALUMINUM_BLOCK = registerBlock("aluminum_block",
            () -> new Block(BlockBehaviour.Properties.of().strength(3.0f, 3.0f).requiresCorrectToolForDrops().sound(SoundType.METAL)));

    public static final DeferredBlock<Block> ANTIMONY_ORE = registerBlock("antimony_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(3.0f, 3.0f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> DEEPSLATE_ANTIMONY_ORE = registerBlock("deepslate_antimony_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(3.0f, 3.0f).requiresCorrectToolForDrops().sound(SoundType.DEEPSLATE)));
    public static final DeferredBlock<Block> NETHER_ANTIMONY_ORE = registerBlock("nether_antimony_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(3.0f, 3.0f).requiresCorrectToolForDrops().sound(SoundType.NETHERRACK)));
    public static final DeferredBlock<Block> END_ANTIMONY_ORE = registerBlock("end_antimony_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(3.0f, 3.0f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> RAW_ANTIMONY_BLOCK = registerBlock("raw_antimony_block",
            () -> new Block(BlockBehaviour.Properties.of().strength(3.0f, 3.0f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> ANTIMONY_BLOCK = registerBlock("antimony_block",
            () -> new Block(BlockBehaviour.Properties.of().strength(3.0f, 3.0f).requiresCorrectToolForDrops().sound(SoundType.METAL)));

    public static final DeferredBlock<Block> BISMUTH_ORE = registerBlock("bismuth_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(2.5f, 3.0f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> DEEPSLATE_BISMUTH_ORE = registerBlock("deepslate_bismuth_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(2.5f, 3.0f).requiresCorrectToolForDrops().sound(SoundType.DEEPSLATE)));
    public static final DeferredBlock<Block> NETHER_BISMUTH_ORE = registerBlock("nether_bismuth_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(2.5f, 3.0f).requiresCorrectToolForDrops().sound(SoundType.NETHERRACK)));
    public static final DeferredBlock<Block> END_BISMUTH_ORE = registerBlock("end_bismuth_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(2.5f, 3.0f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> RAW_BISMUTH_BLOCK = registerBlock("raw_bismuth_block",
            () -> new Block(BlockBehaviour.Properties.of().strength(2.5f, 3.0f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> BISMUTH_BLOCK = registerBlock("bismuth_block",
            () -> new Block(BlockBehaviour.Properties.of().strength(2.5f, 3.0f).requiresCorrectToolForDrops().sound(SoundType.METAL)));

    public static final DeferredBlock<Block> CHROMIUM_ORE = registerBlock("chromium_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(4.5f, 6.0f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> DEEPSLATE_CHROMIUM_ORE = registerBlock("deepslate_chromium_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(4.5f, 6.0f).requiresCorrectToolForDrops().sound(SoundType.DEEPSLATE)));
    public static final DeferredBlock<Block> NETHER_CHROMIUM_ORE = registerBlock("nether_chromium_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(4.5f, 6.0f).requiresCorrectToolForDrops().sound(SoundType.NETHERRACK)));
    public static final DeferredBlock<Block> END_CHROMIUM_ORE = registerBlock("end_chromium_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(4.5f, 6.0f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> RAW_CHROMIUM_BLOCK = registerBlock("raw_chromium_block",
            () -> new Block(BlockBehaviour.Properties.of().strength(4.5f, 6.0f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> CHROMIUM_BLOCK = registerBlock("chromium_block",
            () -> new Block(BlockBehaviour.Properties.of().strength(4.5f, 6.0f).requiresCorrectToolForDrops().sound(SoundType.METAL)));

    public static final DeferredBlock<Block> COBALT_ORE = registerBlock("cobalt_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(5.0f, 8.0f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> DEEPSLATE_COBALT_ORE = registerBlock("deepslate_cobalt_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(5.0f, 8.0f).requiresCorrectToolForDrops().sound(SoundType.DEEPSLATE)));
    public static final DeferredBlock<Block> NETHER_COBALT_ORE = registerBlock("nether_cobalt_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(5.0f, 8.0f).requiresCorrectToolForDrops().sound(SoundType.NETHERRACK)));
    public static final DeferredBlock<Block> END_COBALT_ORE = registerBlock("end_cobalt_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(5.0f, 8.0f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> RAW_COBALT_BLOCK = registerBlock("raw_cobalt_block",
            () -> new Block(BlockBehaviour.Properties.of().strength(5.0f, 8.0f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> COBALT_BLOCK = registerBlock("cobalt_block",
            () -> new Block(BlockBehaviour.Properties.of().strength(5.0f, 8.0f).requiresCorrectToolForDrops().sound(SoundType.METAL)));

    public static final DeferredBlock<Block> INDIUM_ORE = registerBlock("indium_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(3.0f, 4.0f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> DEEPSLATE_INDIUM_ORE = registerBlock("deepslate_indium_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(3.0f, 4.0f).requiresCorrectToolForDrops().sound(SoundType.DEEPSLATE)));
    public static final DeferredBlock<Block> NETHER_INDIUM_ORE = registerBlock("nether_indium_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(3.0f, 4.0f).requiresCorrectToolForDrops().sound(SoundType.NETHERRACK)));
    public static final DeferredBlock<Block> END_INDIUM_ORE = registerBlock("end_indium_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(3.0f, 4.0f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> RAW_INDIUM_BLOCK = registerBlock("raw_indium_block",
            () -> new Block(BlockBehaviour.Properties.of().strength(3.0f, 4.0f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> INDIUM_BLOCK = registerBlock("indium_block",
            () -> new Block(BlockBehaviour.Properties.of().strength(3.0f, 4.0f).requiresCorrectToolForDrops().sound(SoundType.METAL)));

    public static final DeferredBlock<Block> IRIDIUM_ORE = registerBlock("iridium_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(12.0f, 1200.0f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> DEEPSLATE_IRIDIUM_ORE = registerBlock("deepslate_iridium_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(12.0f, 1200.0f).requiresCorrectToolForDrops().sound(SoundType.DEEPSLATE)));
    public static final DeferredBlock<Block> NETHER_IRIDIUM_ORE = registerBlock("nether_iridium_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(12.0f, 1200.0f).requiresCorrectToolForDrops().sound(SoundType.NETHERRACK)));
    public static final DeferredBlock<Block> END_IRIDIUM_ORE = registerBlock("end_iridium_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(12.0f, 1200.0f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> RAW_IRIDIUM_BLOCK = registerBlock("raw_iridium_block",
            () -> new Block(BlockBehaviour.Properties.of().strength(12.0f, 1200.0f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> IRIDIUM_BLOCK = registerBlock("iridium_block",
            () -> new Block(BlockBehaviour.Properties.of().strength(12.0f, 1200.0f).requiresCorrectToolForDrops().sound(SoundType.METAL)));

    public static final DeferredBlock<Block> LEAD_ORE = registerBlock("lead_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(4.0f, 6.0f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> DEEPSLATE_LEAD_ORE = registerBlock("deepslate_lead_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(4.0f, 6.0f).requiresCorrectToolForDrops().sound(SoundType.DEEPSLATE)));
    public static final DeferredBlock<Block> NETHER_LEAD_ORE = registerBlock("nether_lead_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(4.0f, 6.0f).requiresCorrectToolForDrops().sound(SoundType.NETHERRACK)));
    public static final DeferredBlock<Block> END_LEAD_ORE = registerBlock("end_lead_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(4.0f, 6.0f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> RAW_LEAD_BLOCK = registerBlock("raw_lead_block",
            () -> new Block(BlockBehaviour.Properties.of().strength(4.0f, 6.0f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> LEAD_BLOCK = registerBlock("lead_block",
            () -> new Block(BlockBehaviour.Properties.of().strength(4.0f, 6.0f).requiresCorrectToolForDrops().sound(SoundType.METAL)));

    public static final DeferredBlock<Block> LITHIUM_ORE = registerBlock("lithium_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(2.0f, 2.0f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> DEEPSLATE_LITHIUM_ORE = registerBlock("deepslate_lithium_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(2.0f, 2.0f).requiresCorrectToolForDrops().sound(SoundType.DEEPSLATE)));
    public static final DeferredBlock<Block> NETHER_LITHIUM_ORE = registerBlock("nether_lithium_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(2.0f, 2.0f).requiresCorrectToolForDrops().sound(SoundType.NETHERRACK)));
    public static final DeferredBlock<Block> END_LITHIUM_ORE = registerBlock("end_lithium_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(2.0f, 2.0f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> RAW_LITHIUM_BLOCK = registerBlock("raw_lithium_block",
            () -> new Block(BlockBehaviour.Properties.of().strength(2.0f, 2.0f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> LITHIUM_BLOCK = registerBlock("lithium_block",
            () -> new Block(BlockBehaviour.Properties.of().strength(2.0f, 2.0f).requiresCorrectToolForDrops().sound(SoundType.METAL)));

    public static final DeferredBlock<Block> MAGNESIUM_ORE = registerBlock("magnesium_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(2.5f, 3.0f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> DEEPSLATE_MAGNESIUM_ORE = registerBlock("deepslate_magnesium_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(2.5f, 3.0f).requiresCorrectToolForDrops().sound(SoundType.DEEPSLATE)));
    public static final DeferredBlock<Block> NETHER_MAGNESIUM_ORE = registerBlock("nether_magnesium_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(2.5f, 3.0f).requiresCorrectToolForDrops().sound(SoundType.NETHERRACK)));
    public static final DeferredBlock<Block> END_MAGNESIUM_ORE = registerBlock("end_magnesium_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(2.5f, 3.0f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> RAW_MAGNESIUM_BLOCK = registerBlock("raw_magnesium_block",
            () -> new Block(BlockBehaviour.Properties.of().strength(2.5f, 3.0f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> MAGNESIUM_BLOCK = registerBlock("magnesium_block",
            () -> new Block(BlockBehaviour.Properties.of().strength(2.5f, 3.0f).requiresCorrectToolForDrops().sound(SoundType.METAL)));

    public static final DeferredBlock<Block> MANGANESE_ORE = registerBlock("manganese_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(4.0f, 5.0f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> DEEPSLATE_MANGANESE_ORE = registerBlock("deepslate_manganese_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(4.0f, 5.0f).requiresCorrectToolForDrops().sound(SoundType.DEEPSLATE)));
    public static final DeferredBlock<Block> NETHER_MANGANESE_ORE = registerBlock("nether_manganese_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(4.0f, 5.0f).requiresCorrectToolForDrops().sound(SoundType.NETHERRACK)));
    public static final DeferredBlock<Block> END_MANGANESE_ORE = registerBlock("end_manganese_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(4.0f, 5.0f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> RAW_MANGANESE_BLOCK = registerBlock("raw_manganese_block",
            () -> new Block(BlockBehaviour.Properties.of().strength(4.0f, 5.0f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> MANGANESE_BLOCK = registerBlock("manganese_block",
            () -> new Block(BlockBehaviour.Properties.of().strength(4.0f, 5.0f).requiresCorrectToolForDrops().sound(SoundType.METAL)));

    public static final DeferredBlock<Block> NICKEL_ORE = registerBlock("nickel_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(4.0f, 6.0f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> DEEPSLATE_NICKEL_ORE = registerBlock("deepslate_nickel_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(4.0f, 6.0f).requiresCorrectToolForDrops().sound(SoundType.DEEPSLATE)));
    public static final DeferredBlock<Block> NETHER_NICKEL_ORE = registerBlock("nether_nickel_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(4.0f, 6.0f).requiresCorrectToolForDrops().sound(SoundType.NETHERRACK)));
    public static final DeferredBlock<Block> END_NICKEL_ORE = registerBlock("end_nickel_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(4.0f, 6.0f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> RAW_NICKEL_BLOCK = registerBlock("raw_nickel_block",
            () -> new Block(BlockBehaviour.Properties.of().strength(4.0f, 6.0f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> NICKEL_BLOCK = registerBlock("nickel_block",
            () -> new Block(BlockBehaviour.Properties.of().strength(4.0f, 6.0f).requiresCorrectToolForDrops().sound(SoundType.METAL)));

    public static final DeferredBlock<Block> OSMIUM_ORE = registerBlock("osmium_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(5.0f, 10.0f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> DEEPSLATE_OSMIUM_ORE = registerBlock("deepslate_osmium_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(5.0f, 10.0f).requiresCorrectToolForDrops().sound(SoundType.DEEPSLATE)));
    public static final DeferredBlock<Block> NETHER_OSMIUM_ORE = registerBlock("nether_osmium_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(5.0f, 10.0f).requiresCorrectToolForDrops().sound(SoundType.NETHERRACK)));
    public static final DeferredBlock<Block> END_OSMIUM_ORE = registerBlock("end_osmium_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(5.0f, 10.0f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> RAW_OSMIUM_BLOCK = registerBlock("raw_osmium_block",
            () -> new Block(BlockBehaviour.Properties.of().strength(5.0f, 10.0f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> OSMIUM_BLOCK = registerBlock("osmium_block",
            () -> new Block(BlockBehaviour.Properties.of().strength(5.0f, 10.0f).requiresCorrectToolForDrops().sound(SoundType.METAL)));

    public static final DeferredBlock<Block> PLATINUM_ORE = registerBlock("platinum_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(5.0f, 6.0f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> DEEPSLATE_PLATINUM_ORE = registerBlock("deepslate_platinum_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(5.0f, 6.0f).requiresCorrectToolForDrops().sound(SoundType.DEEPSLATE)));
    public static final DeferredBlock<Block> NETHER_PLATINUM_ORE = registerBlock("nether_platinum_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(5.0f, 6.0f).requiresCorrectToolForDrops().sound(SoundType.NETHERRACK)));
    public static final DeferredBlock<Block> END_PLATINUM_ORE = registerBlock("end_platinum_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(5.0f, 6.0f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> RAW_PLATINUM_BLOCK = registerBlock("raw_platinum_block",
            () -> new Block(BlockBehaviour.Properties.of().strength(5.0f, 6.0f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> PLATINUM_BLOCK = registerBlock("platinum_block",
            () -> new Block(BlockBehaviour.Properties.of().strength(5.0f, 6.0f).requiresCorrectToolForDrops().sound(SoundType.METAL)));

    // TODO: Add radioactive gameplay effects for plutonium and radium; their CSV entries describe radiation hazards.
    public static final DeferredBlock<Block> PLUTONIUM_BLOCK = registerBlock("plutonium_block",
            () -> new Block(BlockBehaviour.Properties.of().strength(6.0f, 8.0f).requiresCorrectToolForDrops().sound(SoundType.METAL)));

    public static final DeferredBlock<Block> POLONIUM_BLOCK = registerBlock("polonium_block",
            () -> new Block(BlockBehaviour.Properties.of().strength(5.0f, 6.0f).requiresCorrectToolForDrops().sound(SoundType.METAL)));

    public static final DeferredBlock<Block> PROMETHIUM_ORE = registerBlock("promethium_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(4.5f, 6.0f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> DEEPSLATE_PROMETHIUM_ORE = registerBlock("deepslate_promethium_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(4.5f, 6.0f).requiresCorrectToolForDrops().sound(SoundType.DEEPSLATE)));
    public static final DeferredBlock<Block> NETHER_PROMETHIUM_ORE = registerBlock("nether_promethium_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(4.5f, 6.0f).requiresCorrectToolForDrops().sound(SoundType.NETHERRACK)));
    public static final DeferredBlock<Block> END_PROMETHIUM_ORE = registerBlock("end_promethium_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(4.5f, 6.0f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> RAW_PROMETHIUM_BLOCK = registerBlock("raw_promethium_block",
            () -> new Block(BlockBehaviour.Properties.of().strength(4.5f, 6.0f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> PROMETHIUM_BLOCK = registerBlock("promethium_block",
            () -> new Block(BlockBehaviour.Properties.of().strength(4.5f, 6.0f).requiresCorrectToolForDrops().sound(SoundType.METAL)));

    public static final DeferredBlock<Block> RADIUM_ORE = registerBlock("radium_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(4.0f, 5.0f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> DEEPSLATE_RADIUM_ORE = registerBlock("deepslate_radium_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(4.0f, 5.0f).requiresCorrectToolForDrops().sound(SoundType.DEEPSLATE)));
    public static final DeferredBlock<Block> NETHER_RADIUM_ORE = registerBlock("nether_radium_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(4.0f, 5.0f).requiresCorrectToolForDrops().sound(SoundType.NETHERRACK)));
    public static final DeferredBlock<Block> END_RADIUM_ORE = registerBlock("end_radium_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(4.0f, 5.0f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> RAW_RADIUM_BLOCK = registerBlock("raw_radium_block",
            () -> new Block(BlockBehaviour.Properties.of().strength(4.0f, 5.0f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> RADIUM_BLOCK = registerBlock("radium_block",
            () -> new Block(BlockBehaviour.Properties.of().strength(4.0f, 5.0f).requiresCorrectToolForDrops().sound(SoundType.METAL)));

    public static final DeferredBlock<Block> RHODIUM_ORE = registerBlock("rhodium_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(7.0f, 12.0f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> DEEPSLATE_RHODIUM_ORE = registerBlock("deepslate_rhodium_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(7.0f, 12.0f).requiresCorrectToolForDrops().sound(SoundType.DEEPSLATE)));
    public static final DeferredBlock<Block> NETHER_RHODIUM_ORE = registerBlock("nether_rhodium_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(7.0f, 12.0f).requiresCorrectToolForDrops().sound(SoundType.NETHERRACK)));
    public static final DeferredBlock<Block> END_RHODIUM_ORE = registerBlock("end_rhodium_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(7.0f, 12.0f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> RAW_RHODIUM_BLOCK = registerBlock("raw_rhodium_block",
            () -> new Block(BlockBehaviour.Properties.of().strength(7.0f, 12.0f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> RHODIUM_BLOCK = registerBlock("rhodium_block",
            () -> new Block(BlockBehaviour.Properties.of().strength(7.0f, 12.0f).requiresCorrectToolForDrops().sound(SoundType.METAL)));

    public static final DeferredBlock<Block> SILVER_ORE = registerBlock("silver_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(3.5f, 6.0f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> DEEPSLATE_SILVER_ORE = registerBlock("deepslate_silver_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(3.5f, 6.0f).requiresCorrectToolForDrops().sound(SoundType.DEEPSLATE)));
    public static final DeferredBlock<Block> NETHER_SILVER_ORE = registerBlock("nether_silver_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(3.5f, 6.0f).requiresCorrectToolForDrops().sound(SoundType.NETHERRACK)));
    public static final DeferredBlock<Block> END_SILVER_ORE = registerBlock("end_silver_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(3.5f, 6.0f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> RAW_SILVER_BLOCK = registerBlock("raw_silver_block",
            () -> new Block(BlockBehaviour.Properties.of().strength(3.5f, 6.0f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> SILVER_BLOCK = registerBlock("silver_block",
            () -> new Block(BlockBehaviour.Properties.of().strength(3.5f, 6.0f).requiresCorrectToolForDrops().sound(SoundType.METAL)));

    public static final DeferredBlock<Block> TANTALUM_ORE = registerBlock("tantalum_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(6.0f, 10.0f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> DEEPSLATE_TANTALUM_ORE = registerBlock("deepslate_tantalum_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(6.0f, 10.0f).requiresCorrectToolForDrops().sound(SoundType.DEEPSLATE)));
    public static final DeferredBlock<Block> NETHER_TANTALUM_ORE = registerBlock("nether_tantalum_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(6.0f, 10.0f).requiresCorrectToolForDrops().sound(SoundType.NETHERRACK)));
    public static final DeferredBlock<Block> END_TANTALUM_ORE = registerBlock("end_tantalum_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(6.0f, 10.0f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> RAW_TANTALUM_BLOCK = registerBlock("raw_tantalum_block",
            () -> new Block(BlockBehaviour.Properties.of().strength(6.0f, 10.0f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> TANTALUM_BLOCK = registerBlock("tantalum_block",
            () -> new Block(BlockBehaviour.Properties.of().strength(6.0f, 10.0f).requiresCorrectToolForDrops().sound(SoundType.METAL)));

    public static final DeferredBlock<Block> THORIUM_ORE = registerBlock("thorium_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(4.5f, 6.0f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> DEEPSLATE_THORIUM_ORE = registerBlock("deepslate_thorium_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(4.5f, 6.0f).requiresCorrectToolForDrops().sound(SoundType.DEEPSLATE)));
    public static final DeferredBlock<Block> NETHER_THORIUM_ORE = registerBlock("nether_thorium_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(4.5f, 6.0f).requiresCorrectToolForDrops().sound(SoundType.NETHERRACK)));
    public static final DeferredBlock<Block> END_THORIUM_ORE = registerBlock("end_thorium_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(4.5f, 6.0f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> RAW_THORIUM_BLOCK = registerBlock("raw_thorium_block",
            () -> new Block(BlockBehaviour.Properties.of().strength(4.5f, 6.0f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> THORIUM_BLOCK = registerBlock("thorium_block",
            () -> new Block(BlockBehaviour.Properties.of().strength(4.5f, 6.0f).requiresCorrectToolForDrops().sound(SoundType.METAL)));

    public static final DeferredBlock<Block> TIN_ORE = registerBlock("tin_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(3.0f, 4.0f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> DEEPSLATE_TIN_ORE = registerBlock("deepslate_tin_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(4.5f, 6.0f).requiresCorrectToolForDrops().sound(SoundType.DEEPSLATE)));
    public static final DeferredBlock<Block> NETHER_TIN_ORE = registerBlock("nether_tin_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(3.0f, 4.0f).requiresCorrectToolForDrops().sound(SoundType.NETHERRACK)));
    public static final DeferredBlock<Block> END_TIN_ORE = registerBlock("end_tin_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(3.0f, 4.0f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> RAW_TIN_BLOCK = registerBlock("raw_tin_block",
            () -> new Block(BlockBehaviour.Properties.of().strength(4.0f, 6.0f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> TIN_BLOCK = registerBlock("tin_block",
            () -> new Block(BlockBehaviour.Properties.of().strength(3.0f, 6.0f).requiresCorrectToolForDrops().sound(SoundType.METAL)));

    public static final DeferredBlock<Block> TITANIUM_ORE = registerBlock("titanium_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(6.5f, 12.0f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> DEEPSLATE_TITANIUM_ORE = registerBlock("deepslate_titanium_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(6.5f, 12.0f).requiresCorrectToolForDrops().sound(SoundType.DEEPSLATE)));
    public static final DeferredBlock<Block> NETHER_TITANIUM_ORE = registerBlock("nether_titanium_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(6.5f, 12.0f).requiresCorrectToolForDrops().sound(SoundType.NETHERRACK)));
    public static final DeferredBlock<Block> END_TITANIUM_ORE = registerBlock("end_titanium_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(6.5f, 12.0f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> RAW_TITANIUM_BLOCK = registerBlock("raw_titanium_block",
            () -> new Block(BlockBehaviour.Properties.of().strength(6.5f, 12.0f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> TITANIUM_BLOCK = registerBlock("titanium_block",
            () -> new Block(BlockBehaviour.Properties.of().strength(6.5f, 12.0f).requiresCorrectToolForDrops().sound(SoundType.METAL)));

    public static final DeferredBlock<Block> TUNGSTEN_ORE = registerBlock("tungsten_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(8.0f, 18.0f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> DEEPSLATE_TUNGSTEN_ORE = registerBlock("deepslate_tungsten_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(8.0f, 18.0f).requiresCorrectToolForDrops().sound(SoundType.DEEPSLATE)));
    public static final DeferredBlock<Block> NETHER_TUNGSTEN_ORE = registerBlock("nether_tungsten_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(8.0f, 18.0f).requiresCorrectToolForDrops().sound(SoundType.NETHERRACK)));
    public static final DeferredBlock<Block> END_TUNGSTEN_ORE = registerBlock("end_tungsten_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(8.0f, 18.0f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> RAW_TUNGSTEN_BLOCK = registerBlock("raw_tungsten_block",
            () -> new Block(BlockBehaviour.Properties.of().strength(8.0f, 18.0f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> TUNGSTEN_BLOCK = registerBlock("tungsten_block",
            () -> new Block(BlockBehaviour.Properties.of().strength(8.0f, 18.0f).requiresCorrectToolForDrops().sound(SoundType.METAL)));

    // TODO: Add uranium radioactive effects when radioactive gameplay is implemented.
    public static final DeferredBlock<Block> URANIUM_ORE = registerBlock("uranium_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(5.0f, 6.0f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> DEEPSLATE_URANIUM_ORE = registerBlock("deepslate_uranium_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(5.0f, 6.0f).requiresCorrectToolForDrops().sound(SoundType.DEEPSLATE)));
    public static final DeferredBlock<Block> NETHER_URANIUM_ORE = registerBlock("nether_uranium_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(5.0f, 6.0f).requiresCorrectToolForDrops().sound(SoundType.NETHERRACK)));
    public static final DeferredBlock<Block> END_URANIUM_ORE = registerBlock("end_uranium_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(5.0f, 6.0f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> RAW_URANIUM_BLOCK = registerBlock("raw_uranium_block",
            () -> new Block(BlockBehaviour.Properties.of().strength(5.0f, 6.0f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> URANIUM_BLOCK = registerBlock("uranium_block",
            () -> new Block(BlockBehaviour.Properties.of().strength(5.0f, 6.0f).requiresCorrectToolForDrops().sound(SoundType.METAL)));

    public static final DeferredBlock<Block> ZINC_ORE = registerBlock("zinc_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(3.0f, 4.0f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> DEEPSLATE_ZINC_ORE = registerBlock("deepslate_zinc_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(3.0f, 4.0f).requiresCorrectToolForDrops().sound(SoundType.DEEPSLATE)));
    public static final DeferredBlock<Block> NETHER_ZINC_ORE = registerBlock("nether_zinc_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(3.0f, 4.0f).requiresCorrectToolForDrops().sound(SoundType.NETHERRACK)));
    public static final DeferredBlock<Block> END_ZINC_ORE = registerBlock("end_zinc_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(3.0f, 4.0f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> RAW_ZINC_BLOCK = registerBlock("raw_zinc_block",
            () -> new Block(BlockBehaviour.Properties.of().strength(3.0f, 4.0f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> ZINC_BLOCK = registerBlock("zinc_block",
            () -> new Block(BlockBehaviour.Properties.of().strength(3.0f, 4.0f).requiresCorrectToolForDrops().sound(SoundType.METAL)));

    public static final DeferredBlock<Block> ZIRCONIUM_ORE = registerBlock("zirconium_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(4.5f, 6.0f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> DEEPSLATE_ZIRCONIUM_ORE = registerBlock("deepslate_zirconium_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(4.5f, 6.0f).requiresCorrectToolForDrops().sound(SoundType.DEEPSLATE)));
    public static final DeferredBlock<Block> NETHER_ZIRCONIUM_ORE = registerBlock("nether_zirconium_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(4.5f, 6.0f).requiresCorrectToolForDrops().sound(SoundType.NETHERRACK)));
    public static final DeferredBlock<Block> END_ZIRCONIUM_ORE = registerBlock("end_zirconium_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(4.5f, 6.0f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> RAW_ZIRCONIUM_BLOCK = registerBlock("raw_zirconium_block",
            () -> new Block(BlockBehaviour.Properties.of().strength(4.5f, 6.0f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> ZIRCONIUM_BLOCK = registerBlock("zirconium_block",
            () -> new Block(BlockBehaviour.Properties.of().strength(4.5f, 6.0f).requiresCorrectToolForDrops().sound(SoundType.METAL)));

    public static final Map<String, GemBlocks> GEMS = registerGemBlocks();
    public static final Map<String, MysticalMetalBlocks> MYSTICAL_METALS = registerMysticalMetals();
    public static final Map<String, DeferredBlock<Block>> ALLOYS = registerAlloyBlocks();

    private ModBlocks(){
    }

    private static Map<String, GemBlocks> registerGemBlocks() {
        Map<String, GemBlocks> gems = new LinkedHashMap<>();
        for (GemMaterials.Gem gem : GemMaterials.ALL) {
            Map<String, DeferredBlock<Block>> ores = new LinkedHashMap<>();
            if (gem.oreBearing()) {
                ores.put("ore", registerGemBlock(gem, gem.id() + "_ore", SoundType.STONE));
                ores.put("deepslate_ore", registerGemBlock(gem, "deepslate_" + gem.id() + "_ore", SoundType.DEEPSLATE));
                ores.put("nether_ore", registerGemBlock(gem, "nether_" + gem.id() + "_ore", SoundType.NETHERRACK));
                ores.put("end_ore", registerGemBlock(gem, "end_" + gem.id() + "_ore", SoundType.STONE));
            }
            DeferredBlock<Block> storage = registerGemBlock(gem, gem.id() + "_block", SoundType.METAL);
            gems.put(gem.id(), new GemBlocks(Collections.unmodifiableMap(ores), storage));
        }
        return Collections.unmodifiableMap(gems);
    }

    private static DeferredBlock<Block> registerGemBlock(GemMaterials.Gem gem, String name, SoundType sound) {
        return registerBlock(name, () -> new Block(BlockBehaviour.Properties.of()
                .strength(gem.hardness(), gem.blastResistance())
                .requiresCorrectToolForDrops()
                .sound(sound)));
    }

    public record GemBlocks(Map<String, DeferredBlock<Block>> ores, DeferredBlock<Block> storage) {
    }

    private static Map<String, MysticalMetalBlocks> registerMysticalMetals() {
        Map<String, MysticalMetalBlocks> metals = new LinkedHashMap<>();
        for (MysticalMetals.Metal metal : MysticalMetals.ALL) {
            Map<String, DeferredBlock<Block>> ores = new LinkedHashMap<>();
            Optional<DeferredBlock<Block>> rawStorage = Optional.empty();
            if (metal.oreBearing()) {
                ores.put("ore", registerMysticalMetalBlock(metal, metal.id() + "_ore", SoundType.STONE));
                ores.put("deepslate_ore", registerMysticalMetalBlock(metal, "deepslate_" + metal.id() + "_ore", SoundType.DEEPSLATE));
                ores.put("nether_ore", registerMysticalMetalBlock(metal, "nether_" + metal.id() + "_ore", SoundType.NETHERRACK));
                ores.put("end_ore", registerMysticalMetalBlock(metal, "end_" + metal.id() + "_ore", SoundType.STONE));
                rawStorage = Optional.of(registerMysticalMetalBlock(metal, "raw_" + metal.id() + "_block", SoundType.METAL));
            }
            DeferredBlock<Block> storage = registerMysticalMetalBlock(metal, metal.id() + "_block", SoundType.METAL);
            metals.put(metal.id(), new MysticalMetalBlocks(
                    Collections.unmodifiableMap(ores),
                    storage,
                    rawStorage
            ));
        }
        return Collections.unmodifiableMap(metals);
    }

    private static DeferredBlock<Block> registerMysticalMetalBlock(
            MysticalMetals.Metal metal,
            String name,
            SoundType sound
    ) {
        return registerBlock(name, () -> new Block(BlockBehaviour.Properties.of()
                .strength(metal.hardness(), metal.blastResistance())
                .requiresCorrectToolForDrops()
                .sound(sound)));
    }

    public record MysticalMetalBlocks(
            Map<String, DeferredBlock<Block>> ores,
            DeferredBlock<Block> storage,
            Optional<DeferredBlock<Block>> rawStorage
    ) {
    }

    private static Map<String, DeferredBlock<Block>> registerAlloyBlocks() {
        Map<String, DeferredBlock<Block>> alloys = new LinkedHashMap<>();
        for (AlloyMaterials.Alloy alloy : AlloyMaterials.ALL) {
            DeferredBlock<Block> storage = registerBlock(
                    alloy.id() + "_block",
                    () -> {
                        BlockBehaviour.Properties properties = BlockBehaviour.Properties.of()
                                .strength(alloy.hardness(), alloy.blastResistance())
                                .requiresCorrectToolForDrops()
                                .sound(SoundType.METAL);
                        if (alloy.lightLevel() > 0) {
                            properties.lightLevel(state -> alloy.lightLevel());
                        }
                        return new Block(properties);
                    },
                    alloyItemProperties(alloy.rarity(), alloy.fireResistant())
            );
            alloys.put(alloy.id(), storage);
        }
        return Collections.unmodifiableMap(alloys);
    }

    private static Item.Properties alloyItemProperties(Rarity rarity, boolean fireResistant) {
        Item.Properties properties = new Item.Properties().rarity(rarity);
        if (fireResistant) {
            properties.fireResistant();
        }
        return properties;
    }

    private static <T extends Block> DeferredBlock<T> registerBlock(String name, java.util.function.Supplier<T> supplier) {
        return registerBlock(name, supplier, new Item.Properties());
    }

    private static <T extends Block> DeferredBlock<T> registerBlock(
            String name,
            java.util.function.Supplier<T> supplier,
            Item.Properties itemProperties
    ) {
        DeferredBlock<T> registered = BLOCKS.register(name, supplier);
        ModItems.ITEMS.register(name, () -> new BlockItem(registered.get(), itemProperties));
        return registered;
    }

    public static void register(IEventBus modEventBus) {
        BLOCKS.register(modEventBus);
    }
}
