package com.theredinventor.minerology.datagen;

import com.theredinventor.minerology.Minerology;
import com.theredinventor.minerology.worldgen.ModBiomeModifiers;
import com.theredinventor.minerology.worldgen.ModConfiguredFeatures;
import com.theredinventor.minerology.worldgen.ModDamageTypes;
import com.theredinventor.minerology.worldgen.ModPlacedFeatures;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.data.DatapackBuiltinEntriesProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.Set;
import java.util.concurrent.CompletableFuture;

@EventBusSubscriber(modid = Minerology.MODID)
public final class DataGenerators {

    private DataGenerators() {
    }

    @SubscribeEvent
    public static void gatherData(GatherDataEvent event) {
        DataGenerator generator = event.getGenerator();
        PackOutput packOutput = generator.getPackOutput();
        ExistingFileHelper existingFileHelper = event.getExistingFileHelper();
        CompletableFuture<HolderLookup.Provider> lookupProvider = event.getLookupProvider();

        // 1. Datapack builtin entries (worldgen, configured/placed features, biome modifiers, dimensions, damage types).
        RegistrySetBuilder registryBuilder = new RegistrySetBuilder();
        registryBuilder
                .add(Registries.DAMAGE_TYPE, ModDamageTypes::bootstrap)
                .add(Registries.CONFIGURED_FEATURE, ModConfiguredFeatures::bootstrap)
                .add(Registries.PLACED_FEATURE, ModPlacedFeatures::bootstrap)
                .add(NeoForgeRegistries.Keys.BIOME_MODIFIERS, ModBiomeModifiers::bootstrap);
            DatapackBuiltinEntriesProvider datapackProvider = generator.addProvider(
                event.includeServer(),
                new DatapackBuiltinEntriesProvider(
                        packOutput,
                        lookupProvider,
                        registryBuilder,
                        Set.of(Minerology.MODID)
                )
            );
        CompletableFuture<HolderLookup.Provider> datapackLookupProvider = datapackProvider.getRegistryProvider();

        // 2. Server-side providers (recipes, loot tables, block/item/dimension tags).
            ModBlockTagsProvider blockTagsProvider = generator.addProvider(
                    event.includeServer(), new ModBlockTagsProvider(
                        packOutput,
                        lookupProvider,
                        existingFileHelper
            ));
            generator.addProvider(event.includeServer(), new ModItemTagsProvider(
                    packOutput,
                    lookupProvider,
                    blockTagsProvider.contentsGetter(),
                    existingFileHelper
            ));
            generator.addProvider(event.includeServer(), new ModLootTableProvider(
                    packOutput,
                    lookupProvider
            ));
            generator.addProvider(event.includeServer(), new ModRecipeProvider(
                    packOutput,
                    lookupProvider
            ));

        // 3. Client-side providers (blockstates, item models, lang).
            generator.addProvider(
                event.includeClient(),
                new ModBlockStateProvider(packOutput, existingFileHelper)
            );
            generator.addProvider(
                event.includeClient(),
                new ModItemModelProvider(packOutput, existingFileHelper)
            );
            generator.addProvider(
                event.includeClient(),
                new ModLanguageProvider(packOutput)
            );
        var unused = existingFileHelper;
        var unusedLookup = datapackLookupProvider;
    }
}