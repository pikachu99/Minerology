package com.theredinventor.minerology.datagen;

import com.theredinventor.minerology.Minerology;
import com.theredinventor.minerology.registry.AlloyMaterials;
import com.theredinventor.minerology.registry.ComponentMaterials;
import com.theredinventor.minerology.registry.GemMaterials;
import com.theredinventor.minerology.registry.MysticalMetals;
import com.theredinventor.minerology.registry.MetalMaterials;
import com.theredinventor.minerology.registry.ModBlocks;
import com.theredinventor.minerology.registry.ModItems;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.LanguageProvider;

public class ModLanguageProvider extends LanguageProvider {
    public ModLanguageProvider(PackOutput output) {
        super(output, Minerology.MODID, "en_us");
    }

    @Override
    protected void addTranslations() {
        // Add translations here.
        add("creativetab." + Minerology.MODID + ".metals", "Minerology: Metals");
        add("creativetab." + Minerology.MODID + ".gems_mystical", "Minerology: Gems & Mystical Metals");
        add("creativetab." + Minerology.MODID + ".alloys", "Minerology: Alloys");
        add("creativetab." + Minerology.MODID + ".components", "Minerology: Components");
        add("creativetab." + Minerology.MODID + ".gear", "Minerology: Gear");

        add("effect.minerology.radiation", "Radiation");
        add("death.attack.radiation", "%1$s succumbed to radiation poisoning");
        add("death.attack.radiation.player", "%1$s succumbed to radiation poisoning while fighting %2$s");

        addItem(ModItems.PEARL, "Pearl");

        for (MetalMaterials.Metal metal : MetalMaterials.ALL) {
            String name = displayName(metal.id());
            ModBlocks.MetalBlocks metalBlocks = ModBlocks.METALS.get(metal.id());
            ModItems.MetalItems metalItems = ModItems.METALS.get(metal.id());
            if (metal.oreBearing()) {
                addBlock(metalBlocks.ores().get("ore"), name + " Ore");
                addBlock(metalBlocks.ores().get("deepslate_ore"), "Deepslate " + name + " Ore");
                addBlock(metalBlocks.ores().get("nether_ore"), "Nether " + name + " Ore");
                addBlock(metalBlocks.ores().get("end_ore"), "End " + name + " Ore");
                addBlock(metalBlocks.rawStorage().orElseThrow(), "Block of Raw " + name);
                addItem(metalItems.raw().orElseThrow(), "Raw " + name);
            }
            addBlock(metalBlocks.storage(), "Block of " + name);
            addItem(metalItems.ingot(), name + " Ingot");
        }

        for (GemMaterials.Gem gem : GemMaterials.ALL) {
            String name = Character.toUpperCase(gem.id().charAt(0)) + gem.id().substring(1);
            ModBlocks.GemBlocks gemBlocks = ModBlocks.GEMS.get(gem.id());
            if (gem.oreBearing()) {
                addBlock(gemBlocks.ores().get("ore"), name + " Ore");
                addBlock(gemBlocks.ores().get("deepslate_ore"), "Deepslate " + name + " Ore");
                addBlock(gemBlocks.ores().get("nether_ore"), "Nether " + name + " Ore");
                addBlock(gemBlocks.ores().get("end_ore"), "End " + name + " Ore");
            }
            addBlock(gemBlocks.storage(), "Block of " + name);
            if (!gem.id().equals("pearl")) {
                addItem(ModItems.GEMS.get(gem.id()), name);
            }
        }

        for (MysticalMetals.Metal metal : MysticalMetals.ALL) {
            String name = Character.toUpperCase(metal.id().charAt(0)) + metal.id().substring(1);
            ModBlocks.MysticalMetalBlocks metalBlocks = ModBlocks.MYSTICAL_METALS.get(metal.id());
            ModItems.MysticalMetalItems metalItems = ModItems.MYSTICAL_METALS.get(metal.id());
            if (metal.oreBearing()) {
                addBlock(metalBlocks.ores().get("ore"), name + " Ore");
                addBlock(metalBlocks.ores().get("deepslate_ore"), "Deepslate " + name + " Ore");
                addBlock(metalBlocks.ores().get("nether_ore"), "Nether " + name + " Ore");
                addBlock(metalBlocks.ores().get("end_ore"), "End " + name + " Ore");
                addBlock(metalBlocks.rawStorage().orElseThrow(), "Block of Raw " + name);
                addItem(metalItems.raw().orElseThrow(), "Raw " + name);
            }
            addBlock(metalBlocks.storage(), "Block of " + name);
            addItem(metalItems.ingot(), name + " Ingot");
        }

        for (AlloyMaterials.Alloy alloy : AlloyMaterials.ALL) {
            String name = displayName(alloy.id());
            addBlock(ModBlocks.ALLOYS.get(alloy.id()), "Block of " + name);
            addItem(ModItems.ALLOYS.get(alloy.id()), name + " Ingot");
        }

        for (ComponentMaterials.ComponentItem component : ComponentMaterials.ALL) {
            addItem(ModItems.COMPONENTS.get(component.id()),
                    displayName(component.material()) + " " + displayName(component.component().suffix()));
        }
    }

    private static String displayName(String id) {
        StringBuilder name = new StringBuilder();
        for (String part : id.split("_")) {
            if (name.length() > 0) {
                name.append(' ');
            }
            name.append(Character.toUpperCase(part.charAt(0))).append(part.substring(1));
        }
        return name.toString();
    }
}
