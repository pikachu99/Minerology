package com.theredinventor.minerology.event;

import com.theredinventor.minerology.Minerology;
import com.theredinventor.minerology.registry.ModEffects;
import com.theredinventor.minerology.registry.ModItemTags;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

@EventBusSubscriber(modid = Minerology.MODID)
public final class RadiationExposureHandler {
    private static final int EFFECT_DURATION_TICKS = 100;

    private RadiationExposureHandler() {
    }

    @SubscribeEvent
    public static void onPlayerTick(PlayerTickEvent.Post event) {
        if (!(event.getEntity() instanceof ServerPlayer player) || !isCarryingRadioactiveItem(player.getInventory())) {
            return;
        }

        if (!player.hasEffect(ModEffects.RADIATION)) {
            player.addEffect(new MobEffectInstance(ModEffects.RADIATION, EFFECT_DURATION_TICKS));
        }
    }

    private static boolean isCarryingRadioactiveItem(Inventory inventory) {
        return containsRadioactiveItem(inventory.items)
                || containsRadioactiveItem(inventory.armor)
                || containsRadioactiveItem(inventory.offhand);
    }

    private static boolean containsRadioactiveItem(Iterable<ItemStack> items) {
        for (ItemStack item : items) {
            if (item.is(ModItemTags.RADIOACTIVE)) {
                return true;
            }
        }
        return false;
    }
}
