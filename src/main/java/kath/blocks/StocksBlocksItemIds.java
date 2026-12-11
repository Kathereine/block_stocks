package kath.blocks;

import net.minecraft.references.BlockItemId;
import net.minecraft.resources.Identifier;

public class StocksBlocksItemIds {
    private static BlockItemId create(String name) {
        Identifier id = BlockStocks.id(name);
        return BlockItemId.create(id, id);
    }

    public static final BlockItemId ANDESITE_BRICKS = create("andesite_bricks");
    public static final BlockItemId ANDESITE_TILES = create("andesite_tiles");
    public static final BlockItemId CRACKED_ANDESITE_BRICKS = create("cracked_andesite_bricks");
    public static final BlockItemId MOSSY_ANDESITE_BRICKS = create("mossy_andesite_bricks");
    public static final BlockItemId CHISELED_ANDESITE = create("chiseled_andesite");
    public static final BlockItemId ANDESITE_PILLAR = create("andesite_pillar");
    public static final BlockItemId STONE_TILES = create("stone_tiles");
    public static final BlockItemId STONE_PILLAR = create("stone_pillar");
    public static final BlockItemId POLISHED_BEDROCK = create("polished_bedrock");
    public static final BlockItemId CHISELED_BEDROCK = create("chiseled_bedrock");
    public static final BlockItemId BEDROCK_PILLAR = create("bedrock_pillar");
    public static final BlockItemId POLISHED_OBSIDIAN = create("polished_obsidian");
    public static final BlockItemId OBSIDIAN_BRICKS = create("obsidian_bricks");
    public static final BlockItemId CHISELED_OBSIDIAN = create("chiseled_obsidian");
    public static final BlockItemId OBSIDIAN_PILLAR = create("obsidian_pillar");
    public static final BlockItemId OBSIDIAN_GLASS = create("obsidian_glass");
    public static final BlockItemId OBSIDIAN_GLASS_PANE = create("obsidian_glass_pane");
    public static final BlockItemId ANDESITE_BRICK_SLAB = create("andesite_brick_slab");
    public static final BlockItemId ANDESITE_BRICK_STAIRS = create("andesite_brick_stairs");
    public static final BlockItemId ANDESITE_BRICK_WALL = create("andesite_brick_wall");
    public static final BlockItemId POLISHED_BEDROCK_SLAB = create("polished_bedrock_slab");
    public static final BlockItemId POLISHED_BEDROCK_STAIRS = create("polished_bedrock_stairs");
    public static final BlockItemId POLISHED_OBSIDIAN_SLAB = create("polished_obsidian_slab");
    public static final BlockItemId POLISHED_OBSIDIAN_STAIRS = create("polished_obsidian_stairs");
    public static final BlockItemId OBSIDIAN_BRICK_SLAB = create("obsidian_brick_slab");
    public static final BlockItemId OBSIDIAN_BRICK_STAIRS = create("obsidian_brick_stairs");
    public static final BlockItemId OBSIDIAN_BRICK_WALL = create("obsidian_brick_wall");
    public static final BlockItemId CRYING_OBSIDIAN_BRICK_SLAB = create("crying_obsidian_brick_slab");
    public static final BlockItemId CRYING_OBSIDIAN_BRICK_STAIRS = create("crying_obsidian_brick_stairs");
    public static final BlockItemId CRYING_OBSIDIAN_BRICK_WALL = create("crying_obsidian_brick_wall");
    public static final BlockItemId MAGMA_BRICKS = create("magma_bricks");
    public static final BlockItemId CRACKED_MAGMA_BRICKS = create("cracked_magma_bricks");
    public static final BlockItemId CHISELED_MAGMA = create("chiseled_magma");
    public static final BlockItemId MAGMA_PILLAR = create("magma_pillar");
    public static final BlockItemId MAGMA_BRICK_SLAB = create("magma_brick_slab");
    public static final BlockItemId MAGMA_BRICK_STAIRS = create("magma_brick_stairs");
    public static final BlockItemId MAGMA_BRICK_WALL = create("magma_brick_wall");
    public static final BlockItemId CRYING_OBSIDIAN_BRICKS = create("crying_obsidian_bricks");
    public static final BlockItemId PRISMARINE_PILLAR = create("prismarine_pillar");
    public static final BlockItemId DARK_PRISMARINE_PILLAR = create("dark_prismarine_pillar");
    public static final BlockItemId MUD_BRICK_PILLAR = create("mud_brick_pillar");
}
