package kath.blocks.client.datagen;

import kath.blocks.StocksBlocks;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.model.TexturedModel;

public class StocksModelProvider extends FabricModelProvider {
    public StocksModelProvider(FabricPackOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators blockStateModelGenerator) {
        blockStateModelGenerator.createTrivialCube(StocksBlocks.CHISELED_BEDROCK);
        blockStateModelGenerator.createTrivialCube(StocksBlocks.CHISELED_OBSIDIAN);
        blockStateModelGenerator.createTrivialCube(StocksBlocks.CHISELED_MAGMA);
        blockStateModelGenerator.createGlassBlocks(StocksBlocks.OBSIDIAN_GLASS, StocksBlocks.OBSIDIAN_GLASS_PANE);
        blockStateModelGenerator.family(StocksBlocks.ANDESITE_BRICKS)
                .stairs(StocksBlocks.ANDESITE_BRICK_STAIRS)
                .slab(StocksBlocks.ANDESITE_BRICK_SLAB)
                .wall(StocksBlocks.ANDESITE_BRICK_WALL);
        blockStateModelGenerator.family(StocksBlocks.POLISHED_BEDROCK)
                .stairs(StocksBlocks.POLISHED_BEDROCK_STAIRS)
                .slab(StocksBlocks.POLISHED_BEDROCK_SLAB);
        blockStateModelGenerator.family(StocksBlocks.POLISHED_OBSIDIAN)
                .stairs(StocksBlocks.POLISHED_OBSIDIAN_STAIRS)
                .slab(StocksBlocks.POLISHED_OBSIDIAN_SLAB);
        blockStateModelGenerator.family(StocksBlocks.OBSIDIAN_BRICKS)
                .stairs(StocksBlocks.OBSIDIAN_BRICK_STAIRS)
                .slab(StocksBlocks.OBSIDIAN_BRICK_SLAB)
                .wall(StocksBlocks.OBSIDIAN_BRICK_WALL);
        blockStateModelGenerator.family(StocksBlocks.MAGMA_BRICKS)
                .stairs(StocksBlocks.MAGMA_BRICK_STAIRS)
                .slab(StocksBlocks.MAGMA_BRICK_SLAB)
                .wall(StocksBlocks.MAGMA_BRICK_WALL);
        blockStateModelGenerator.createTrivialCube(StocksBlocks.CRACKED_MAGMA_BRICKS);
        blockStateModelGenerator.family(StocksBlocks.CRYING_OBSIDIAN_BRICKS)
                .stairs(StocksBlocks.CRYING_OBSIDIAN_BRICK_STAIRS)
                .slab(StocksBlocks.CRYING_OBSIDIAN_BRICK_SLAB)
                .wall(StocksBlocks.CRYING_OBSIDIAN_BRICK_WALL);
        blockStateModelGenerator.createRotatedPillarWithHorizontalVariant(StocksBlocks.DARK_PRISMARINE_PILLAR, TexturedModel.COLUMN_ALT,TexturedModel.COLUMN_HORIZONTAL_ALT);
        blockStateModelGenerator.createRotatedPillarWithHorizontalVariant(StocksBlocks.MUD_BRICK_PILLAR, TexturedModel.COLUMN_ALT,TexturedModel.COLUMN_HORIZONTAL_ALT);
    }

    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerator) {}

    @Override
    public String getName() {
        return "StocksModelProvider";
    }
}
