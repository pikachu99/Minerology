package com.theredinventor.minerology.registry;

import com.theredinventor.minerology.Minerology;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Minerology.MODID);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> METALS =
            CREATIVE_MODE_TABS.register("metals", () -> CreativeModeTab.builder()
                    .title(Component.translatable("creativetab." + Minerology.MODID + ".metals"))
                    .icon(() -> new ItemStack(ModBlocks.METALS.get("tin").storage().get()))
                    .displayItems((parameters, output) -> addMetals(output))
                    .build());

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> GEMS_MYSTICAL =
            CREATIVE_MODE_TABS.register("gems_mystical", () -> CreativeModeTab.builder()
                    .title(Component.translatable("creativetab." + Minerology.MODID + ".gems_mystical"))
                    .icon(() -> new ItemStack(ModItems.GEMS.get("pearl").get()))
                    .withTabsBefore(tabId("metals"))
                    .displayItems((parameters, output) -> addGemsAndMysticalMetals(output))
                    .build());

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> ALLOYS =
            CREATIVE_MODE_TABS.register("alloys", () -> CreativeModeTab.builder()
                    .title(Component.translatable("creativetab." + Minerology.MODID + ".alloys"))
                    .icon(() -> new ItemStack(Items.IRON_INGOT))
                    .withTabsBefore(tabId("gems_mystical"))
                    .displayItems((parameters, output) -> {
                        for (AlloyMaterials.Alloy alloy : AlloyMaterials.ALL) {
                            output.accept(ModItems.ALLOYS.get(alloy.id()).get());
                            output.accept(ModBlocks.ALLOYS.get(alloy.id()).get());
                        }
                    })
                    .build());

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> COMPONENTS =
            CREATIVE_MODE_TABS.register("components", () -> CreativeModeTab.builder()
                    .title(Component.translatable("creativetab." + Minerology.MODID + ".components"))
                    .icon(() -> new ItemStack(Items.IRON_NUGGET))
                    .withTabsBefore(tabId("alloys"))
                    .displayItems((parameters, output) ->
                            ComponentMaterials.ALL.forEach(component ->
                                    output.accept(ModItems.COMPONENTS.get(component.id()).get())))
                    .build());

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> GEAR =
            CREATIVE_MODE_TABS.register("gear", () -> CreativeModeTab.builder()
                    .title(Component.translatable("creativetab." + Minerology.MODID + ".gear"))
                    .icon(() -> new ItemStack(Items.IRON_SWORD))
                    .withTabsBefore(tabId("components"))
                    .displayItems((parameters, output) -> {
                    })
                    .build());

    private ModCreativeModeTabs() {
    }

    private static void addMetals(CreativeModeTab.Output output) {
        for (MetalMaterials.Metal metal : MetalMaterials.ALL) {
            ModBlocks.MetalBlocks blocks = ModBlocks.METALS.get(metal.id());
            ModItems.MetalItems items = ModItems.METALS.get(metal.id());
            if (metal.oreBearing()) {
                blocks.ores().values().forEach(ore -> output.accept(ore.get()));
                output.accept(items.raw().orElseThrow().get());
            }
            output.accept(items.ingot().get());
            blocks.rawStorage().ifPresent(rawStorage -> output.accept(rawStorage.get()));
            output.accept(blocks.storage().get());
        }
    }

    private static void addGemsAndMysticalMetals(CreativeModeTab.Output output) {
        for (GemMaterials.Gem gem : GemMaterials.ALL) {
            ModBlocks.GemBlocks blocks = ModBlocks.GEMS.get(gem.id());
            output.accept(ModItems.GEMS.get(gem.id()).get());
            blocks.ores().values().forEach(ore -> output.accept(ore.get()));
            output.accept(blocks.storage().get());
        }

        for (MysticalMetals.Metal metal : MysticalMetals.ALL) {
            ModBlocks.MysticalMetalBlocks blocks = ModBlocks.MYSTICAL_METALS.get(metal.id());
            ModItems.MysticalMetalItems items = ModItems.MYSTICAL_METALS.get(metal.id());
            if (metal.oreBearing()) {
                blocks.ores().values().forEach(ore -> output.accept(ore.get()));
                output.accept(items.raw().orElseThrow().get());
            }
            output.accept(items.ingot().get());
            blocks.rawStorage().ifPresent(rawStorage -> output.accept(rawStorage.get()));
            output.accept(blocks.storage().get());
        }
    }

    private static ResourceLocation tabId(String path) {
        return ResourceLocation.fromNamespaceAndPath(Minerology.MODID, path);
    }
}
