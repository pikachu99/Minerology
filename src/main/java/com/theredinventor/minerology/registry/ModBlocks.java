package com.theredinventor.minerology.registry;

import com.theredinventor.minerology.Minerology;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS =
            DeferredRegister.createBlocks(Minerology.MODID);

    public static final DeferredBlock<Block> TIN_ORE = registerBlock(
            "tin_ore",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(3.0f, 4.0f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)
            )
    );

    public static final DeferredBlock<Block> DEEPSLATE_TIN_ORE = registerBlock(
            "deepslate_tin_ore",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(4.5f, 6.0f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.DEEPSLATE)
            )
    );

    public static final DeferredBlock<Block> NETHER_TIN_ORE = registerBlock(
            "nether_tin_ore",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(3.0f, 4.0f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.NETHERRACK)
            )
    );

    public static final DeferredBlock<Block> END_TIN_ORE = registerBlock("end_tin_ore",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(3.0f, 4.0f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)
            )
    );

    public static final DeferredBlock<Block> RAW_TIN_BLOCK = registerBlock(
            "raw_tin_block",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(4.0f, 6.0f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.METAL)
            )
    );

    public static final DeferredBlock<Block> TIN_BLOCK = registerBlock(
            "tin_block",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(3.0f, 6.0f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.METAL)
            )
    );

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

    private ModBlocks(){
    }

    private static <T extends Block> DeferredBlock<T> registerBlock(String name, java.util.function.Supplier<T> supplier) {
        DeferredBlock<T> registered = BLOCKS.register(name, supplier);
        ModItems.ITEMS.register(name, () -> new BlockItem(registered.get(), new Item.Properties()));
        return registered;
    }

    public static void register(IEventBus modEventBus) {
        BLOCKS.register(modEventBus);
    }
}
