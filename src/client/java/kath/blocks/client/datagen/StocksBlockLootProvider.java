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
        dropSelf(StocksBlocks.CHISELED_BASALT);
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
        dropSelf(StocksBlocks.CHISELED_RED_NETHER_BRICKS);
        dropSelf(StocksBlocks.CRACKED_RED_NETHER_BRICKS);
        dropSelf(StocksBlocks.RESIN_BRICK_PILLAR);
        dropSelf(StocksBlocks.COVERED_DEEPSLATE_BRICKS);
        dropSelf(StocksBlocks.BASALT_BRICKS);
        add(StocksBlocks.BASALT_BRICK_SLAB,createSlabItemTable(StocksBlocks.BASALT_BRICK_SLAB));
        dropSelf(StocksBlocks.BASALT_BRICK_STAIRS);
        dropSelf(StocksBlocks.BASALT_BRICK_WALL);
        dropSelf(StocksBlocks.BASALT_TILES);
        dropSelf(StocksBlocks.SUGAR_CUBE);
        dropSelf(StocksBlocks.SMOOTH_DRIPSTONE);
        dropSelf(StocksBlocks.POLISHED_DRIPSTONE);
        add(StocksBlocks.POLISHED_DRIPSTONE_SLAB,createSlabItemTable(StocksBlocks.POLISHED_DRIPSTONE_SLAB));
        dropSelf(StocksBlocks.POLISHED_DRIPSTONE_STAIRS);
        dropSelf(StocksBlocks.DRIPSTONE_PILLAR);
        dropSelf(StocksBlocks.DRIPSTONE_TILES);
        dropSelf(StocksBlocks.CHISELED_DRIPSTONE);
        dropSelf(StocksBlocks.DRIPSTONE_BRICKS);
        dropSelf(StocksBlocks.MOSSY_DRIPSTONE_BRICKS);
        dropSelf(StocksBlocks.CRACKED_DRIPSTONE_BRICKS);
        dropSelf(StocksBlocks.DRIPSTONE_BRICK_STAIRS);
        add(StocksBlocks.DRIPSTONE_BRICK_SLAB,createSlabItemTable(StocksBlocks.DRIPSTONE_BRICK_SLAB));
        dropSelf(StocksBlocks.DRIPSTONE_BRICK_WALL);
        dropSelf(StocksBlocks.CAST_IRON_BLOCK);
        dropSelf(StocksBlocks.CAST_IRON_PILLAR);
        dropSelf(StocksBlocks.CARVED_BONE_BLOCK);
        dropSelf(StocksBlocks.RED_CARVED_BONE_BLOCK);
        dropSelf(StocksBlocks.ORANGE_CARVED_BONE_BLOCK);
        dropSelf(StocksBlocks.YELLOW_CARVED_BONE_BLOCK);
        dropSelf(StocksBlocks.LIME_CARVED_BONE_BLOCK);
        dropSelf(StocksBlocks.GREEN_CARVED_BONE_BLOCK);
        dropSelf(StocksBlocks.CYAN_CARVED_BONE_BLOCK);
        dropSelf(StocksBlocks.LIGHT_BLUE_CARVED_BONE_BLOCK);
        dropSelf(StocksBlocks.BLUE_CARVED_BONE_BLOCK);
        dropSelf(StocksBlocks.PURPLE_CARVED_BONE_BLOCK);
        dropSelf(StocksBlocks.MAGENTA_CARVED_BONE_BLOCK);
        dropSelf(StocksBlocks.PINK_CARVED_BONE_BLOCK);
        dropSelf(StocksBlocks.BROWN_CARVED_BONE_BLOCK);
        dropSelf(StocksBlocks.BLACK_CARVED_BONE_BLOCK);
        dropSelf(StocksBlocks.GRAY_CARVED_BONE_BLOCK);
        dropSelf(StocksBlocks.LIGHT_GRAY_CARVED_BONE_BLOCK);
        dropSelf(StocksBlocks.WHITE_CARVED_BONE_BLOCK);
        dropSelf(StocksBlocks.GRANITE_BRICKS);
        add(StocksBlocks.GRANITE_BRICK_SLAB,createSlabItemTable(StocksBlocks.GRANITE_BRICK_SLAB));
        dropSelf(StocksBlocks.GRANITE_BRICK_STAIRS);
        dropSelf(StocksBlocks.GRANITE_TILES);
        dropSelf(StocksBlocks.GRANITE_PILLAR);
        dropSelf(StocksBlocks.GRANITE_BRICK_WALL);
        dropSelf(StocksBlocks.MOSSY_GRANITE_BRICKS);
        dropSelf(StocksBlocks.CHISELED_GRANITE);
        dropSelf(StocksBlocks.CRACKED_GRANITE_BRICKS);
        dropSelf(StocksBlocks.DIORITE_BRICKS);
        add(StocksBlocks.DIORITE_BRICK_SLAB,createSlabItemTable(StocksBlocks.DIORITE_BRICK_SLAB));
        dropSelf(StocksBlocks.DIORITE_BRICK_STAIRS);
        dropSelf(StocksBlocks.DIORITE_TILES);
        dropSelf(StocksBlocks.DIORITE_PILLAR);
        dropSelf(StocksBlocks.DIORITE_BRICK_WALL);
        dropSelf(StocksBlocks.MOSSY_DIORITE_BRICKS);
        dropSelf(StocksBlocks.CHISELED_DIORITE);
        dropSelf(StocksBlocks.CRACKED_DIORITE_BRICKS);
        dropSelf(StocksBlocks.TERRACOTTA_BRICKS);
        dropSelf(StocksBlocks.TERRACOTTA_BRICK_STAIRS);
        add(StocksBlocks.TERRACOTTA_BRICK_SLAB,createSlabItemTable(StocksBlocks.TERRACOTTA_BRICK_SLAB));
        dropSelf(StocksBlocks.TERRACOTTA_BRICK_WALL);
        dropSelf(StocksBlocks.TERRACOTTA_PILLAR);
        dropSelf(StocksBlocks.CHISELED_TERRACOTTA);
        dropSelf(StocksBlocks.CRACKED_TERRACOTTA_BRICKS);
        dropSelf(StocksBlocks.YELLOW_TERRACOTTA_BRICKS);
        dropSelf(StocksBlocks.YELLOW_TERRACOTTA_BRICK_STAIRS);
        add(StocksBlocks.YELLOW_TERRACOTTA_BRICK_SLAB,createSlabItemTable(StocksBlocks.YELLOW_TERRACOTTA_BRICK_SLAB));
        dropSelf(StocksBlocks.YELLOW_TERRACOTTA_BRICK_WALL);
        dropSelf(StocksBlocks.YELLOW_TERRACOTTA_PILLAR);
        dropSelf(StocksBlocks.YELLOW_CHISELED_TERRACOTTA);
        dropSelf(StocksBlocks.CRACKED_YELLOW_TERRACOTTA_BRICKS);
        dropSelf(StocksBlocks.LIGHT_GRAY_TERRACOTTA_BRICKS);
        dropSelf(StocksBlocks.LIGHT_GRAY_TERRACOTTA_BRICK_STAIRS);
        add(StocksBlocks.LIGHT_GRAY_TERRACOTTA_BRICK_SLAB,createSlabItemTable(StocksBlocks.LIGHT_GRAY_TERRACOTTA_BRICK_SLAB));
        dropSelf(StocksBlocks.LIGHT_GRAY_TERRACOTTA_BRICK_WALL);
        dropSelf(StocksBlocks.LIGHT_GRAY_TERRACOTTA_PILLAR);
        dropSelf(StocksBlocks.LIGHT_GRAY_CHISELED_TERRACOTTA);
        dropSelf(StocksBlocks.CRACKED_LIGHT_GRAY_TERRACOTTA_BRICKS);

    }
}
