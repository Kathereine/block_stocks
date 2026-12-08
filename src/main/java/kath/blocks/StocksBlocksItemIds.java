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
}
