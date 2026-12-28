package com.theredinventor.minerology.config;

import net.neoforged.neoforge.common.ModConfigSpec;

public final class ModConfig {

    public static final ModConfigSpec SPEC;
    public static final ModConfig INSTANCE;

    public final ModConfigSpec.BooleanValue enableNetherOres;
    public final ModConfigSpec.BooleanValue enableEndOres;

    static {
        var pair = new ModConfigSpec.Builder().configure(ModConfig::new);
        INSTANCE = pair.getLeft();
        SPEC = pair.getRight();
    }

    private ModConfig(ModConfigSpec.Builder builder) {
        builder.push("worldgen");
        enableNetherOres = builder
                .comment("Enable Nether ore variants (e.g., netherrack tin ore) to generate.")
                .define("enableNetherOres", true);
        enableEndOres = builder
                .comment("Enable End ore variants (e.g., end stone tin ore) to generate.")
                .define("enableEndOres", true);
        builder.pop();
    }
}