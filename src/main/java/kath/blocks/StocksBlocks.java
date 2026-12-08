package kath.blocks;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.references.BlockItemId;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;

import java.util.function.Function;

public class StocksBlocks {
    private static Block register(ResourceKey<Block> id, Function<BlockBehaviour.Properties, Block> blockFactory, BlockBehaviour.Properties properties) {
        Block block = blockFactory.apply(properties.setId(id));

        return Registry.register(BuiltInRegistries.BLOCK, id, block);
    }

    private static Block register(BlockItemId id, Function<BlockBehaviour.Properties, Block> blockFactory, BlockBehaviour.Properties properties) {
        Block block = register(id.block(), blockFactory, properties);

        BlockItem blockItem = new BlockItem(block, new Item.Properties().useBlockDescriptionPrefix().setId(id.item()));
        Registry.register(BuiltInRegistries.ITEM, id.item(), blockItem);

        return block;
    }

    public static final Block ANDESITE_BRICKS = register(StocksBlocksItemIds.ANDESITE_BRICKS, Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.POLISHED_ANDESITE));
    public static final Block ANDESITE_TILES = register(StocksBlocksItemIds.ANDESITE_TILES, Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.POLISHED_ANDESITE));
    public static final Block MOSSY_ANDESITE_BRICKS = register(StocksBlocksItemIds.MOSSY_ANDESITE_BRICKS, Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.POLISHED_ANDESITE));
    public static final Block CRACKED_ANDESITE_BRICKS = register(StocksBlocksItemIds.CRACKED_ANDESITE_BRICKS, Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.POLISHED_ANDESITE));
    public static final Block CHISELED_ANDESITE = register(StocksBlocksItemIds.CHISELED_ANDESITE, Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.POLISHED_ANDESITE));
    public static final Block ANDESITE_PILLAR = register(StocksBlocksItemIds.ANDESITE_PILLAR, RotatedPillarBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.POLISHED_ANDESITE));
    public static final Block STONE_TILES = register(StocksBlocksItemIds.STONE_TILES, Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BRICKS));
    public static final Block STONE_PILLAR = register(StocksBlocksItemIds.STONE_PILLAR, RotatedPillarBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BRICKS));
    public static final Block POLISHED_BEDROCK = register(StocksBlocksItemIds.POLISHED_BEDROCK, Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.BEDROCK));
    public static final Block CHISELED_BEDROCK = register(StocksBlocksItemIds.CHISELED_BEDROCK, Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.BEDROCK));
    public static final Block BEDROCK_PILLAR = register(StocksBlocksItemIds.BEDROCK_PILLAR, RotatedPillarBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.BEDROCK));

    public static void initialize() {
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.BUILDING_BLOCKS).register((creativeTab) -> {
            creativeTab.insertAfter(Items.POLISHED_ANDESITE_SLAB,StocksBlocks.ANDESITE_BRICKS.asItem());
            creativeTab.insertAfter(StocksBlocks.ANDESITE_BRICKS.asItem(),StocksBlocks.ANDESITE_TILES.asItem());
            creativeTab.insertAfter(StocksBlocks.ANDESITE_TILES.asItem(),StocksBlocks.ANDESITE_PILLAR.asItem());
            creativeTab.insertAfter(StocksBlocks.ANDESITE_PILLAR.asItem(),StocksBlocks.CHISELED_ANDESITE.asItem());
            creativeTab.insertAfter(StocksBlocks.CHISELED_ANDESITE.asItem(),StocksBlocks.CRACKED_ANDESITE_BRICKS.asItem());
            creativeTab.insertAfter(StocksBlocks.CRACKED_ANDESITE_BRICKS.asItem(),StocksBlocks.MOSSY_ANDESITE_BRICKS.asItem());
            creativeTab.insertAfter(Items.CHISELED_STONE_BRICKS,StocksBlocks.STONE_TILES.asItem());
            creativeTab.insertAfter(StocksBlocks.STONE_TILES.asItem(),StocksBlocks.STONE_PILLAR.asItem());
        });
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.NATURAL_BLOCKS).register((creativeTab) -> {
            creativeTab.insertAfter(Items.BEDROCK,StocksBlocks.POLISHED_BEDROCK.asItem());
            creativeTab.insertAfter(StocksBlocks.POLISHED_BEDROCK.asItem(),StocksBlocks.CHISELED_BEDROCK.asItem());
            creativeTab.insertAfter(StocksBlocks.CHISELED_BEDROCK.asItem(),StocksBlocks.BEDROCK_PILLAR.asItem());
        });
    }
}
