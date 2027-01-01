package com.theredinventor.minerology;

import com.mojang.logging.LogUtils;
import com.theredinventor.minerology.config.ModConfig;
import com.theredinventor.minerology.registry.ModBlocks;
import com.theredinventor.minerology.registry.ModBiomeModifierSerializers;
import com.theredinventor.minerology.registry.ModCreativeModeTabs;
import com.theredinventor.minerology.registry.ModEffects;
import com.theredinventor.minerology.registry.ModItems;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import org.slf4j.Logger;

@Mod(Minerology.MODID)
public final class Minerology {

    public static final String MODID = "minerology";
    public static final Logger LOGGER = LogUtils.getLogger();

    public Minerology(IEventBus modEventBus, ModContainer modContainer) {
        // Register deferred registries on the mod event bus.
        ModBlocks.register(modEventBus);
        ModItems.register(modEventBus);
        ModEffects.MOB_EFFECTS.register(modEventBus);
        ModBiomeModifierSerializers.BIOME_MODIFIER_SERIALIZERS.register(modEventBus);
        ModCreativeModeTabs.CREATIVE_MODE_TABS.register(modEventBus);
        modContainer.registerConfig(net.neoforged.fml.config.ModConfig.Type.COMMON, ModConfig.SPEC);

        // Common lifecycle hook.
        modEventBus.addListener(this::commonSetup);

        // Keep ModContainer referenced for future config registration (e.g., ModConfigSpec).
        var unusedContainer = modContainer;
    }

    private void commonSetup(final FMLCommonSetupEvent event) {
        event.enqueueWork(() -> {
            // Common setup tasks go here.
        });
    }
}