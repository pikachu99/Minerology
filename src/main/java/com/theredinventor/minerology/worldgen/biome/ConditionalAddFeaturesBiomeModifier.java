package com.theredinventor.minerology.worldgen.biome;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.theredinventor.minerology.config.ModConfig;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.neoforged.neoforge.common.world.BiomeModifier;
import net.neoforged.neoforge.common.world.ModifiableBiomeInfo;

public record ConditionalAddFeaturesBiomeModifier(
        HolderSet<Biome> biomes,
        HolderSet<PlacedFeature> features,
        GenerationStep.Decoration step,
        DimensionToggle toggle
) implements BiomeModifier {

    public enum DimensionToggle implements net.minecraft.util.StringRepresentable {
        ALWAYS("always"),
        NETHER("nether"),
        END("end");

        private final String serializedName;

        DimensionToggle(String serializedName) {
            this.serializedName = serializedName;
        }

        @Override
        public String getSerializedName() {
            return serializedName;
        }

        public boolean isEnabled() {
            return switch (this) {
                case ALWAYS -> true;
                case NETHER -> ModConfig.INSTANCE.enableNetherOres.get();
                case END -> ModConfig.INSTANCE.enableEndOres.get();
            };
        }
    }

    public static final MapCodec<ConditionalAddFeaturesBiomeModifier> CODEC = RecordCodecBuilder.mapCodec(instance ->
            instance.group(
                    Biome.LIST_CODEC.fieldOf("biomes").forGetter(ConditionalAddFeaturesBiomeModifier::biomes),
                    PlacedFeature.LIST_CODEC.fieldOf("features").forGetter(ConditionalAddFeaturesBiomeModifier::features),
                    GenerationStep.Decoration.CODEC.fieldOf("step").forGetter(ConditionalAddFeaturesBiomeModifier::step),
                    net.minecraft.util.StringRepresentable.fromEnum(DimensionToggle::values)
                            .optionalFieldOf("toggle", DimensionToggle.ALWAYS)
                            .forGetter(ConditionalAddFeaturesBiomeModifier::toggle)
            ).apply(instance, ConditionalAddFeaturesBiomeModifier::new)
    );

    @Override
    public void modify(Holder<Biome> biome, Phase phase, ModifiableBiomeInfo.BiomeInfo.Builder builder) {
        if (phase != Phase.ADD || !toggle.isEnabled()) {
            return;
        }
        if (biomes.contains(biome)) {
            var generation = builder.getGenerationSettings();
            features.forEach(holder -> generation.addFeature(step, holder));
        }
    }

    @Override
    public MapCodec<? extends BiomeModifier> codec() {
        return CODEC;
    }
}