package com.theredinventor.minerology.worldgen;

import com.theredinventor.minerology.Minerology;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.damagesource.DamageScaling;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.damagesource.DeathMessageType;
import net.minecraft.world.damagesource.DamageEffects;

public final class ModDamageTypes {
    public static final ResourceKey<DamageType> RADIATION = ResourceKey.create(
            Registries.DAMAGE_TYPE,
            ResourceLocation.fromNamespaceAndPath(Minerology.MODID, "radiation")
    );

    private ModDamageTypes() {
    }

    public static void bootstrap(BootstrapContext<DamageType> context) {
        context.register(RADIATION, new DamageType(
                "radiation",
                DamageScaling.NEVER,
                0.1F,
                DamageEffects.HURT,
                DeathMessageType.DEFAULT
        ));
    }
}
