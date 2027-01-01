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

    public static final Map<String, MetalBlocks> METALS = registerMetals();
    public static final Map<String, GemBlocks> GEMS = registerGemBlocks();
    public static final Map<String, MysticalMetalBlocks> MYSTICAL_METALS = registerMysticalMetals();
    public static final Map<String, DeferredBlock<Block>> ALLOYS = registerAlloyBlocks();

    private ModBlocks(){
    }

    private static Map<String, MetalBlocks> registerMetals() {
        Map<String, MetalBlocks> metals = new LinkedHashMap<>();
        for (MetalMaterials.Metal metal : MetalMaterials.ALL) {
            Map<String, DeferredBlock<Block>> ores = new LinkedHashMap<>();
            Optional<DeferredBlock<Block>> rawStorage = Optional.empty();
            if (metal.oreBearing()) {
                ores.put("ore", registerMetalBlock(metal.id() + "_ore", metal.oreStats(), SoundType.STONE));
                ores.put("deepslate_ore", registerMetalBlock("deepslate_" + metal.id() + "_ore", metal.deepslateOreStats(), SoundType.DEEPSLATE));
                ores.put("nether_ore", registerMetalBlock("nether_" + metal.id() + "_ore", metal.netherOreStats(), SoundType.NETHERRACK));
                ores.put("end_ore", registerMetalBlock("end_" + metal.id() + "_ore", metal.endOreStats(), SoundType.STONE));
                rawStorage = Optional.of(registerMetalBlock("raw_" + metal.id() + "_block", metal.rawStorageStats(), SoundType.METAL));
            }
            DeferredBlock<Block> storage = registerMetalBlock(metal.id() + "_block", metal.storageStats(), SoundType.METAL);
            metals.put(metal.id(), new MetalBlocks(Collections.unmodifiableMap(ores), rawStorage, storage));
        }
        return Collections.unmodifiableMap(metals);
    }

    private static DeferredBlock<Block> registerMetalBlock(String name, MetalMaterials.BlockStats stats, SoundType sound) {
        return registerBlock(name, () -> new Block(BlockBehaviour.Properties.of()
                .strength(stats.hardness(), stats.blastResistance())
                .requiresCorrectToolForDrops()
                .sound(sound)));
    }

    public record MetalBlocks(
            Map<String, DeferredBlock<Block>> ores,
            Optional<DeferredBlock<Block>> rawStorage,
            DeferredBlock<Block> storage
    ) {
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
