package net.fifthbit.franciummod.block;

import net.fifthbit.franciummod.FranciumMod;
import net.fifthbit.franciummod.item.ModItems;
import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.fabricmc.fabric.api.object.builder.v1.block.FabricBlockSettings;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.item.BlockItem;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModBlocks {
    public static final Block FRANCIUM_ORE = registerBlock("francium_ore",
            new FranciumOreBlock(FabricBlockSettings.copyOf(Blocks.IRON_ORE)));

    public static final Block DEEPSLATE_FRANCIUM_ORE = registerBlock("deepslate_francium_ore",
            new FranciumOreBlock(FabricBlockSettings.copyOf(Blocks.DEEPSLATE_IRON_ORE)));

    private static Block registerBlock(String name, Block block) {
        registerBlockItem(name, block);
        return Registry.register(Registries.BLOCK, new Identifier(FranciumMod.MOD_ID, name), block);
    }

    private static void registerBlockItem(String name, Block block) {
        Registry.register(Registries.ITEM, new Identifier(FranciumMod.MOD_ID, name),
                new BlockItem(block, new FabricItemSettings()));
    }

    public static void registerBlocks() {
        FranciumMod.LOGGER.info("Registering blocks for " + FranciumMod.MOD_ID);

        // Add ores to natural blocks creative tab
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.NATURAL).register(entries -> {
            entries.add(FRANCIUM_ORE);
            entries.add(DEEPSLATE_FRANCIUM_ORE);
        });
    }
}