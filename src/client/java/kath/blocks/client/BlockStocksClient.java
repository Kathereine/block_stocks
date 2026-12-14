package kath.blocks.client;

import kath.blocks.BlockStocks;
import kath.blocks.StocksBlocks;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.BlockColorRegistry;
import net.fabricmc.fabric.api.resource.v1.ResourceLoader;
import net.fabricmc.fabric.api.resource.v1.pack.PackActivationType;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.color.block.BlockTintSource;
import net.minecraft.client.renderer.block.BlockAndTintGetter;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.util.ARGB;
import net.minecraft.world.level.block.state.BlockState;

import java.util.List;

import static kath.blocks.BlockStocks.id;

public class BlockStocksClient implements ClientModInitializer {

	@Override
	public void onInitializeClient() {

		ResourceLoader.registerBuiltinPack(id("matching_terracotta"), FabricLoader.getInstance().getModContainer(BlockStocks.MOD_ID).orElseThrow(), Component.translatable("resourcePack.block_stocks.matching_terracotta.name"), PackActivationType.NORMAL);

		BlockColorRegistry.register(List.of(new BlockTintSource() {
			@Override
			public int color(BlockState state) {
				return ARGB.opaque(0x1e55ff);
			}

			@Override
			public int colorInWorld(BlockState state, BlockAndTintGetter level, BlockPos pos) {
				if (level.hasBiomes()) {
					return level.getBiomeFabric(pos).value().getWaterColor();
				} else {
					return ARGB.opaque(0x1e55ff);
				}
			}
		}), StocksBlocks.PRISMARINE_PILLAR);
	}
}