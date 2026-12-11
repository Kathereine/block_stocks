package kath.blocks;

import kath.blocks.stockedBlocks.*;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.BlockFamily;
import net.minecraft.references.BlockItemId;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;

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
    public static final Block POLISHED_OBSIDIAN = register(StocksBlocksItemIds.POLISHED_OBSIDIAN, Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.OBSIDIAN).destroyTime((Blocks.OBSIDIAN.defaultDestroyTime()/4)*3));
    public static final Block OBSIDIAN_BRICKS = register(StocksBlocksItemIds.OBSIDIAN_BRICKS, Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.OBSIDIAN).destroyTime((Blocks.OBSIDIAN.defaultDestroyTime()/4)*3));
    public static final Block CHISELED_OBSIDIAN = register(StocksBlocksItemIds.CHISELED_OBSIDIAN, CryingObsidianBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.CRYING_OBSIDIAN).destroyTime((Blocks.OBSIDIAN.defaultDestroyTime()/4)*3));
    public static final Block CRYING_OBSIDIAN_BRICKS = register(StocksBlocksItemIds.CRYING_OBSIDIAN_BRICKS, CryingObsidianBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.CRYING_OBSIDIAN).destroyTime((Blocks.OBSIDIAN.defaultDestroyTime()/4)*3));
    public static final Block OBSIDIAN_GLASS = register(StocksBlocksItemIds.OBSIDIAN_GLASS, TransparentBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.OBSIDIAN).destroyTime(Blocks.OBSIDIAN.defaultDestroyTime()/2).sound(SoundType.GLASS).instrument(NoteBlockInstrument.HAT).noOcclusion().isValidSpawn(Blocks::never).isRedstoneConductor(Blocks::never).isSuffocating(Blocks::never));
    public static final Block OBSIDIAN_GLASS_PANE = register(StocksBlocksItemIds.OBSIDIAN_GLASS_PANE, IronBarsBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.OBSIDIAN).destroyTime(Blocks.OBSIDIAN.defaultDestroyTime()/2).sound(SoundType.GLASS).instrument(NoteBlockInstrument.HAT).noOcclusion().isValidSpawn(Blocks::never).isRedstoneConductor(Blocks::never).isSuffocating(Blocks::never));
    public static final Block OBSIDIAN_PILLAR = register(StocksBlocksItemIds.OBSIDIAN_PILLAR, RotatedPillarBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.OBSIDIAN).destroyTime((Blocks.OBSIDIAN.defaultDestroyTime()/4)*3));
    public static final Block ANDESITE_BRICK_SLAB = register(StocksBlocksItemIds.ANDESITE_BRICK_SLAB, SlabBlock::new, BlockBehaviour.Properties.ofFullCopy(StocksBlocks.ANDESITE_BRICKS));
    public static final Block ANDESITE_BRICK_STAIRS = register(StocksBlocksItemIds.ANDESITE_BRICK_STAIRS, settings -> new StairBlock(ANDESITE_BRICKS.defaultBlockState(), settings), BlockBehaviour.Properties.ofFullCopy(StocksBlocks.ANDESITE_BRICKS));
    public static final Block ANDESITE_BRICK_WALL = register(StocksBlocksItemIds.ANDESITE_BRICK_WALL, WallBlock::new, BlockBehaviour.Properties.ofFullCopy(StocksBlocks.ANDESITE_BRICKS));
    public static final Block POLISHED_BEDROCK_SLAB = register(StocksBlocksItemIds.POLISHED_BEDROCK_SLAB, SlabBlock::new, BlockBehaviour.Properties.ofFullCopy(StocksBlocks.POLISHED_BEDROCK));
    public static final Block POLISHED_BEDROCK_STAIRS = register(StocksBlocksItemIds.POLISHED_BEDROCK_STAIRS, settings -> new StairBlock(ANDESITE_BRICKS.defaultBlockState(), settings), BlockBehaviour.Properties.ofFullCopy(StocksBlocks.POLISHED_BEDROCK));
    public static final Block POLISHED_OBSIDIAN_SLAB = register(StocksBlocksItemIds.POLISHED_OBSIDIAN_SLAB, SlabBlock::new, BlockBehaviour.Properties.ofFullCopy(StocksBlocks.POLISHED_OBSIDIAN));
    public static final Block POLISHED_OBSIDIAN_STAIRS = register(StocksBlocksItemIds.POLISHED_OBSIDIAN_STAIRS, settings -> new StairBlock(ANDESITE_BRICKS.defaultBlockState(), settings), BlockBehaviour.Properties.ofFullCopy(StocksBlocks.POLISHED_OBSIDIAN));
    public static final Block OBSIDIAN_BRICK_SLAB = register(StocksBlocksItemIds.OBSIDIAN_BRICK_SLAB, SlabBlock::new, BlockBehaviour.Properties.ofFullCopy(StocksBlocks.OBSIDIAN_BRICKS));
    public static final Block OBSIDIAN_BRICK_STAIRS = register(StocksBlocksItemIds.OBSIDIAN_BRICK_STAIRS, settings -> new StairBlock(OBSIDIAN_BRICKS.defaultBlockState(), settings), BlockBehaviour.Properties.ofFullCopy(StocksBlocks.OBSIDIAN_BRICKS));
    public static final Block OBSIDIAN_BRICK_WALL = register(StocksBlocksItemIds.OBSIDIAN_BRICK_WALL, WallBlock::new, BlockBehaviour.Properties.ofFullCopy(StocksBlocks.OBSIDIAN_BRICKS));
    public static final Block CRYING_OBSIDIAN_BRICK_SLAB = register(StocksBlocksItemIds.CRYING_OBSIDIAN_BRICK_SLAB, CryingSlab::new, BlockBehaviour.Properties.ofFullCopy(StocksBlocks.CRYING_OBSIDIAN_BRICKS));
    public static final Block CRYING_OBSIDIAN_BRICK_STAIRS = register(StocksBlocksItemIds.CRYING_OBSIDIAN_BRICK_STAIRS, settings -> new CryingStairs(CRYING_OBSIDIAN_BRICKS.defaultBlockState(), settings), BlockBehaviour.Properties.ofFullCopy(StocksBlocks.CRYING_OBSIDIAN_BRICKS));
    public static final Block CRYING_OBSIDIAN_BRICK_WALL = register(StocksBlocksItemIds.CRYING_OBSIDIAN_BRICK_WALL, CryingWall::new, BlockBehaviour.Properties.ofFullCopy(StocksBlocks.CRYING_OBSIDIAN_BRICKS));
    public static final Block MAGMA_BRICKS = register(StocksBlocksItemIds.MAGMA_BRICKS, MagmaBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.MAGMA_BLOCK));
    public static final Block CRACKED_MAGMA_BRICKS = register(StocksBlocksItemIds.CRACKED_MAGMA_BRICKS, MagmaBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.MAGMA_BLOCK));
    public static final Block CHISELED_MAGMA = register(StocksBlocksItemIds.CHISELED_MAGMA, MagmaBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.MAGMA_BLOCK));
    public static final Block MAGMA_PILLAR = register(StocksBlocksItemIds.MAGMA_PILLAR, MagmaPillar::new, BlockBehaviour.Properties.ofFullCopy(Blocks.MAGMA_BLOCK));
    public static final Block MAGMA_BRICK_SLAB = register(StocksBlocksItemIds.MAGMA_BRICK_SLAB, MagmaSlab::new, BlockBehaviour.Properties.ofFullCopy(StocksBlocks.MAGMA_BRICKS));
    public static final Block MAGMA_BRICK_STAIRS = register(StocksBlocksItemIds.MAGMA_BRICK_STAIRS, settings -> new MagmaStairs(MAGMA_BRICKS.defaultBlockState(), settings), BlockBehaviour.Properties.ofFullCopy(StocksBlocks.MAGMA_BRICKS));
    public static final Block MAGMA_BRICK_WALL = register(StocksBlocksItemIds.MAGMA_BRICK_WALL, MagmaWall::new, BlockBehaviour.Properties.ofFullCopy(StocksBlocks.MAGMA_BRICKS));
    public static final Block PRISMARINE_PILLAR  = register(StocksBlocksItemIds.PRISMARINE_PILLAR, FacingPillar::new, BlockBehaviour.Properties.ofFullCopy(Blocks.PRISMARINE_BRICKS));
    public static final Block DARK_PRISMARINE_PILLAR  = register(StocksBlocksItemIds.DARK_PRISMARINE_PILLAR, RotatedPillarBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.DARK_PRISMARINE));
    public static final Block MUD_BRICK_PILLAR = register(StocksBlocksItemIds.MUD_BRICK_PILLAR, RotatedPillarBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.MUD_BRICKS));


    // Block Families
    public static final BlockFamily POLISHED_ANDESITE_STOCKS =
            new BlockFamily.Builder(Blocks.POLISHED_ANDESITE)
                    .bricks(ANDESITE_BRICKS)
                    .pillar(ANDESITE_PILLAR)
                    .generateStonecutterRecipe()
                    .getFamily();
    public static final BlockFamily ANDESITE_BRICK_FAMILY =
            new BlockFamily.Builder(ANDESITE_BRICKS)
                    .stairs(ANDESITE_BRICK_STAIRS)
                    .slab(ANDESITE_BRICK_SLAB)
                    .wall(ANDESITE_BRICK_WALL)
                    .tiles(ANDESITE_TILES)
                    .cracked(CRACKED_ANDESITE_BRICKS)
                    .generateStonecutterRecipe()
                    .getFamily();
    public static final BlockFamily MAGMA_BRICK_FAMILY =
            new BlockFamily.Builder(MAGMA_BRICKS)
                    .stairs(MAGMA_BRICK_STAIRS)
                    .slab(MAGMA_BRICK_SLAB)
                    .wall(MAGMA_BRICK_WALL)
                    .cracked(CRACKED_MAGMA_BRICKS)
                    .chiseled(CHISELED_MAGMA)
                    .pillar(MAGMA_PILLAR)
                    .generateStonecutterRecipe()
                    .getFamily();

    public static void initialize() {
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.BUILDING_BLOCKS).register((creativeTab) -> {
            creativeTab.insertAfter(Items.POLISHED_ANDESITE_SLAB,StocksBlocks.ANDESITE_BRICKS.asItem());
            creativeTab.insertAfter(StocksBlocks.ANDESITE_BRICKS.asItem(),StocksBlocks.ANDESITE_BRICK_STAIRS.asItem());
            creativeTab.insertAfter(StocksBlocks.ANDESITE_BRICK_STAIRS.asItem(),StocksBlocks.ANDESITE_BRICK_SLAB.asItem());
            creativeTab.insertAfter(StocksBlocks.ANDESITE_BRICK_SLAB.asItem(),StocksBlocks.ANDESITE_BRICK_WALL.asItem());
            creativeTab.insertAfter(StocksBlocks.ANDESITE_BRICK_WALL.asItem(),StocksBlocks.ANDESITE_TILES.asItem());
            creativeTab.insertAfter(StocksBlocks.ANDESITE_TILES.asItem(),StocksBlocks.ANDESITE_PILLAR.asItem());
            creativeTab.insertAfter(StocksBlocks.ANDESITE_PILLAR.asItem(),StocksBlocks.CHISELED_ANDESITE.asItem());
            creativeTab.insertAfter(StocksBlocks.CHISELED_ANDESITE.asItem(),StocksBlocks.CRACKED_ANDESITE_BRICKS.asItem());
            creativeTab.insertAfter(StocksBlocks.CRACKED_ANDESITE_BRICKS.asItem(),StocksBlocks.MOSSY_ANDESITE_BRICKS.asItem());
            creativeTab.insertAfter(Items.CHISELED_STONE_BRICKS,StocksBlocks.STONE_TILES.asItem());
            creativeTab.insertAfter(StocksBlocks.STONE_TILES.asItem(),StocksBlocks.STONE_PILLAR.asItem());
            creativeTab.insertAfter(Items.PRISMARINE_BRICK_SLAB,StocksBlocks.PRISMARINE_PILLAR.asItem());
            creativeTab.insertAfter(Items.DARK_PRISMARINE_SLAB,StocksBlocks.DARK_PRISMARINE_PILLAR.asItem());
            creativeTab.insertAfter(Items.MUD_BRICK_WALL,StocksBlocks.MUD_BRICK_PILLAR.asItem());
        });
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.NATURAL_BLOCKS).register((creativeTab) -> {
            creativeTab.insertAfter(Items.BEDROCK,StocksBlocks.POLISHED_BEDROCK.asItem());
            creativeTab.insertAfter(StocksBlocks.POLISHED_BEDROCK.asItem(),StocksBlocks.CHISELED_BEDROCK.asItem());
            creativeTab.insertAfter(StocksBlocks.CHISELED_BEDROCK.asItem(),StocksBlocks.BEDROCK_PILLAR.asItem());
            creativeTab.insertAfter(Items.CRYING_OBSIDIAN,StocksBlocks.POLISHED_OBSIDIAN.asItem());
            creativeTab.insertAfter(StocksBlocks.POLISHED_OBSIDIAN.asItem(),StocksBlocks.OBSIDIAN_BRICKS.asItem());
            creativeTab.insertAfter(StocksBlocks.OBSIDIAN_BRICKS.asItem(),StocksBlocks.CHISELED_OBSIDIAN.asItem());
            creativeTab.insertAfter(StocksBlocks.CHISELED_OBSIDIAN.asItem(),StocksBlocks.OBSIDIAN_PILLAR.asItem());
            creativeTab.insertAfter(StocksBlocks.OBSIDIAN_PILLAR.asItem(),StocksBlocks.OBSIDIAN_GLASS.asItem());
            creativeTab.insertAfter(StocksBlocks.OBSIDIAN_GLASS.asItem(),StocksBlocks.OBSIDIAN_GLASS_PANE.asItem());
            creativeTab.insertAfter(StocksBlocks.POLISHED_BEDROCK.asItem(),StocksBlocks.POLISHED_BEDROCK_STAIRS.asItem());
            creativeTab.insertAfter(StocksBlocks.POLISHED_BEDROCK_STAIRS.asItem(),StocksBlocks.POLISHED_BEDROCK_SLAB.asItem());
            creativeTab.insertAfter(StocksBlocks.POLISHED_OBSIDIAN.asItem(),StocksBlocks.POLISHED_OBSIDIAN_STAIRS.asItem());
            creativeTab.insertAfter(StocksBlocks.POLISHED_OBSIDIAN_STAIRS.asItem(),StocksBlocks.POLISHED_OBSIDIAN_SLAB.asItem());
            creativeTab.insertAfter(StocksBlocks.OBSIDIAN_BRICKS.asItem(),StocksBlocks.OBSIDIAN_BRICK_STAIRS.asItem());
            creativeTab.insertAfter(StocksBlocks.OBSIDIAN_BRICK_STAIRS.asItem(),StocksBlocks.OBSIDIAN_BRICK_SLAB.asItem());
            creativeTab.insertAfter(StocksBlocks.OBSIDIAN_BRICK_SLAB.asItem(),StocksBlocks.OBSIDIAN_BRICK_WALL.asItem());
            creativeTab.insertAfter(Items.CRYING_OBSIDIAN,StocksBlocks.CRYING_OBSIDIAN_BRICKS.asItem());
            creativeTab.insertAfter(StocksBlocks.CRYING_OBSIDIAN_BRICKS.asItem(),StocksBlocks.CRYING_OBSIDIAN_BRICK_STAIRS.asItem());
            creativeTab.insertAfter(StocksBlocks.CRYING_OBSIDIAN_BRICK_STAIRS.asItem(),StocksBlocks.CRYING_OBSIDIAN_BRICK_SLAB.asItem());
            creativeTab.insertAfter(StocksBlocks.CRYING_OBSIDIAN_BRICK_SLAB.asItem(),StocksBlocks.CRYING_OBSIDIAN_BRICK_WALL.asItem());
            creativeTab.insertAfter(Items.MAGMA_BLOCK,StocksBlocks.MAGMA_BRICKS.asItem());
            creativeTab.insertAfter(StocksBlocks.MAGMA_BRICKS.asItem(),StocksBlocks.MAGMA_BRICK_STAIRS.asItem());
            creativeTab.insertAfter(StocksBlocks.MAGMA_BRICK_STAIRS.asItem(),StocksBlocks.MAGMA_BRICK_SLAB.asItem());
            creativeTab.insertAfter(StocksBlocks.MAGMA_BRICK_SLAB.asItem(),StocksBlocks.MAGMA_BRICK_WALL.asItem());
            creativeTab.insertAfter(StocksBlocks.MAGMA_BRICK_WALL.asItem(),StocksBlocks.CHISELED_MAGMA.asItem());
            creativeTab.insertAfter(StocksBlocks.CHISELED_MAGMA.asItem(),StocksBlocks.MAGMA_PILLAR.asItem());
            creativeTab.insertBefore(StocksBlocks.CHISELED_MAGMA.asItem(),StocksBlocks.CRACKED_MAGMA_BRICKS.asItem());
        });
    }
}
