package com.theredinventor.minerology.registry;

import com.theredinventor.minerology.Minerology;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Minerology.MODID);
    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> MINERLOGY_TAB =
            CREATIVE_MODE_TABS.register("minerology", () -> CreativeModeTab.builder()
                    .title(Component.translatable("creativetab." + Minerology.MODID + ".minerology"))
                    .icon(() -> new ItemStack(ModBlocks.METALS.get("tin").storage().get()))
                    .displayItems((parameters, output) -> {
                        ModItems.ITEMS.getEntries().forEach(itemHolder -> output.accept(itemHolder.get()));
                    })
                    .build());
    private ModCreativeModeTabs() {}
}
