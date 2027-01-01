package com.theredinventor.minerology.datagen;

import com.theredinventor.minerology.Minerology;
import com.theredinventor.minerology.registry.AlloyMaterials;
import com.theredinventor.minerology.registry.ComponentMaterials;
import com.theredinventor.minerology.registry.GemMaterials;
import com.theredinventor.minerology.registry.MysticalMetals;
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
        add("creativetab." + Minerology.MODID + ".minerology", "Minerology");

        add("effect.minerology.radiation", "Radiation");
        add("death.attack.radiation", "%1$s succumbed to radiation poisoning");
        add("death.attack.radiation.player", "%1$s succumbed to radiation poisoning while fighting %2$s");

        addItem(ModItems.PEARL, "Pearl");

        addBlock(ModBlocks.ACTINIUM_ORE, "Actinium Ore");
        addBlock(ModBlocks.DEEPSLATE_ACTINIUM_ORE, "Deepslate Actinium Ore");
        addBlock(ModBlocks.NETHER_ACTINIUM_ORE, "Nether Actinium Ore");
        addBlock(ModBlocks.END_ACTINIUM_ORE, "End Actinium Ore");
        addBlock(ModBlocks.ACTINIUM_BLOCK, "Block of Actinium");
        addBlock(ModBlocks.RAW_ACTINIUM_BLOCK, "Block of Raw Actinium");
        addItem(ModItems.ACTINIUM_INGOT, "Actinium Ingot");
        addItem(ModItems.RAW_ACTINIUM, "Raw Actinium");

        addBlock(ModBlocks.ALUMINUM_ORE, "Aluminum Ore");
        addBlock(ModBlocks.DEEPSLATE_ALUMINUM_ORE, "Deepslate Aluminum Ore");
        addBlock(ModBlocks.NETHER_ALUMINUM_ORE, "Nether Aluminum Ore");
        addBlock(ModBlocks.END_ALUMINUM_ORE, "End Aluminum Ore");
        addBlock(ModBlocks.ALUMINUM_BLOCK, "Block of Aluminum");
        addBlock(ModBlocks.RAW_ALUMINUM_BLOCK, "Block of Raw Aluminum");
        addItem(ModItems.ALUMINUM_INGOT, "Aluminum Ingot");
        addItem(ModItems.RAW_ALUMINUM, "Raw Aluminum");

        addBlock(ModBlocks.ANTIMONY_ORE, "Antimony Ore");
        addBlock(ModBlocks.DEEPSLATE_ANTIMONY_ORE, "Deepslate Antimony Ore");
        addBlock(ModBlocks.NETHER_ANTIMONY_ORE, "Nether Antimony Ore");
        addBlock(ModBlocks.END_ANTIMONY_ORE, "End Antimony Ore");
        addBlock(ModBlocks.ANTIMONY_BLOCK, "Block of Antimony");
        addBlock(ModBlocks.RAW_ANTIMONY_BLOCK, "Block of Raw Antimony");
        addItem(ModItems.ANTIMONY_INGOT, "Antimony Ingot");
        addItem(ModItems.RAW_ANTIMONY, "Raw Antimony");

        addBlock(ModBlocks.BISMUTH_ORE, "Bismuth Ore");
        addBlock(ModBlocks.DEEPSLATE_BISMUTH_ORE, "Deepslate Bismuth Ore");
        addBlock(ModBlocks.NETHER_BISMUTH_ORE, "Nether Bismuth Ore");
        addBlock(ModBlocks.END_BISMUTH_ORE, "End Bismuth Ore");
        addBlock(ModBlocks.BISMUTH_BLOCK, "Block of Bismuth");
        addBlock(ModBlocks.RAW_BISMUTH_BLOCK, "Block of Raw Bismuth");
        addItem(ModItems.BISMUTH_INGOT, "Bismuth Ingot");
        addItem(ModItems.RAW_BISMUTH, "Raw Bismuth");

        addBlock(ModBlocks.CHROMIUM_ORE, "Chromium Ore");
        addBlock(ModBlocks.DEEPSLATE_CHROMIUM_ORE, "Deepslate Chromium Ore");
        addBlock(ModBlocks.NETHER_CHROMIUM_ORE, "Nether Chromium Ore");
        addBlock(ModBlocks.END_CHROMIUM_ORE, "End Chromium Ore");
        addBlock(ModBlocks.CHROMIUM_BLOCK, "Block of Chromium");
        addBlock(ModBlocks.RAW_CHROMIUM_BLOCK, "Block of Raw Chromium");
        addItem(ModItems.CHROMIUM_INGOT, "Chromium Ingot");
        addItem(ModItems.RAW_CHROMIUM, "Raw Chromium");

        addBlock(ModBlocks.COBALT_ORE, "Cobalt Ore");
        addBlock(ModBlocks.DEEPSLATE_COBALT_ORE, "Deepslate Cobalt Ore");
        addBlock(ModBlocks.NETHER_COBALT_ORE, "Nether Cobalt Ore");
        addBlock(ModBlocks.END_COBALT_ORE, "End Cobalt Ore");
        addBlock(ModBlocks.COBALT_BLOCK, "Block of Cobalt");
        addBlock(ModBlocks.RAW_COBALT_BLOCK, "Block of Raw Cobalt");
        addItem(ModItems.COBALT_INGOT, "Cobalt Ingot");
        addItem(ModItems.RAW_COBALT, "Raw Cobalt");

        addBlock(ModBlocks.INDIUM_ORE, "Indium Ore");
        addBlock(ModBlocks.DEEPSLATE_INDIUM_ORE, "Deepslate Indium Ore");
        addBlock(ModBlocks.NETHER_INDIUM_ORE, "Nether Indium Ore");
        addBlock(ModBlocks.END_INDIUM_ORE, "End Indium Ore");
        addBlock(ModBlocks.INDIUM_BLOCK, "Block of Indium");
        addBlock(ModBlocks.RAW_INDIUM_BLOCK, "Block of Raw Indium");
        addItem(ModItems.INDIUM_INGOT, "Indium Ingot");
        addItem(ModItems.RAW_INDIUM, "Raw Indium");

        addBlock(ModBlocks.IRIDIUM_ORE, "Iridium Ore");
        addBlock(ModBlocks.DEEPSLATE_IRIDIUM_ORE, "Deepslate Iridium Ore");
        addBlock(ModBlocks.NETHER_IRIDIUM_ORE, "Nether Iridium Ore");
        addBlock(ModBlocks.END_IRIDIUM_ORE, "End Iridium Ore");
        addBlock(ModBlocks.IRIDIUM_BLOCK, "Block of Iridium");
        addBlock(ModBlocks.RAW_IRIDIUM_BLOCK, "Block of Raw Iridium");
        addItem(ModItems.IRIDIUM_INGOT, "Iridium Ingot");
        addItem(ModItems.RAW_IRIDIUM, "Raw Iridium");

        addBlock(ModBlocks.LEAD_ORE, "Lead Ore");
        addBlock(ModBlocks.DEEPSLATE_LEAD_ORE, "Deepslate Lead Ore");
        addBlock(ModBlocks.NETHER_LEAD_ORE, "Nether Lead Ore");
        addBlock(ModBlocks.END_LEAD_ORE, "End Lead Ore");
        addBlock(ModBlocks.LEAD_BLOCK, "Block of Lead");
        addBlock(ModBlocks.RAW_LEAD_BLOCK, "Block of Raw Lead");
        addItem(ModItems.LEAD_INGOT, "Lead Ingot");
        addItem(ModItems.RAW_LEAD, "Raw Lead");

        addBlock(ModBlocks.LITHIUM_ORE, "Lithium Ore");
        addBlock(ModBlocks.DEEPSLATE_LITHIUM_ORE, "Deepslate Lithium Ore");
        addBlock(ModBlocks.NETHER_LITHIUM_ORE, "Nether Lithium Ore");
        addBlock(ModBlocks.END_LITHIUM_ORE, "End Lithium Ore");
        addBlock(ModBlocks.LITHIUM_BLOCK, "Block of Lithium");
        addBlock(ModBlocks.RAW_LITHIUM_BLOCK, "Block of Raw Lithium");
        addItem(ModItems.LITHIUM_INGOT, "Lithium Ingot");
        addItem(ModItems.RAW_LITHIUM, "Raw Lithium");

        addBlock(ModBlocks.MAGNESIUM_ORE, "Magnesium Ore");
        addBlock(ModBlocks.DEEPSLATE_MAGNESIUM_ORE, "Deepslate Magnesium Ore");
        addBlock(ModBlocks.NETHER_MAGNESIUM_ORE, "Nether Magnesium Ore");
        addBlock(ModBlocks.END_MAGNESIUM_ORE, "End Magnesium Ore");
        addBlock(ModBlocks.MAGNESIUM_BLOCK, "Block of Magnesium");
        addBlock(ModBlocks.RAW_MAGNESIUM_BLOCK, "Block of Raw Magnesium");
        addItem(ModItems.MAGNESIUM_INGOT, "Magnesium Ingot");
        addItem(ModItems.RAW_MAGNESIUM, "Raw Magnesium");

        addBlock(ModBlocks.MANGANESE_ORE, "Manganese Ore");
        addBlock(ModBlocks.DEEPSLATE_MANGANESE_ORE, "Deepslate Manganese Ore");
        addBlock(ModBlocks.NETHER_MANGANESE_ORE, "Nether Manganese Ore");
        addBlock(ModBlocks.END_MANGANESE_ORE, "End Manganese Ore");
        addBlock(ModBlocks.MANGANESE_BLOCK, "Block of Manganese");
        addBlock(ModBlocks.RAW_MANGANESE_BLOCK, "Block of Raw Manganese");
        addItem(ModItems.MANGANESE_INGOT, "Manganese Ingot");
        addItem(ModItems.RAW_MANGANESE, "Raw Manganese");

        addBlock(ModBlocks.NICKEL_ORE, "Nickel Ore");
        addBlock(ModBlocks.DEEPSLATE_NICKEL_ORE, "Deepslate Nickel Ore");
        addBlock(ModBlocks.NETHER_NICKEL_ORE, "Nether Nickel Ore");
        addBlock(ModBlocks.END_NICKEL_ORE, "End Nickel Ore");
        addBlock(ModBlocks.NICKEL_BLOCK, "Block of Nickel");
        addBlock(ModBlocks.RAW_NICKEL_BLOCK, "Block of Raw Nickel");
        addItem(ModItems.NICKEL_INGOT, "Nickel Ingot");
        addItem(ModItems.RAW_NICKEL, "Raw Nickel");

        addBlock(ModBlocks.OSMIUM_ORE, "Osmium Ore");
        addBlock(ModBlocks.DEEPSLATE_OSMIUM_ORE, "Deepslate Osmium Ore");
        addBlock(ModBlocks.NETHER_OSMIUM_ORE, "Nether Osmium Ore");
        addBlock(ModBlocks.END_OSMIUM_ORE, "End Osmium Ore");
        addBlock(ModBlocks.OSMIUM_BLOCK, "Block of Osmium");
        addBlock(ModBlocks.RAW_OSMIUM_BLOCK, "Block of Raw Osmium");
        addItem(ModItems.OSMIUM_INGOT, "Osmium Ingot");
        addItem(ModItems.RAW_OSMIUM, "Raw Osmium");

        addBlock(ModBlocks.PLATINUM_ORE, "Platinum Ore");
        addBlock(ModBlocks.DEEPSLATE_PLATINUM_ORE, "Deepslate Platinum Ore");
        addBlock(ModBlocks.NETHER_PLATINUM_ORE, "Nether Platinum Ore");
        addBlock(ModBlocks.END_PLATINUM_ORE, "End Platinum Ore");
        addBlock(ModBlocks.PLATINUM_BLOCK, "Block of Platinum");
        addBlock(ModBlocks.RAW_PLATINUM_BLOCK, "Block of Raw Platinum");
        addItem(ModItems.PLATINUM_INGOT, "Platinum Ingot");
        addItem(ModItems.RAW_PLATINUM, "Raw Platinum");

        addBlock(ModBlocks.PLUTONIUM_BLOCK, "Block of Plutonium");
        addItem(ModItems.PLUTONIUM_INGOT, "Plutonium Ingot");

        addBlock(ModBlocks.POLONIUM_BLOCK, "Block of Polonium");
        addItem(ModItems.POLONIUM_INGOT, "Polonium Ingot");

        addBlock(ModBlocks.PROMETHIUM_ORE, "Promethium Ore");
        addBlock(ModBlocks.DEEPSLATE_PROMETHIUM_ORE, "Deepslate Promethium Ore");
        addBlock(ModBlocks.NETHER_PROMETHIUM_ORE, "Nether Promethium Ore");
        addBlock(ModBlocks.END_PROMETHIUM_ORE, "End Promethium Ore");
        addBlock(ModBlocks.PROMETHIUM_BLOCK, "Block of Promethium");
        addBlock(ModBlocks.RAW_PROMETHIUM_BLOCK, "Block of Raw Promethium");
        addItem(ModItems.PROMETHIUM_INGOT, "Promethium Ingot");
        addItem(ModItems.RAW_PROMETHIUM, "Raw Promethium");

        addBlock(ModBlocks.RADIUM_ORE, "Radium Ore");
        addBlock(ModBlocks.DEEPSLATE_RADIUM_ORE, "Deepslate Radium Ore");
        addBlock(ModBlocks.NETHER_RADIUM_ORE, "Nether Radium Ore");
        addBlock(ModBlocks.END_RADIUM_ORE, "End Radium Ore");
        addBlock(ModBlocks.RADIUM_BLOCK, "Block of Radium");
        addBlock(ModBlocks.RAW_RADIUM_BLOCK, "Block of Raw Radium");
        addItem(ModItems.RADIUM_INGOT, "Radium Ingot");
        addItem(ModItems.RAW_RADIUM, "Raw Radium");

        addBlock(ModBlocks.RHODIUM_ORE, "Rhodium Ore");
        addBlock(ModBlocks.DEEPSLATE_RHODIUM_ORE, "Deepslate Rhodium Ore");
        addBlock(ModBlocks.NETHER_RHODIUM_ORE, "Nether Rhodium Ore");
        addBlock(ModBlocks.END_RHODIUM_ORE, "End Rhodium Ore");
        addBlock(ModBlocks.RHODIUM_BLOCK, "Block of Rhodium");
        addBlock(ModBlocks.RAW_RHODIUM_BLOCK, "Block of Raw Rhodium");
        addItem(ModItems.RHODIUM_INGOT, "Rhodium Ingot");
        addItem(ModItems.RAW_RHODIUM, "Raw Rhodium");

        addBlock(ModBlocks.SILVER_ORE, "Silver Ore");
        addBlock(ModBlocks.DEEPSLATE_SILVER_ORE, "Deepslate Silver Ore");
        addBlock(ModBlocks.NETHER_SILVER_ORE, "Nether Silver Ore");
        addBlock(ModBlocks.END_SILVER_ORE, "End Silver Ore");
        addBlock(ModBlocks.SILVER_BLOCK, "Block of Silver");
        addBlock(ModBlocks.RAW_SILVER_BLOCK, "Block of Raw Silver");
        addItem(ModItems.SILVER_INGOT, "Silver Ingot");
        addItem(ModItems.RAW_SILVER, "Raw Silver");

        addBlock(ModBlocks.TANTALUM_ORE, "Tantalum Ore");
        addBlock(ModBlocks.DEEPSLATE_TANTALUM_ORE, "Deepslate Tantalum Ore");
        addBlock(ModBlocks.NETHER_TANTALUM_ORE, "Nether Tantalum Ore");
        addBlock(ModBlocks.END_TANTALUM_ORE, "End Tantalum Ore");
        addBlock(ModBlocks.TANTALUM_BLOCK, "Block of Tantalum");
        addBlock(ModBlocks.RAW_TANTALUM_BLOCK, "Block of Raw Tantalum");
        addItem(ModItems.TANTALUM_INGOT, "Tantalum Ingot");
        addItem(ModItems.RAW_TANTALUM, "Raw Tantalum");

        addBlock(ModBlocks.THORIUM_ORE, "Thorium Ore");
        addBlock(ModBlocks.DEEPSLATE_THORIUM_ORE, "Deepslate Thorium Ore");
        addBlock(ModBlocks.NETHER_THORIUM_ORE, "Nether Thorium Ore");
        addBlock(ModBlocks.END_THORIUM_ORE, "End Thorium Ore");
        addBlock(ModBlocks.THORIUM_BLOCK, "Block of Thorium");
        addBlock(ModBlocks.RAW_THORIUM_BLOCK, "Block of Raw Thorium");
        addItem(ModItems.THORIUM_INGOT, "Thorium Ingot");
        addItem(ModItems.RAW_THORIUM, "Raw Thorium");

        addBlock(ModBlocks.TIN_ORE, "Tin Ore");
        addBlock(ModBlocks.DEEPSLATE_TIN_ORE, "Deepslate Tin Ore");
        addBlock(ModBlocks.NETHER_TIN_ORE, "Nether Tin Ore");
        addBlock(ModBlocks.END_TIN_ORE, "End Tin Ore");
        addBlock(ModBlocks.RAW_TIN_BLOCK, "Block of Raw Tin");
        addBlock(ModBlocks.TIN_BLOCK, "Block of Tin");
        addItem(ModItems.RAW_TIN, "Raw Tin");
        addItem(ModItems.TIN_INGOT, "Tin Ingot");

        addBlock(ModBlocks.TITANIUM_ORE, "Titanium Ore");
        addBlock(ModBlocks.DEEPSLATE_TITANIUM_ORE, "Deepslate Titanium Ore");
        addBlock(ModBlocks.NETHER_TITANIUM_ORE, "Nether Titanium Ore");
        addBlock(ModBlocks.END_TITANIUM_ORE, "End Titanium Ore");
        addBlock(ModBlocks.TITANIUM_BLOCK, "Block of Titanium");
        addBlock(ModBlocks.RAW_TITANIUM_BLOCK, "Block of Raw Titanium");
        addItem(ModItems.TITANIUM_INGOT, "Titanium Ingot");
        addItem(ModItems.RAW_TITANIUM, "Raw Titanium");

        addBlock(ModBlocks.TUNGSTEN_ORE, "Tungsten Ore");
        addBlock(ModBlocks.DEEPSLATE_TUNGSTEN_ORE, "Deepslate Tungsten Ore");
        addBlock(ModBlocks.NETHER_TUNGSTEN_ORE, "Nether Tungsten Ore");
        addBlock(ModBlocks.END_TUNGSTEN_ORE, "End Tungsten Ore");
        addBlock(ModBlocks.TUNGSTEN_BLOCK, "Block of Tungsten");
        addBlock(ModBlocks.RAW_TUNGSTEN_BLOCK, "Block of Raw Tungsten");
        addItem(ModItems.TUNGSTEN_INGOT, "Tungsten Ingot");
        addItem(ModItems.RAW_TUNGSTEN, "Raw Tungsten");

        addBlock(ModBlocks.URANIUM_ORE, "Uranium Ore");
        addBlock(ModBlocks.DEEPSLATE_URANIUM_ORE, "Deepslate Uranium Ore");
        addBlock(ModBlocks.NETHER_URANIUM_ORE, "Nether Uranium Ore");
        addBlock(ModBlocks.END_URANIUM_ORE, "End Uranium Ore");
        addBlock(ModBlocks.URANIUM_BLOCK, "Block of Uranium");
        addBlock(ModBlocks.RAW_URANIUM_BLOCK, "Block of Raw Uranium");
        addItem(ModItems.URANIUM_INGOT, "Uranium Ingot");
        addItem(ModItems.RAW_URANIUM, "Raw Uranium");

        addBlock(ModBlocks.ZINC_ORE, "Zinc Ore");
        addBlock(ModBlocks.DEEPSLATE_ZINC_ORE, "Deepslate Zinc Ore");
        addBlock(ModBlocks.NETHER_ZINC_ORE, "Nether Zinc Ore");
        addBlock(ModBlocks.END_ZINC_ORE, "End Zinc Ore");
        addBlock(ModBlocks.ZINC_BLOCK, "Block of Zinc");
        addBlock(ModBlocks.RAW_ZINC_BLOCK, "Block of Raw Zinc");
        addItem(ModItems.ZINC_INGOT, "Zinc Ingot");
        addItem(ModItems.RAW_ZINC, "Raw Zinc");

        addBlock(ModBlocks.ZIRCONIUM_ORE, "Zirconium Ore");
        addBlock(ModBlocks.DEEPSLATE_ZIRCONIUM_ORE, "Deepslate Zirconium Ore");
        addBlock(ModBlocks.NETHER_ZIRCONIUM_ORE, "Nether Zirconium Ore");
        addBlock(ModBlocks.END_ZIRCONIUM_ORE, "End Zirconium Ore");
        addBlock(ModBlocks.ZIRCONIUM_BLOCK, "Block of Zirconium");
        addBlock(ModBlocks.RAW_ZIRCONIUM_BLOCK, "Block of Raw Zirconium");
        addItem(ModItems.ZIRCONIUM_INGOT, "Zirconium Ingot");
        addItem(ModItems.RAW_ZIRCONIUM, "Raw Zirconium");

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
