package com.theredinventor.minerology.registry;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class GemMaterials {
    public enum HarvestLevel {
        WOOD,
        STONE,
        IRON,
        DIAMOND,
        NETHERITE
    }

    public enum WorldgenDimension {
        NONE,
        OVERWORLD,
        NETHER
    }

    public record Gem(
            String id,
            float hardness,
            float blastResistance,
            HarvestLevel harvestLevel,
            boolean oreBearing,
            WorldgenDimension worldgenDimension,
            int minY,
            int maxY,
            int veinSize,
            double frequency,
            String textureFolder,
            String textureName
    ) {
    }

    public static final List<Gem> ALL = List.of(
            new Gem("aegirine", 5.50f, 8.00f, HarvestLevel.DIAMOND, true, WorldgenDimension.NONE, -64, 0, 4, 2.00, "aegirine", "aegirine"),
            new Gem("agate", 3.50f, 4.50f, HarvestLevel.STONE, true, WorldgenDimension.OVERWORLD, -32, 48, 6, 4.00, "agate", "agate"),
            new Gem("alexandrite", 5.50f, 8.00f, HarvestLevel.DIAMOND, true, WorldgenDimension.NONE, -64, 0, 4, 2.00, "alexandrite", "alexandrite"),
            new Gem("amber", 2.50f, 3.00f, HarvestLevel.STONE, true, WorldgenDimension.OVERWORLD, 0, 64, 5, 3.00, "amber", "amber"),
            new Gem("aquamarine", 4.00f, 5.00f, HarvestLevel.IRON, true, WorldgenDimension.OVERWORLD, -32, 48, 5, 4.00, "aquamarine", "aquamarine"),
            new Gem("arctite", 5.00f, 7.00f, HarvestLevel.DIAMOND, true, WorldgenDimension.NONE, -32, 48, 4, 2.00, "arctite", "arctite"),
            new Gem("aventurine", 4.00f, 5.00f, HarvestLevel.IRON, true, WorldgenDimension.OVERWORLD, -32, 48, 5, 3.00, "aventurine", "aventurine"),
            new Gem("azurite", 3.00f, 4.00f, HarvestLevel.STONE, true, WorldgenDimension.OVERWORLD, -16, 64, 6, 4.00, "azurite", "azurite"),
            new Gem("benitoite", 5.00f, 7.00f, HarvestLevel.DIAMOND, true, WorldgenDimension.NONE, -64, -16, 3, 1.50, "benitoite", "benitoite"),
            new Gem("beryl", 4.00f, 5.00f, HarvestLevel.IRON, true, WorldgenDimension.OVERWORLD, -32, 48, 5, 3.00, "beryl", "beryl"),
            new Gem("bixibite", 5.50f, 8.00f, HarvestLevel.DIAMOND, true, WorldgenDimension.OVERWORLD, -48, 16, 3, 1.00, "bixibite", "bixbite"),
            new Gem("boron", 5.00f, 8.00f, HarvestLevel.IRON, true, WorldgenDimension.OVERWORLD, -64, 0, 5, 3.00, "boron", "boron"),
            new Gem("chryoberyl", 5.50f, 8.00f, HarvestLevel.DIAMOND, true, WorldgenDimension.OVERWORLD, -64, 16, 4, 2.00, "chrysoberyl", "chrysoberyl"),
            new Gem("cinnabar", 2.50f, 3.00f, HarvestLevel.STONE, true, WorldgenDimension.OVERWORLD, -32, 32, 4, 3.00, "cinnabar", "cinnabar"),
            new Gem("fluorite", 3.50f, 5.00f, HarvestLevel.IRON, true, WorldgenDimension.OVERWORLD, -64, 16, 6, 4.00, "fluorite", "fluorite"),
            new Gem("garnet", 4.50f, 6.00f, HarvestLevel.IRON, true, WorldgenDimension.OVERWORLD, -64, 16, 5, 3.00, "garnet", "garnet"),
            new Gem("goshenite", 4.00f, 5.00f, HarvestLevel.IRON, true, WorldgenDimension.OVERWORLD, -32, 48, 5, 3.00, "goshenite", "goshenite"),
            new Gem("heliodor", 4.50f, 6.00f, HarvestLevel.IRON, true, WorldgenDimension.OVERWORLD, -32, 48, 5, 3.00, "heliodor", "heliodor"),
            new Gem("iodite", 4.50f, 6.00f, HarvestLevel.IRON, true, WorldgenDimension.OVERWORLD, -48, 32, 5, 3.00, "iodite", "iodite"),
            new Gem("jade", 4.50f, 6.00f, HarvestLevel.IRON, true, WorldgenDimension.OVERWORLD, -16, 48, 5, 3.00, "jade", "jade"),
            new Gem("kunuzite", 4.00f, 5.00f, HarvestLevel.IRON, true, WorldgenDimension.OVERWORLD, -48, 32, 4, 2.00, "kunzite", "kunzite"),
            new Gem("kyanite", 5.50f, 8.00f, HarvestLevel.DIAMOND, true, WorldgenDimension.NONE, -64, -16, 4, 2.00, "kyanite", "kyanite"),
            new Gem("malachite", 3.00f, 4.00f, HarvestLevel.STONE, true, WorldgenDimension.OVERWORLD, -16, 64, 6, 4.00, "malachite", "malachite"),
            new Gem("moonstone", 5.00f, 7.00f, HarvestLevel.DIAMOND, true, WorldgenDimension.NONE, -48, 32, 4, 2.00, "moonstone", "moonstone"),
            new Gem("morganite", 4.50f, 6.00f, HarvestLevel.IRON, true, WorldgenDimension.OVERWORLD, -32, 48, 5, 3.00, "morganite", "morganite"),
            new Gem("onyx", 6.00f, 10.00f, HarvestLevel.DIAMOND, true, WorldgenDimension.NONE, -64, -16, 4, 2.00, "onyx", "onyx"),
            new Gem("opal", 4.50f, 6.00f, HarvestLevel.DIAMOND, true, WorldgenDimension.NONE, -48, 16, 4, 2.00, "opal", "opal"),
            new Gem("painite", 7.00f, 12.00f, HarvestLevel.NETHERITE, true, WorldgenDimension.NONE, -64, -32, 2, 1.00, "painite", "painite"),
            new Gem("pearl", 2.00f, 3.00f, HarvestLevel.WOOD, false, WorldgenDimension.NONE, 0, 0, 0, 0.00, "pearl", "pearl"),
            new Gem("peridot", 4.00f, 5.00f, HarvestLevel.IRON, true, WorldgenDimension.OVERWORLD, -64, 32, 6, 4.00, "peridot", "peridot"),
            new Gem("ruby", 4.50f, 6.00f, HarvestLevel.IRON, true, WorldgenDimension.OVERWORLD, -64, 32, 6, 4.00, "ruby", "ruby"),
            new Gem("sapphire", 4.50f, 6.00f, HarvestLevel.IRON, true, WorldgenDimension.OVERWORLD, -64, 32, 6, 4.00, "sapphire", "sapphire"),
            new Gem("spinel", 4.50f, 6.00f, HarvestLevel.IRON, true, WorldgenDimension.OVERWORLD, -64, 32, 5, 3.00, "spinel", "spinel"),
            new Gem("sugilite", 7.50f, 14.00f, HarvestLevel.NETHERITE, true, WorldgenDimension.NONE, -64, -24, 3, 1.00, "sugilite", "sugilite"),
            new Gem("sulfur", 2.50f, 3.00f, HarvestLevel.STONE, true, WorldgenDimension.NETHER, -64, 64, 8, 6.00, "sulfur", "sulfur"),
            new Gem("sunstone", 5.00f, 7.00f, HarvestLevel.DIAMOND, true, WorldgenDimension.NETHER, 16, 96, 4, 2.00, "sunstone", "sunstone"),
            new Gem("tanzanite", 5.00f, 7.00f, HarvestLevel.DIAMOND, true, WorldgenDimension.OVERWORLD, -64, 16, 4, 2.00, "tanzanite", "tanzanite"),
            new Gem("topaz", 4.50f, 6.00f, HarvestLevel.IRON, true, WorldgenDimension.OVERWORLD, -32, 48, 5, 3.00, "topaz", "topaz"),
            new Gem("tourmaline", 4.50f, 6.00f, HarvestLevel.IRON, true, WorldgenDimension.OVERWORLD, -48, 32, 5, 3.00, "tourmaline", "tourmaline"),
            new Gem("turquoise", 3.50f, 4.50f, HarvestLevel.STONE, true, WorldgenDimension.OVERWORLD, -16, 64, 6, 4.00, "turquoise", "turquoise"),
            new Gem("zircon", 4.50f, 6.00f, HarvestLevel.IRON, true, WorldgenDimension.OVERWORLD, -64, 48, 5, 3.00, "zircon", "zircon")
    );

    public static final Map<String, Gem> BY_ID;

    static {
        Map<String, Gem> byId = new LinkedHashMap<>();
        for (Gem gem : ALL) {
            byId.put(gem.id(), gem);
        }
        BY_ID = Collections.unmodifiableMap(byId);
    }

    private GemMaterials() {
    }
}
