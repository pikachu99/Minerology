package com.theredinventor.minerology.registry;

import java.util.List;

public final class MysticalMetals {
    public enum HarvestLevel {
        DIAMOND,
        NETHERITE,
        CUSTOM
    }

    public enum WorldgenDimension {
        NONE,
        OVERWORLD,
        NETHER,
        END
    }

    public record Metal(
            String id,
            float hardness,
            float blastResistance,
            HarvestLevel harvestLevel,
            boolean oreBearing,
            WorldgenDimension worldgenDimension,
            int minY,
            int maxY,
            int veinSize,
            double frequency
    ) {
    }

    public static final List<Metal> ALL = List.of(
            new Metal("adamantite", 18.00f, 1200.00f, HarvestLevel.NETHERITE, true, WorldgenDimension.NONE, -64, -16, 4, 2.00),
            new Metal("aeternium", 22.00f, 1500.00f, HarvestLevel.CUSTOM, true, WorldgenDimension.END, 15, 65, 3, 1.00),
            new Metal("ardite", 7.00f, 20.00f, HarvestLevel.DIAMOND, true, WorldgenDimension.NETHER, 10, 100, 5, 3.00),
            new Metal("aurichalcum", 14.00f, 800.00f, HarvestLevel.NETHERITE, true, WorldgenDimension.NONE, -48, 16, 4, 2.00),
            new Metal("brightsteel", 14.00f, 750.00f, HarvestLevel.NETHERITE, true, WorldgenDimension.OVERWORLD, 120, 256, 4, 2.00),
            new Metal("celestium", 45.00f, 3000.00f, HarvestLevel.CUSTOM, true, WorldgenDimension.END, 0, 40, 2, 1.00),
            new Metal("desh", 8.00f, 30.00f, HarvestLevel.DIAMOND, true, WorldgenDimension.NONE, -32, 48, 6, 4.00),
            new Metal("dithulium", 20.00f, 1000.00f, HarvestLevel.CUSTOM, true, WorldgenDimension.NONE, -64, -24, 3, 1.00),
            new Metal("dragonium", 32.00f, 1800.00f, HarvestLevel.CUSTOM, true, WorldgenDimension.END, 0, 50, 3, 1.00),
            new Metal("duranium", 28.00f, 1600.00f, HarvestLevel.CUSTOM, true, WorldgenDimension.NONE, -64, -16, 3, 2.00),
            new Metal("etherium", 20.00f, 1200.00f, HarvestLevel.CUSTOM, true, WorldgenDimension.NONE, -48, 16, 4, 2.00),
            new Metal("luminite", 22.00f, 1200.00f, HarvestLevel.CUSTOM, true, WorldgenDimension.NONE, -64, 16, 4, 2.00),
            new Metal("mithril", 12.00f, 600.00f, HarvestLevel.NETHERITE, true, WorldgenDimension.NONE, -64, 0, 5, 3.00),
            new Metal("moonsteel", 14.00f, 800.00f, HarvestLevel.NETHERITE, true, WorldgenDimension.NONE, -48, 32, 4, 2.00),
            new Metal("neutronium", 50.00f, 3600.00f, HarvestLevel.CUSTOM, false, WorldgenDimension.NONE, 0, 0, 0, 0.00),
            new Metal("onyxium", 26.00f, 1500.00f, HarvestLevel.CUSTOM, true, WorldgenDimension.NONE, -64, -16, 4, 2.00),
            new Metal("orichalcum", 15.00f, 900.00f, HarvestLevel.NETHERITE, true, WorldgenDimension.NONE, -64, 0, 4, 2.00),
            new Metal("solarium", 20.00f, 1200.00f, HarvestLevel.CUSTOM, true, WorldgenDimension.NETHER, 16, 96, 4, 2.00),
            new Metal("starmetal", 38.00f, 2500.00f, HarvestLevel.CUSTOM, true, WorldgenDimension.NONE, -64, -16, 3, 1.00),
            new Metal("thyrium", 13.00f, 700.00f, HarvestLevel.NETHERITE, true, WorldgenDimension.NONE, -64, 0, 4, 2.00),
            new Metal("tritanium", 35.00f, 2000.00f, HarvestLevel.CUSTOM, true, WorldgenDimension.NONE, -64, -32, 3, 1.00),
            new Metal("unobtainium", 40.00f, 2400.00f, HarvestLevel.CUSTOM, true, WorldgenDimension.END, 10, 60, 3, 1.00),
            new Metal("uru", 36.00f, 2200.00f, HarvestLevel.CUSTOM, true, WorldgenDimension.NONE, -64, -24, 3, 1.00),
            new Metal("vibranium", 25.00f, 1200.00f, HarvestLevel.CUSTOM, true, WorldgenDimension.NETHER, 64, 120, 3, 1.00)
    );

    private MysticalMetals() {
    }
}
