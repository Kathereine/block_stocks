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
        // Basics
        blockStateModelGenerator.createTrivialCube(StocksBlocks.COVERED_DEEPSLATE_BRICKS);
        blockStateModelGenerator.createTrivialCube(StocksBlocks.BASALT_TILES);
        blockStateModelGenerator.createTrivialCube(StocksBlocks.SUGAR_CUBE);
        blockStateModelGenerator.createTrivialCube(StocksBlocks.SMOOTH_DRIPSTONE);
        blockStateModelGenerator.createTrivialCube(StocksBlocks.DRIPSTONE_TILES);
        blockStateModelGenerator.createTrivialCube(StocksBlocks.CHISELED_DRIPSTONE);
        blockStateModelGenerator.createTrivialCube(StocksBlocks.CRACKED_DRIPSTONE_BRICKS);
        blockStateModelGenerator.createTrivialCube(StocksBlocks.MOSSY_DRIPSTONE_BRICKS);
        blockStateModelGenerator.createTrivialCube(StocksBlocks.CAST_IRON_BLOCK);
        blockStateModelGenerator.createTrivialCube(StocksBlocks.CRACKED_DIORITE_BRICKS);
        blockStateModelGenerator.createTrivialCube(StocksBlocks.CRACKED_GRANITE_BRICKS);
        blockStateModelGenerator.createTrivialCube(StocksBlocks.MOSSY_DIORITE_BRICKS);
        blockStateModelGenerator.createTrivialCube(StocksBlocks.MOSSY_GRANITE_BRICKS);
        blockStateModelGenerator.createTrivialCube(StocksBlocks.CHISELED_GRANITE);
        blockStateModelGenerator.createTrivialCube(StocksBlocks.CHISELED_DIORITE);
        blockStateModelGenerator.createTrivialCube(StocksBlocks.GRANITE_TILES);
        blockStateModelGenerator.createTrivialCube(StocksBlocks.DIORITE_TILES);
        blockStateModelGenerator.createTrivialCube(StocksBlocks.CRACKED_MAGMA_BRICKS);
        blockStateModelGenerator.createTrivialCube(StocksBlocks.CHISELED_BEDROCK);
        blockStateModelGenerator.createTrivialCube(StocksBlocks.CHISELED_OBSIDIAN);
        blockStateModelGenerator.createTrivialCube(StocksBlocks.CHISELED_MAGMA);
        blockStateModelGenerator.createTrivialCube(StocksBlocks.CHISELED_BASALT);
        blockStateModelGenerator.createTrivialCube(StocksBlocks.CHISELED_RED_NETHER_BRICKS);
        blockStateModelGenerator.createTrivialCube(StocksBlocks.CRACKED_RED_NETHER_BRICKS);
        blockStateModelGenerator.createTrivialCube(StocksBlocks.CRACKED_TERRACOTTA_BRICKS);
        blockStateModelGenerator.createTrivialCube(StocksBlocks.CHISELED_TERRACOTTA);
        blockStateModelGenerator.createTrivialCube(StocksBlocks.CRACKED_YELLOW_TERRACOTTA_BRICKS);
        blockStateModelGenerator.createTrivialCube(StocksBlocks.YELLOW_CHISELED_TERRACOTTA);
        blockStateModelGenerator.createTrivialCube(StocksBlocks.CRACKED_LIGHT_GRAY_TERRACOTTA_BRICKS);
        blockStateModelGenerator.createTrivialCube(StocksBlocks.LIGHT_GRAY_CHISELED_TERRACOTTA);
        blockStateModelGenerator.createTrivialCube(StocksBlocks.CRACKED_SULFUR_BRICKS);
        blockStateModelGenerator.createTrivialCube(StocksBlocks.CRACKED_CINNABAR_BRICKS);
        blockStateModelGenerator.createTrivialCube(StocksBlocks.CRACKED_WHITE_TERRACOTTA_BRICKS);
        blockStateModelGenerator.createTrivialCube(StocksBlocks.WHITE_CHISELED_TERRACOTTA);
        blockStateModelGenerator.createTrivialCube(StocksBlocks.CRACKED_GREEN_TERRACOTTA_BRICKS);
        blockStateModelGenerator.createTrivialCube(StocksBlocks.GREEN_CHISELED_TERRACOTTA);
        blockStateModelGenerator.createTrivialCube(StocksBlocks.CRACKED_ORANGE_TERRACOTTA_BRICKS);
        blockStateModelGenerator.createTrivialCube(StocksBlocks.ORANGE_CHISELED_TERRACOTTA);
        blockStateModelGenerator.createTrivialCube(StocksBlocks.CRACKED_END_STONE_BRICKS);
        blockStateModelGenerator.createTrivialCube(StocksBlocks.CHISELED_PURPUR);
        blockStateModelGenerator.createTrivialCube(StocksBlocks.CHISELED_DARK_PRISMARINE);
        blockStateModelGenerator.createTrivialCube(StocksBlocks.CHISELED_PRISMARINE_BRICKS);
        blockStateModelGenerator.createTrivialCube(StocksBlocks.CHISELED_END_STONE);
        // Not Basic

        // Pillars
        blockStateModelGenerator.createRotatedPillarWithHorizontalVariant(StocksBlocks.DARK_PRISMARINE_PILLAR, TexturedModel.COLUMN_ALT,TexturedModel.COLUMN_HORIZONTAL_ALT);
        blockStateModelGenerator.createRotatedPillarWithHorizontalVariant(StocksBlocks.MUD_BRICK_PILLAR, TexturedModel.COLUMN_ALT,TexturedModel.COLUMN_HORIZONTAL_ALT);
        blockStateModelGenerator.createRotatedPillarWithHorizontalVariant(StocksBlocks.CAST_IRON_PILLAR, TexturedModel.COLUMN_ALT,TexturedModel.COLUMN_HORIZONTAL_ALT);
        blockStateModelGenerator.createRotatedPillarWithHorizontalVariant(StocksBlocks.DRIPSTONE_PILLAR, TexturedModel.COLUMN_ALT,TexturedModel.COLUMN_HORIZONTAL_ALT);
        blockStateModelGenerator.createRotatedPillarWithHorizontalVariant(StocksBlocks.RESIN_BRICK_PILLAR, TexturedModel.COLUMN_ALT,TexturedModel.COLUMN_HORIZONTAL_ALT);
        blockStateModelGenerator.createRotatedPillarWithHorizontalVariant(StocksBlocks.GRANITE_PILLAR, TexturedModel.COLUMN_ALT,TexturedModel.COLUMN_HORIZONTAL_ALT);
        blockStateModelGenerator.createRotatedPillarWithHorizontalVariant(StocksBlocks.DIORITE_PILLAR, TexturedModel.COLUMN_ALT,TexturedModel.COLUMN_HORIZONTAL_ALT);
        blockStateModelGenerator.createRotatedPillarWithHorizontalVariant(StocksBlocks.CARVED_BONE_BLOCK, TexturedModel.COLUMN_ALT,TexturedModel.COLUMN_HORIZONTAL_ALT);
        blockStateModelGenerator.createRotatedPillarWithHorizontalVariant(StocksBlocks.RED_CARVED_BONE_BLOCK, TexturedModel.COLUMN_ALT,TexturedModel.COLUMN_HORIZONTAL_ALT);
        blockStateModelGenerator.createRotatedPillarWithHorizontalVariant(StocksBlocks.ORANGE_CARVED_BONE_BLOCK, TexturedModel.COLUMN_ALT,TexturedModel.COLUMN_HORIZONTAL_ALT);
        blockStateModelGenerator.createRotatedPillarWithHorizontalVariant(StocksBlocks.YELLOW_CARVED_BONE_BLOCK, TexturedModel.COLUMN_ALT,TexturedModel.COLUMN_HORIZONTAL_ALT);
        blockStateModelGenerator.createRotatedPillarWithHorizontalVariant(StocksBlocks.LIME_CARVED_BONE_BLOCK, TexturedModel.COLUMN_ALT,TexturedModel.COLUMN_HORIZONTAL_ALT);
        blockStateModelGenerator.createRotatedPillarWithHorizontalVariant(StocksBlocks.GREEN_CARVED_BONE_BLOCK, TexturedModel.COLUMN_ALT,TexturedModel.COLUMN_HORIZONTAL_ALT);
        blockStateModelGenerator.createRotatedPillarWithHorizontalVariant(StocksBlocks.CYAN_CARVED_BONE_BLOCK, TexturedModel.COLUMN_ALT,TexturedModel.COLUMN_HORIZONTAL_ALT);
        blockStateModelGenerator.createRotatedPillarWithHorizontalVariant(StocksBlocks.LIGHT_BLUE_CARVED_BONE_BLOCK, TexturedModel.COLUMN_ALT,TexturedModel.COLUMN_HORIZONTAL_ALT);
        blockStateModelGenerator.createRotatedPillarWithHorizontalVariant(StocksBlocks.BLUE_CARVED_BONE_BLOCK, TexturedModel.COLUMN_ALT,TexturedModel.COLUMN_HORIZONTAL_ALT);
        blockStateModelGenerator.createRotatedPillarWithHorizontalVariant(StocksBlocks.PURPLE_CARVED_BONE_BLOCK, TexturedModel.COLUMN_ALT,TexturedModel.COLUMN_HORIZONTAL_ALT);
        blockStateModelGenerator.createRotatedPillarWithHorizontalVariant(StocksBlocks.MAGENTA_CARVED_BONE_BLOCK, TexturedModel.COLUMN_ALT,TexturedModel.COLUMN_HORIZONTAL_ALT);
        blockStateModelGenerator.createRotatedPillarWithHorizontalVariant(StocksBlocks.PINK_CARVED_BONE_BLOCK, TexturedModel.COLUMN_ALT,TexturedModel.COLUMN_HORIZONTAL_ALT);
        blockStateModelGenerator.createRotatedPillarWithHorizontalVariant(StocksBlocks.BROWN_CARVED_BONE_BLOCK, TexturedModel.COLUMN_ALT,TexturedModel.COLUMN_HORIZONTAL_ALT);
        blockStateModelGenerator.createRotatedPillarWithHorizontalVariant(StocksBlocks.BLACK_CARVED_BONE_BLOCK, TexturedModel.COLUMN_ALT,TexturedModel.COLUMN_HORIZONTAL_ALT);
        blockStateModelGenerator.createRotatedPillarWithHorizontalVariant(StocksBlocks.GRAY_CARVED_BONE_BLOCK, TexturedModel.COLUMN_ALT,TexturedModel.COLUMN_HORIZONTAL_ALT);
        blockStateModelGenerator.createRotatedPillarWithHorizontalVariant(StocksBlocks.LIGHT_GRAY_CARVED_BONE_BLOCK, TexturedModel.COLUMN_ALT,TexturedModel.COLUMN_HORIZONTAL_ALT);
        blockStateModelGenerator.createRotatedPillarWithHorizontalVariant(StocksBlocks.WHITE_CARVED_BONE_BLOCK, TexturedModel.COLUMN_ALT,TexturedModel.COLUMN_HORIZONTAL_ALT);
        blockStateModelGenerator.createRotatedPillarWithHorizontalVariant(StocksBlocks.TERRACOTTA_PILLAR, TexturedModel.COLUMN_ALT,TexturedModel.COLUMN_HORIZONTAL_ALT);
        blockStateModelGenerator.createRotatedPillarWithHorizontalVariant(StocksBlocks.YELLOW_TERRACOTTA_PILLAR, TexturedModel.COLUMN_ALT,TexturedModel.COLUMN_HORIZONTAL_ALT);
        blockStateModelGenerator.createRotatedPillarWithHorizontalVariant(StocksBlocks.LIGHT_GRAY_TERRACOTTA_PILLAR, TexturedModel.COLUMN_ALT,TexturedModel.COLUMN_HORIZONTAL_ALT);
        blockStateModelGenerator.createRotatedPillarWithHorizontalVariant(StocksBlocks.SULFUR_PILLAR, TexturedModel.COLUMN_ALT,TexturedModel.COLUMN_HORIZONTAL_ALT);
        blockStateModelGenerator.createRotatedPillarWithHorizontalVariant(StocksBlocks.CINNABAR_PILLAR, TexturedModel.COLUMN_ALT,TexturedModel.COLUMN_HORIZONTAL_ALT);
        blockStateModelGenerator.createRotatedPillarWithHorizontalVariant(StocksBlocks.WHITE_TERRACOTTA_PILLAR, TexturedModel.COLUMN_ALT,TexturedModel.COLUMN_HORIZONTAL_ALT);
        blockStateModelGenerator.createRotatedPillarWithHorizontalVariant(StocksBlocks.GREEN_TERRACOTTA_PILLAR, TexturedModel.COLUMN_ALT,TexturedModel.COLUMN_HORIZONTAL_ALT);
        blockStateModelGenerator.createRotatedPillarWithHorizontalVariant(StocksBlocks.ORANGE_TERRACOTTA_PILLAR, TexturedModel.COLUMN_ALT,TexturedModel.COLUMN_HORIZONTAL_ALT);
        blockStateModelGenerator.createRotatedPillarWithHorizontalVariant(StocksBlocks.END_STONE_PILLAR, TexturedModel.COLUMN_ALT,TexturedModel.COLUMN_HORIZONTAL_ALT);

        // Families
        blockStateModelGenerator.family(StocksBlocks.BASALT_BRICKS)
                .stairs(StocksBlocks.BASALT_BRICK_STAIRS)
                .slab(StocksBlocks.BASALT_BRICK_SLAB)
                .wall(StocksBlocks.BASALT_BRICK_WALL);
        blockStateModelGenerator.family(StocksBlocks.POLISHED_DRIPSTONE)
                .stairs(StocksBlocks.POLISHED_DRIPSTONE_STAIRS)
                .slab(StocksBlocks.POLISHED_DRIPSTONE_SLAB);
        blockStateModelGenerator.family(StocksBlocks.DRIPSTONE_BRICKS)
                .stairs(StocksBlocks.DRIPSTONE_BRICK_STAIRS)
                .slab(StocksBlocks.DRIPSTONE_BRICK_SLAB)
                .wall(StocksBlocks.DRIPSTONE_BRICK_WALL);
        blockStateModelGenerator.family(StocksBlocks.GRANITE_BRICKS)
                .stairs(StocksBlocks.GRANITE_BRICK_STAIRS)
                .slab(StocksBlocks.GRANITE_BRICK_SLAB)
                .wall(StocksBlocks.GRANITE_BRICK_WALL);
        blockStateModelGenerator.family(StocksBlocks.DIORITE_BRICKS)
                .stairs(StocksBlocks.DIORITE_BRICK_STAIRS)
                .slab(StocksBlocks.DIORITE_BRICK_SLAB)
                .wall(StocksBlocks.DIORITE_BRICK_WALL);
        blockStateModelGenerator.family(StocksBlocks.CRYING_OBSIDIAN_BRICKS)
                .stairs(StocksBlocks.CRYING_OBSIDIAN_BRICK_STAIRS)
                .slab(StocksBlocks.CRYING_OBSIDIAN_BRICK_SLAB)
                .wall(StocksBlocks.CRYING_OBSIDIAN_BRICK_WALL);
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
        blockStateModelGenerator.family(StocksBlocks.TERRACOTTA_BRICKS)
            .stairs (StocksBlocks.TERRACOTTA_BRICK_STAIRS)
            .slab(StocksBlocks.TERRACOTTA_BRICK_SLAB)
            .wall(StocksBlocks.TERRACOTTA_BRICK_WALL);
        blockStateModelGenerator.family(StocksBlocks.YELLOW_TERRACOTTA_BRICKS)
            .stairs (StocksBlocks.YELLOW_TERRACOTTA_BRICK_STAIRS)
            .slab(StocksBlocks.YELLOW_TERRACOTTA_BRICK_SLAB)
            .wall(StocksBlocks.YELLOW_TERRACOTTA_BRICK_WALL);
        blockStateModelGenerator.family(StocksBlocks.LIGHT_GRAY_TERRACOTTA_BRICKS)
            .stairs (StocksBlocks.LIGHT_GRAY_TERRACOTTA_BRICK_STAIRS)
            .slab(StocksBlocks.LIGHT_GRAY_TERRACOTTA_BRICK_SLAB)
            .wall(StocksBlocks.LIGHT_GRAY_TERRACOTTA_BRICK_WALL);
        blockStateModelGenerator.family(StocksBlocks.WHITE_TERRACOTTA_BRICKS)
                .stairs (StocksBlocks.WHITE_TERRACOTTA_BRICK_STAIRS)
                .slab(StocksBlocks.WHITE_TERRACOTTA_BRICK_SLAB)
                .wall(StocksBlocks.WHITE_TERRACOTTA_BRICK_WALL);
        blockStateModelGenerator.family(StocksBlocks.GREEN_TERRACOTTA_BRICKS)
                .stairs (StocksBlocks.GREEN_TERRACOTTA_BRICK_STAIRS)
                .slab(StocksBlocks.GREEN_TERRACOTTA_BRICK_SLAB)
                .wall(StocksBlocks.GREEN_TERRACOTTA_BRICK_WALL);
        blockStateModelGenerator.family(StocksBlocks.ORANGE_TERRACOTTA_BRICKS)
                .stairs (StocksBlocks.ORANGE_TERRACOTTA_BRICK_STAIRS)
                .slab(StocksBlocks.ORANGE_TERRACOTTA_BRICK_SLAB)
                .wall(StocksBlocks.ORANGE_TERRACOTTA_BRICK_WALL);
        // Gosh stickin' whatever
        blockStateModelGenerator.createGlassBlocks(StocksBlocks.OBSIDIAN_GLASS, StocksBlocks.OBSIDIAN_GLASS_PANE);
    }

    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerator) {}

    @Override
    public String getName() {
        return "StocksModelProvider";
    }
}
