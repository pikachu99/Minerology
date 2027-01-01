package com.theredinventor.minerology.registry;

import com.theredinventor.minerology.Minerology;
import com.theredinventor.minerology.effect.RadiationEffect;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.effect.MobEffect;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModEffects {
    public static final DeferredRegister<MobEffect> MOB_EFFECTS =
            DeferredRegister.create(Registries.MOB_EFFECT, Minerology.MODID);

    public static final Holder<MobEffect> RADIATION =
            MOB_EFFECTS.register("radiation", RadiationEffect::new);
}
