package net.fifthbit.franciummod;

import net.fifthbit.franciummod.item.ModItems;
import net.fifthbit.franciummod.block.ModBlocks;
import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class FranciumMod implements ModInitializer {
	public static final String MOD_ID = "franciummod";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		LOGGER.info("Initializing Francium Mod - Handle with extreme caution!");

		ModItems.registerItems();
		ModBlocks.registerBlocks();
	}
}