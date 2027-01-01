package com.theredinventor.minerology.registry;

import com.mojang.serialization.MapCodec;
import com.theredinventor.minerology.Minerology;
import com.theredinventor.minerology.worldgen.biome.ConditionalAddFeaturesBiomeModifier;
import net.neoforged.neoforge.common.world.BiomeModifier;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

public final class ModBiomeModifierSerializers {
    public static final DeferredRegister<MapCodec<? extends BiomeModifier>> BIOME_MODIFIER_SERIALIZERS =
            DeferredRegister.create(NeoForgeRegistries.Keys.BIOME_MODIFIER_SERIALIZERS, Minerology.MODID);

    public static final DeferredHolder<
            MapCodec<? extends BiomeModifier>,
            MapCodec<ConditionalAddFeaturesBiomeModifier>
            > CONDITIONAL_ADD_FEATURES = BIOME_MODIFIER_SERIALIZERS.register(
                    "conditional_add_features",
                    () -> ConditionalAddFeaturesBiomeModifier.CODEC
            );

    private ModBiomeModifierSerializers() {
    }
}
