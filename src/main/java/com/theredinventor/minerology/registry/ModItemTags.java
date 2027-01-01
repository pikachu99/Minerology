package com.theredinventor.minerology.registry;

import com.theredinventor.minerology.Minerology;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

public final class ModItemTags {
    public static final TagKey<Item> RADIOACTIVE = TagKey.create(
            Registries.ITEM,
            ResourceLocation.fromNamespaceAndPath(Minerology.MODID, "radioactive")
    );

    private ModItemTags() {
    }
}
