package kath.blocks;

import net.fabricmc.api.ModInitializer;

import net.minecraft.resources.Identifier;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BlockStocks implements ModInitializer {
	public static final String MOD_ID = "block_stocks";

	// This logger is used to write text to the console and the log file.
	// It is considered best practice to use your mod id as the logger's name.
	// That way, it's clear which mod wrote info, warnings, and errors.
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		StocksBlocks.initialize();

		int rand = Math.toIntExact(Math.round(Math.random() * 5));
		if (rand == 0)  {
			LOGGER.info("Blonks Stonks! (Block Stocks)");
		} else if (rand == 1) {
			LOGGER.info("Construction guy here. Where do want these stones? (Block Stocks)");
		} else if (rand == 2) {
			LOGGER.info("You know, I really don't know why I made bedrock variants. (Block Stocks)");
		} else if (rand == 3) {
			LOGGER.info("You do not even KNOW how hard that magma pillar was to make for NO REASON!");
			LOGGER.info("...I admit that I typed that while making it and it was because I'm just stupid (Block Stocks)");
		} else if (rand == 4) {
			LOGGER.info("I delayed myself playing the Silksong dlc until I finished coding in all the blocks I had textures for at the time. Which is 99 blocks. (Block Stocks)");
		} else if (rand == 5) {
			LOGGER.info("Fun fact! The cast iron block is just the anvil block particle texture with a border! (Block Stocks)");
		}
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
