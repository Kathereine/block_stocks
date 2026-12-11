package kath.blocks.client;

import kath.blocks.StocksBlocks;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.BlockColorRegistry;
import net.minecraft.client.color.block.BlockTintSource;
import net.minecraft.client.renderer.block.BlockAndTintGetter;
import net.minecraft.core.BlockPos;
import net.minecraft.util.ARGB;
import net.minecraft.world.level.block.state.BlockState;

import java.util.List;

public class BlockStocksClient implements ClientModInitializer {

	@Override
	public void onInitializeClient() {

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