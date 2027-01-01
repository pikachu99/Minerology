package com.theredinventor.minerology.registry;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public final class MetalMaterials {
    public enum HarvestLevel {
        STONE,
        IRON,
        DIAMOND
    }

    public record BlockStats(float hardness, float blastResistance) {
    }

    public record WorldgenSettings(
            int overworldVeinSize,
            int netherVeinSize,
            int endVeinSize,
            int overworldCount,
            int netherCount,
            int endCount,
            int overworldMinY,
            int overworldMaxY,
            int netherMinY,
            int netherMaxY,
            int endMinY,
            int endMaxY
    ) {
        public static final WorldgenSettings DEFAULT = new WorldgenSettings(
                9, 8, 7,
                12, 8, 6,
                -24, 96,
                10, 117,
                16, 72
        );
    }

    public record Metal(
            String id,
            boolean oreBearing,
            BlockStats oreStats,
            BlockStats deepslateOreStats,
            BlockStats netherOreStats,
            BlockStats endOreStats,
            BlockStats rawStorageStats,
            BlockStats storageStats,
            Set<HarvestLevel> harvestLevels,
            boolean radioactive,
            float cookingExperience,
            int smeltingTime,
            int blastingTime,
            WorldgenSettings worldgen
    ) {
        public Metal {
            harvestLevels = Set.copyOf(harvestLevels);
            if (oreBearing != (worldgen != null)) {
                throw new IllegalArgumentException("Ore-bearing metal must have worldgen settings: " + id);
            }
        }
    }

    public static final List<Metal> ALL = List.of(
            oreMetal("actinium", 5.5f, 8.0f, true, HarvestLevel.DIAMOND),
            oreMetal("aluminum", 3.0f, 3.0f, false, HarvestLevel.STONE),
            oreMetal("antimony", 3.0f, 3.0f, false, HarvestLevel.STONE),
            oreMetal("bismuth", 2.5f, 3.0f, false, HarvestLevel.STONE),
            oreMetal("chromium", 4.5f, 6.0f, false, HarvestLevel.IRON),
            oreMetal("cobalt", 5.0f, 8.0f, false, HarvestLevel.DIAMOND),
            oreMetal("indium", 3.0f, 4.0f, false, HarvestLevel.IRON),
            oreMetal("iridium", 12.0f, 1200.0f, false, HarvestLevel.DIAMOND),
            oreMetal("lead", 4.0f, 6.0f, false, HarvestLevel.IRON),
            oreMetal("lithium", 2.0f, 2.0f, false, HarvestLevel.STONE),
            oreMetal("magnesium", 2.5f, 3.0f, false, HarvestLevel.STONE),
            oreMetal("manganese", 4.0f, 5.0f, false, HarvestLevel.IRON),
            oreMetal("nickel", 4.0f, 6.0f, false, HarvestLevel.IRON),
            oreMetal("osmium", 5.0f, 10.0f, false, HarvestLevel.IRON),
            oreMetal("platinum", 5.0f, 6.0f, false, HarvestLevel.DIAMOND),
            storageMetal("plutonium", 6.0f, 8.0f, true, HarvestLevel.DIAMOND),
            storageMetal("polonium", 5.0f, 6.0f, true, HarvestLevel.DIAMOND),
            oreMetal("promethium", 4.5f, 6.0f, true, HarvestLevel.DIAMOND),
            oreMetal("radium", 4.0f, 5.0f, true, HarvestLevel.DIAMOND),
            oreMetal("rhodium", 7.0f, 12.0f, false, HarvestLevel.STONE, HarvestLevel.DIAMOND),
            oreMetal("silver", 3.5f, 6.0f, false, HarvestLevel.IRON),
            oreMetal("tantalum", 6.0f, 10.0f, false, HarvestLevel.STONE, HarvestLevel.DIAMOND),
            oreMetal("thorium", 4.5f, 6.0f, true, HarvestLevel.IRON),
            tin(),
            oreMetal("titanium", 6.5f, 12.0f, false, HarvestLevel.DIAMOND),
            oreMetal("tungsten", 8.0f, 18.0f, false, HarvestLevel.DIAMOND),
            oreMetal("uranium", 5.0f, 6.0f, true, HarvestLevel.DIAMOND),
            oreMetal("zinc", 3.0f, 4.0f, false, HarvestLevel.STONE),
            oreMetal("zirconium", 4.5f, 6.0f, false, HarvestLevel.IRON)
    );

    public static final Map<String, Metal> BY_ID;

    static {
        Map<String, Metal> byId = new LinkedHashMap<>();
        for (Metal metal : ALL) {
            if (byId.put(metal.id(), metal) != null) {
                throw new IllegalStateException("Duplicate metal id: " + metal.id());
            }
        }
        BY_ID = Collections.unmodifiableMap(byId);
    }

    private static Metal oreMetal(String id, float hardness, float resistance, boolean radioactive, HarvestLevel... harvestLevels) {
        BlockStats stats = new BlockStats(hardness, resistance);
        return new Metal(id, true, stats, stats, stats, stats, stats, stats,
                Set.of(harvestLevels), radioactive, 0.7f, 200, 100, WorldgenSettings.DEFAULT);
    }

    private static Metal storageMetal(String id, float hardness, float resistance, boolean radioactive, HarvestLevel... harvestLevels) {
        BlockStats storageStats = new BlockStats(hardness, resistance);
        return new Metal(id, false, null, null, null, null, null, storageStats,
                Set.of(harvestLevels), radioactive, 0.7f, 200, 100, null);
    }

    private static Metal tin() {
        return new Metal(
                "tin",
                true,
                new BlockStats(3.0f, 4.0f),
                new BlockStats(4.5f, 6.0f),
                new BlockStats(3.0f, 4.0f),
                new BlockStats(3.0f, 4.0f),
                new BlockStats(4.0f, 6.0f),
                new BlockStats(3.0f, 6.0f),
                Set.of(HarvestLevel.STONE),
                false,
                0.7f,
                200,
                100,
                WorldgenSettings.DEFAULT
        );
    }

    private MetalMaterials() {
    }
}
