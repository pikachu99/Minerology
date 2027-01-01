package com.theredinventor.minerology.registry;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.level.ItemLike;

import java.util.List;

public final class AlloyMaterials {
    public enum HarvestLevel {
        STONE,
        IRON,
        DIAMOND,
        NETHERITE
    }

    public record IngredientSpec(TagKey<Item> tag, ItemLike item, int count) {
        public IngredientSpec {
            if ((tag == null) == (item == null)) {
                throw new IllegalArgumentException("Exactly one ingredient source must be provided");
            }
        }
    }

    public record Alloy(
            String id,
            float hardness,
            float blastResistance,
            HarvestLevel harvestLevel,
            int lightLevel,
            Rarity rarity,
            boolean fireResistant,
            List<IngredientSpec> ingredients
    ) {
    }

    public static final List<Alloy> ALL = List.of(
            new Alloy("brass", 3.50f, 5.00f, HarvestLevel.STONE, 0, Rarity.COMMON, false,
                    List.of(tag("ingots/copper", 3), tag("ingots/zinc", 1))),
            new Alloy("bronze", 4.50f, 6.00f, HarvestLevel.IRON, 0, Rarity.COMMON, false,
                    List.of(tag("ingots/copper", 3), tag("ingots/tin", 1))),
            new Alloy("steel", 5.00f, 10.00f, HarvestLevel.IRON, 0, Rarity.UNCOMMON, false,
                    List.of(tag("ingots/iron", 1), tag("minecraft:coals", 2))),
            new Alloy("electrum", 3.50f, 6.00f, HarvestLevel.IRON, 0, Rarity.UNCOMMON, false,
                    List.of(tag("ingots/gold", 1), tag("ingots/silver", 1))),
            new Alloy("invar", 5.00f, 12.00f, HarvestLevel.IRON, 0, Rarity.UNCOMMON, true,
                    List.of(tag("ingots/iron", 2), tag("ingots/nickel", 1))),
            new Alloy("constantan", 4.00f, 6.00f, HarvestLevel.IRON, 0, Rarity.UNCOMMON, false,
                    List.of(tag("ingots/copper", 1), tag("ingots/nickel", 1))),
            new Alloy("stainless_steel", 6.50f, 14.00f, HarvestLevel.DIAMOND, 0, Rarity.RARE, true,
                    List.of(tag("ingots/iron", 6), tag("ingots/chromium", 1), tag("ingots/nickel", 1), tag("ingots/manganese", 1))),
            new Alloy("electrical_steel", 5.00f, 9.00f, HarvestLevel.IRON, 0, Rarity.UNCOMMON, false,
                    List.of(tag("ingots/steel", 1), tag("ingots/silicon", 1), item(Items.REDSTONE, 1))),
            new Alloy("rose_gold", 3.00f, 5.00f, HarvestLevel.STONE, 0, Rarity.COMMON, false,
                    List.of(tag("ingots/copper", 3), tag("ingots/gold", 1))),
            new Alloy("signalum", 5.50f, 10.00f, HarvestLevel.DIAMOND, 7, Rarity.RARE, true,
                    List.of(tag("ingots/copper", 3), tag("ingots/silver", 1), item(Items.REDSTONE, 4))),
            new Alloy("damascus_steel", 6.00f, 12.00f, HarvestLevel.DIAMOND, 0, Rarity.RARE, false,
                    List.of(tag("ingots/steel", 2), tag("ingots/iron", 1), tag("ingots/manganese", 1))),
            new Alloy("durasteel", 8.50f, 25.00f, HarvestLevel.NETHERITE, 0, Rarity.EPIC, true,
                    List.of(tag("ingots/steel", 1), tag("ingots/titanium", 1), tag("ingots/tungsten", 1))),
            new Alloy("lumium", 4.50f, 8.00f, HarvestLevel.DIAMOND, 15, Rarity.RARE, false,
                    List.of(tag("ingots/tin", 3), tag("ingots/silver", 1), item(Items.GLOWSTONE_DUST, 2))),
            new Alloy("enderium", 9.00f, 30.00f, HarvestLevel.NETHERITE, 4, Rarity.EPIC, true,
                    List.of(tag("ingots/lead", 3), tag("ingots/platinum", 1), item(Items.ENDER_PEARL, 2))),
            new Alloy("manyullyn", 10.00f, 40.00f, HarvestLevel.NETHERITE, 0, Rarity.EPIC, true,
                    List.of(tag("ingots/cobalt", 3), item(Items.NETHERITE_SCRAP, 1)))
    );

    private AlloyMaterials() {
    }

    private static IngredientSpec tag(String path, int count) {
        ResourceLocation id = ResourceLocation.parse(path);
        String namespace = id.getNamespace().equals(ResourceLocation.DEFAULT_NAMESPACE) ? "c" : id.getNamespace();
        return new IngredientSpec(
                TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath(namespace, id.getPath())),
                null,
                count
        );
    }

    private static IngredientSpec item(ItemLike item, int count) {
        return new IngredientSpec(null, item, count);
    }
}
