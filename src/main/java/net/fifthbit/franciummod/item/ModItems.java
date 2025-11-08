package net.fifthbit.franciummod.item;

import net.fifthbit.franciummod.FranciumMod;
import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModItems {
    public static final Item RAW_FRANCIUM = registerItem("raw_francium",
            new RawFranciumItem(new FabricItemSettings()));

    private static Item registerItem(String name, Item item) {
        return Registry.register(Registries.ITEM, new Identifier(FranciumMod.MOD_ID, name), item);
    }

    public static void registerItems() {
        FranciumMod.LOGGER.info("Registering items for " + FranciumMod.MOD_ID);

        // Add raw francium to ingredients creative tab
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS).register(entries -> {
            entries.add(RAW_FRANCIUM);
        });
    }
}