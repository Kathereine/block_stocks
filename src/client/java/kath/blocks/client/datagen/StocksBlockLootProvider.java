package kath.blocks.client.datagen;

import kath.blocks.StocksBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootSubProvider;
import net.minecraft.core.HolderLookup;

import java.util.concurrent.CompletableFuture;

public class StocksBlockLootProvider extends FabricBlockLootSubProvider {
    public StocksBlockLootProvider(FabricPackOutput dataOutput, CompletableFuture<HolderLookup.Provider> registryLookup) {
        super(dataOutput, registryLookup);
    }

    @Override
    public void generate() {
        dropSelf(StocksBlocks.POLISHED_OBSIDIAN);
        dropSelf(StocksBlocks.CHISELED_OBSIDIAN);
        dropSelf(StocksBlocks.OBSIDIAN_BRICKS);
        dropSelf(StocksBlocks.OBSIDIAN_PILLAR);
        add(StocksBlocks.ANDESITE_BRICK_SLAB,createSlabItemTable(StocksBlocks.ANDESITE_BRICK_SLAB));
        dropSelf(StocksBlocks.ANDESITE_BRICK_STAIRS);
        dropSelf(StocksBlocks.ANDESITE_BRICK_WALL);
        dropWhenSilkTouch(StocksBlocks.OBSIDIAN_GLASS);
        dropWhenSilkTouch(StocksBlocks.OBSIDIAN_GLASS_PANE);
        dropSelf(StocksBlocks.POLISHED_OBSIDIAN_STAIRS);
        add(StocksBlocks.POLISHED_OBSIDIAN_SLAB,createSlabItemTable(StocksBlocks.POLISHED_OBSIDIAN_SLAB));
        add(StocksBlocks.OBSIDIAN_BRICK_SLAB,createSlabItemTable(StocksBlocks.OBSIDIAN_BRICK_SLAB));
        dropSelf(StocksBlocks.OBSIDIAN_BRICK_STAIRS);
        dropSelf(StocksBlocks.OBSIDIAN_BRICK_WALL);
        add(StocksBlocks.CRYING_OBSIDIAN_BRICK_SLAB,createSlabItemTable(StocksBlocks.CRYING_OBSIDIAN_BRICK_SLAB));
        dropSelf(StocksBlocks.CRYING_OBSIDIAN_BRICK_STAIRS);
        dropSelf(StocksBlocks.CRYING_OBSIDIAN_BRICK_WALL);
        dropSelf(StocksBlocks.CRYING_OBSIDIAN_BRICKS);
        add(StocksBlocks.MAGMA_BRICK_SLAB,createSlabItemTable(StocksBlocks.MAGMA_BRICK_SLAB));
        dropSelf(StocksBlocks.MAGMA_BRICK_STAIRS);
        dropSelf(StocksBlocks.MAGMA_BRICK_WALL);
        dropSelf(StocksBlocks.MAGMA_BRICKS);
        dropSelf(StocksBlocks.CRACKED_MAGMA_BRICKS);
        dropSelf(StocksBlocks.CHISELED_MAGMA);
        dropSelf(StocksBlocks.MAGMA_PILLAR);
        dropSelf(StocksBlocks.MUD_BRICK_PILLAR);
        dropSelf(StocksBlocks.DARK_PRISMARINE_PILLAR);
        dropSelf(StocksBlocks.PRISMARINE_PILLAR);
    }
}
