package kath.blocks;

import kath.blocks.stockedBlocks.*;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.BlockFamily;
import net.minecraft.references.BlockItemId;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;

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
    public static final Block ANDESITE_BRICK_STAIRS = register(StocksBlocksItemIds.ANDESITE_BRICK_STAIRS, settings -> new StairBlock(ANDESITE_BRICKS.defaultBlockState(), settings), BlockBehaviour.Properties.ofFullCopy(StocksBlocks.ANDESITE_BRICKS));
    public static final Block ANDESITE_BRICK_SLAB = register(StocksBlocksItemIds.ANDESITE_BRICK_SLAB, SlabBlock::new, BlockBehaviour.Properties.ofFullCopy(StocksBlocks.ANDESITE_BRICKS));
    public static final Block ANDESITE_BRICK_WALL = register(StocksBlocksItemIds.ANDESITE_BRICK_WALL, WallBlock::new, BlockBehaviour.Properties.ofFullCopy(StocksBlocks.ANDESITE_BRICKS));
    public static final Block STONE_TILES = register(StocksBlocksItemIds.STONE_TILES, Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BRICKS));
    public static final Block STONE_PILLAR = register(StocksBlocksItemIds.STONE_PILLAR, RotatedPillarBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BRICKS));
    public static final Block POLISHED_BEDROCK = register(StocksBlocksItemIds.POLISHED_BEDROCK, Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.BEDROCK));
    public static final Block CHISELED_BEDROCK = register(StocksBlocksItemIds.CHISELED_BEDROCK, Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.BEDROCK));
    public static final Block BEDROCK_PILLAR = register(StocksBlocksItemIds.BEDROCK_PILLAR, RotatedPillarBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.BEDROCK));
    public static final Block POLISHED_OBSIDIAN = register(StocksBlocksItemIds.POLISHED_OBSIDIAN, Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.OBSIDIAN).destroyTime((Blocks.OBSIDIAN.defaultDestroyTime()/4)*3));
    public static final Block OBSIDIAN_BRICKS = register(StocksBlocksItemIds.OBSIDIAN_BRICKS, Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.OBSIDIAN).destroyTime((Blocks.OBSIDIAN.defaultDestroyTime()/4)*3));
    public static final Block CHISELED_OBSIDIAN = register(StocksBlocksItemIds.CHISELED_OBSIDIAN, CryingObsidianBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.CRYING_OBSIDIAN).destroyTime((Blocks.OBSIDIAN.defaultDestroyTime()/4)*3));
    public static final Block CRYING_OBSIDIAN_BRICKS = register(StocksBlocksItemIds.CRYING_OBSIDIAN_BRICKS, CryingObsidianBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.CRYING_OBSIDIAN).destroyTime((Blocks.OBSIDIAN.defaultDestroyTime()/4)*3));
    public static final Block OBSIDIAN_GLASS = register(StocksBlocksItemIds.OBSIDIAN_GLASS, TransparentBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.OBSIDIAN).destroyTime(Blocks.OBSIDIAN.defaultDestroyTime()/2).sound(SoundType.GLASS).instrument(NoteBlockInstrument.HAT).noOcclusion().isValidSpawn(Blocks::never).isRedstoneConductor(Blocks::never).isSuffocating(Blocks::never).mapColor(MapColor.NONE));
    public static final Block OBSIDIAN_GLASS_PANE = register(StocksBlocksItemIds.OBSIDIAN_GLASS_PANE, IronBarsBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.OBSIDIAN).destroyTime(Blocks.OBSIDIAN.defaultDestroyTime()/2).sound(SoundType.GLASS).instrument(NoteBlockInstrument.HAT).noOcclusion().isValidSpawn(Blocks::never).isRedstoneConductor(Blocks::never).isSuffocating(Blocks::never).mapColor(MapColor.NONE));
    public static final Block OBSIDIAN_PILLAR = register(StocksBlocksItemIds.OBSIDIAN_PILLAR, RotatedPillarBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.OBSIDIAN).destroyTime((Blocks.OBSIDIAN.defaultDestroyTime()/4)*3));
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
    public static final Block RESIN_BRICK_PILLAR = register(StocksBlocksItemIds.RESIN_BRICK_PILLAR, RotatedPillarBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.RESIN_BRICKS));
    public static final Block COVERED_DEEPSLATE_BRICKS = register(StocksBlocksItemIds.COVERED_DEEPSLATE_BRICKS, Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE_BRICKS));
    public static final Block BASALT_BRICKS = register(StocksBlocksItemIds.BASALT_BRICKS, Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.POLISHED_BASALT));
    public static final Block BASALT_BRICK_SLAB = register(StocksBlocksItemIds.BASALT_BRICK_SLAB, SlabBlock::new, BlockBehaviour.Properties.ofFullCopy(StocksBlocks.BASALT_BRICKS));
    public static final Block BASALT_BRICK_STAIRS = register(StocksBlocksItemIds.BASALT_BRICK_STAIRS, settings -> new StairBlock(BASALT_BRICKS.defaultBlockState(), settings), BlockBehaviour.Properties.ofFullCopy(StocksBlocks.BASALT_BRICKS));
    public static final Block BASALT_BRICK_WALL = register(StocksBlocksItemIds.BASALT_BRICK_WALL, WallBlock::new, BlockBehaviour.Properties.ofFullCopy(StocksBlocks.BASALT_BRICKS));
    public static final Block BASALT_TILES = register(StocksBlocksItemIds.BASALT_TILES, Block::new, BlockBehaviour.Properties.ofFullCopy(BASALT_BRICKS));
    public static final Block CHISELED_BASALT = register(StocksBlocksItemIds.CHISELED_BASALT, Block::new, BlockBehaviour.Properties.ofFullCopy(BASALT_BRICKS));
    public static final Block SUGAR_CUBE = register(StocksBlocksItemIds.SUGAR_CUBE, Block::new, BlockBehaviour.Properties.of().mapColor(MapColor.SNOW).strength(0.6f).sound(SoundType.CINNABAR).instrument(NoteBlockInstrument.SNARE));
    public static final Block SMOOTH_DRIPSTONE = register(StocksBlocksItemIds.SMOOTH_DRIPSTONE, Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.DRIPSTONE_BLOCK));
    public static final Block POLISHED_DRIPSTONE = register(StocksBlocksItemIds.POLISHED_DRIPSTONE, Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.DRIPSTONE_BLOCK));
    public static final Block POLISHED_DRIPSTONE_SLAB = register(StocksBlocksItemIds.POLISHED_DRIPSTONE_SLAB, SlabBlock::new, BlockBehaviour.Properties.ofFullCopy(StocksBlocks.POLISHED_DRIPSTONE));
    public static final Block POLISHED_DRIPSTONE_STAIRS = register(StocksBlocksItemIds.POLISHED_DRIPSTONE_STAIRS, settings -> new StairBlock(POLISHED_DRIPSTONE.defaultBlockState(), settings), BlockBehaviour.Properties.ofFullCopy(StocksBlocks.POLISHED_DRIPSTONE));
    public static final Block DRIPSTONE_PILLAR = register(StocksBlocksItemIds.DRIPSTONE_PILLAR, RotatedPillarBlock::new, BlockBehaviour.Properties.ofFullCopy(POLISHED_DRIPSTONE));
    public static final Block DRIPSTONE_TILES = register(StocksBlocksItemIds.DRIPSTONE_TILES, Block::new, BlockBehaviour.Properties.ofFullCopy(POLISHED_DRIPSTONE));
    public static final Block CHISELED_DRIPSTONE = register(StocksBlocksItemIds.CHISELED_DRIPSTONE, Block::new, BlockBehaviour.Properties.ofFullCopy(POLISHED_DRIPSTONE));
    public static final Block DRIPSTONE_BRICKS = register(StocksBlocksItemIds.DRIPSTONE_BRICKS, Block::new, BlockBehaviour.Properties.ofFullCopy(POLISHED_DRIPSTONE));
    public static final Block CRACKED_DRIPSTONE_BRICKS = register(StocksBlocksItemIds.CRACKED_DRIPSTONE_BRICKS, Block::new, BlockBehaviour.Properties.ofFullCopy(DRIPSTONE_BRICKS));
    public static final Block MOSSY_DRIPSTONE_BRICKS = register(StocksBlocksItemIds.MOSSY_DRIPSTONE_BRICKS, Block::new, BlockBehaviour.Properties.ofFullCopy(DRIPSTONE_BRICKS));
    public static final Block DRIPSTONE_BRICK_SLAB = register(StocksBlocksItemIds.DRIPSTONE_BRICK_SLAB, SlabBlock::new, BlockBehaviour.Properties.ofFullCopy(StocksBlocks.DRIPSTONE_BRICKS));
    public static final Block DRIPSTONE_BRICK_STAIRS = register(StocksBlocksItemIds.DRIPSTONE_BRICK_STAIRS, settings -> new StairBlock(DRIPSTONE_BRICKS.defaultBlockState(), settings), BlockBehaviour.Properties.ofFullCopy(StocksBlocks.DRIPSTONE_BRICKS));
    public static final Block DRIPSTONE_BRICK_WALL = register(StocksBlocksItemIds.DRIPSTONE_BRICK_WALL, WallBlock::new, BlockBehaviour.Properties.ofFullCopy(StocksBlocks.DRIPSTONE_BRICKS));
    public static final Block CAST_IRON_BLOCK = register(StocksBlocksItemIds.CAST_IRON_BLOCK, Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.ANVIL).requiresCorrectToolForDrops().sound(new SoundType(1.0F, 1.0F, SoundEvents.IRON_BREAK, SoundEvents.IRON_STEP, SoundEvents.ANVIL_PLACE, SoundEvents.IRON_HIT, SoundEvents.IRON_FALL)).mapColor(MapColor.COLOR_GRAY));
    public static final Block CAST_IRON_PILLAR = register(StocksBlocksItemIds.CAST_IRON_PILLAR, RotatedPillarBlock::new, BlockBehaviour.Properties.ofFullCopy(StocksBlocks.CAST_IRON_BLOCK));
    public static final Block CARVED_BONE_BLOCK = register(StocksBlocksItemIds.CARVED_BONE_BLOCK, RotatedPillarBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.BONE_BLOCK));
    public static final Block RED_CARVED_BONE_BLOCK = register(StocksBlocksItemIds.RED_CARVED_BONE_BLOCK, RotatedPillarBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.BONE_BLOCK).mapColor(MapColor.TERRACOTTA_RED));
    public static final Block ORANGE_CARVED_BONE_BLOCK = register(StocksBlocksItemIds.ORANGE_CARVED_BONE_BLOCK, RotatedPillarBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.BONE_BLOCK).mapColor(MapColor.TERRACOTTA_ORANGE));
    public static final Block YELLOW_CARVED_BONE_BLOCK = register(StocksBlocksItemIds.YELLOW_CARVED_BONE_BLOCK, RotatedPillarBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.BONE_BLOCK).mapColor(MapColor.TERRACOTTA_YELLOW));
    public static final Block LIME_CARVED_BONE_BLOCK = register(StocksBlocksItemIds.LIME_CARVED_BONE_BLOCK, RotatedPillarBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.BONE_BLOCK).mapColor(MapColor.TERRACOTTA_LIGHT_GREEN));
    public static final Block GREEN_CARVED_BONE_BLOCK = register(StocksBlocksItemIds.GREEN_CARVED_BONE_BLOCK, RotatedPillarBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.BONE_BLOCK).mapColor(MapColor.TERRACOTTA_GREEN));
    public static final Block CYAN_CARVED_BONE_BLOCK = register(StocksBlocksItemIds.CYAN_CARVED_BONE_BLOCK, RotatedPillarBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.BONE_BLOCK).mapColor(MapColor.COLOR_CYAN));
    public static final Block LIGHT_BLUE_CARVED_BONE_BLOCK = register(StocksBlocksItemIds.LIGHT_BLUE_CARVED_BONE_BLOCK, RotatedPillarBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.BONE_BLOCK).mapColor(MapColor.COLOR_LIGHT_BLUE));
    public static final Block BLUE_CARVED_BONE_BLOCK = register(StocksBlocksItemIds.BLUE_CARVED_BONE_BLOCK, RotatedPillarBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.BONE_BLOCK).mapColor(MapColor.COLOR_BLUE));
    public static final Block PURPLE_CARVED_BONE_BLOCK = register(StocksBlocksItemIds.PURPLE_CARVED_BONE_BLOCK, RotatedPillarBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.BONE_BLOCK).mapColor(MapColor.TERRACOTTA_BLUE));
    public static final Block MAGENTA_CARVED_BONE_BLOCK = register(StocksBlocksItemIds.MAGENTA_CARVED_BONE_BLOCK, RotatedPillarBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.BONE_BLOCK).mapColor(MapColor.COLOR_MAGENTA));
    public static final Block PINK_CARVED_BONE_BLOCK = register(StocksBlocksItemIds.PINK_CARVED_BONE_BLOCK, RotatedPillarBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.BONE_BLOCK).mapColor(MapColor.COLOR_PINK));
    public static final Block BROWN_CARVED_BONE_BLOCK = register(StocksBlocksItemIds.BROWN_CARVED_BONE_BLOCK, RotatedPillarBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.BONE_BLOCK).mapColor(MapColor.COLOR_BROWN));
    public static final Block BLACK_CARVED_BONE_BLOCK = register(StocksBlocksItemIds.BLACK_CARVED_BONE_BLOCK, RotatedPillarBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.BONE_BLOCK).mapColor(MapColor.TERRACOTTA_BLACK));
    public static final Block GRAY_CARVED_BONE_BLOCK = register(StocksBlocksItemIds.GRAY_CARVED_BONE_BLOCK, RotatedPillarBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.BONE_BLOCK).mapColor(MapColor.COLOR_GRAY));
    public static final Block LIGHT_GRAY_CARVED_BONE_BLOCK = register(StocksBlocksItemIds.LIGHT_GRAY_CARVED_BONE_BLOCK, RotatedPillarBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.BONE_BLOCK).mapColor(MapColor.COLOR_LIGHT_GRAY));
    public static final Block WHITE_CARVED_BONE_BLOCK = register(StocksBlocksItemIds.WHITE_CARVED_BONE_BLOCK, RotatedPillarBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.BONE_BLOCK).mapColor(MapColor.WOOL));
    public static final Block GRANITE_BRICKS = register(StocksBlocksItemIds.GRANITE_BRICKS, Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.POLISHED_GRANITE));
    public static final Block GRANITE_TILES = register(StocksBlocksItemIds.GRANITE_TILES, Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.POLISHED_GRANITE));
    public static final Block MOSSY_GRANITE_BRICKS = register(StocksBlocksItemIds.MOSSY_GRANITE_BRICKS, Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.POLISHED_GRANITE));
    public static final Block CRACKED_GRANITE_BRICKS = register(StocksBlocksItemIds.CRACKED_GRANITE_BRICKS, Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.POLISHED_GRANITE));
    public static final Block CHISELED_GRANITE = register(StocksBlocksItemIds.CHISELED_GRANITE, Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.POLISHED_GRANITE));
    public static final Block GRANITE_PILLAR = register(StocksBlocksItemIds.GRANITE_PILLAR, RotatedPillarBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.POLISHED_GRANITE));
    public static final Block GRANITE_BRICK_STAIRS = register(StocksBlocksItemIds.GRANITE_BRICK_STAIRS, settings -> new StairBlock(GRANITE_BRICKS.defaultBlockState(), settings), BlockBehaviour.Properties.ofFullCopy(StocksBlocks.GRANITE_BRICKS));
    public static final Block GRANITE_BRICK_SLAB = register(StocksBlocksItemIds.GRANITE_BRICK_SLAB, SlabBlock::new, BlockBehaviour.Properties.ofFullCopy(StocksBlocks.GRANITE_BRICKS));
    public static final Block GRANITE_BRICK_WALL = register(StocksBlocksItemIds.GRANITE_BRICK_WALL, WallBlock::new, BlockBehaviour.Properties.ofFullCopy(StocksBlocks.GRANITE_BRICKS));
    public static final Block DIORITE_BRICKS = register(StocksBlocksItemIds.DIORITE_BRICKS, Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.POLISHED_DIORITE));
    public static final Block DIORITE_TILES = register(StocksBlocksItemIds.DIORITE_TILES, Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.POLISHED_DIORITE));
    public static final Block MOSSY_DIORITE_BRICKS = register(StocksBlocksItemIds.MOSSY_DIORITE_BRICKS, Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.POLISHED_DIORITE));
    public static final Block CRACKED_DIORITE_BRICKS = register(StocksBlocksItemIds.CRACKED_DIORITE_BRICKS, Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.POLISHED_DIORITE));
    public static final Block CHISELED_DIORITE = register(StocksBlocksItemIds.CHISELED_DIORITE, Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.POLISHED_DIORITE));
    public static final Block DIORITE_PILLAR = register(StocksBlocksItemIds.DIORITE_PILLAR, RotatedPillarBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.POLISHED_DIORITE));
    public static final Block DIORITE_BRICK_STAIRS = register(StocksBlocksItemIds.DIORITE_BRICK_STAIRS, settings -> new StairBlock(DIORITE_BRICKS.defaultBlockState(), settings), BlockBehaviour.Properties.ofFullCopy(StocksBlocks.DIORITE_BRICKS));
    public static final Block DIORITE_BRICK_SLAB = register(StocksBlocksItemIds.DIORITE_BRICK_SLAB, SlabBlock::new, BlockBehaviour.Properties.ofFullCopy(StocksBlocks.DIORITE_BRICKS));
    public static final Block DIORITE_BRICK_WALL = register(StocksBlocksItemIds.DIORITE_BRICK_WALL, WallBlock::new, BlockBehaviour.Properties.ofFullCopy(StocksBlocks.DIORITE_BRICKS));
    public static final Block CHISELED_RED_NETHER_BRICKS = register(StocksBlocksItemIds.CHISELED_RED_NETHER_BRICKS, Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.RED_NETHER_BRICKS));
    public static final Block CRACKED_RED_NETHER_BRICKS = register(StocksBlocksItemIds.CRACKED_RED_NETHER_BRICKS, Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.RED_NETHER_BRICKS));
    public static final Block CRACKED_SULFUR_BRICKS = register(StocksBlocksItemIds.CRACKED_SULFUR_BRICKS, Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.SULFUR_BRICKS));
    public static final Block CRACKED_CINNABAR_BRICKS = register(StocksBlocksItemIds.CRACKED_CINNABAR_BRICKS, Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.CINNABAR_BRICKS));
    public static final Block SULFUR_PILLAR = register(StocksBlocksItemIds.SULFUR_PILLAR, RotatedPillarBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.SULFUR_BRICKS));
    public static final Block CINNABAR_PILLAR = register(StocksBlocksItemIds.CINNABAR_PILLAR, RotatedPillarBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.CINNABAR_BRICKS));
    public static final Block CRACKED_END_STONE_BRICKS = register(StocksBlocksItemIds.CRACKED_END_STONE_BRICKS, Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.END_STONE_BRICKS));
    public static final Block CHISELED_END_STONE = register(StocksBlocksItemIds.CHISELED_END_STONE, Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.END_STONE_BRICKS));
    public static final Block END_STONE_PILLAR = register(StocksBlocksItemIds.END_STONE_PILLAR, RotatedPillarBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.END_STONE_BRICKS));
    public static final Block CHISELED_DARK_PRISMARINE = register(StocksBlocksItemIds.CHISELED_DARK_PRISMARINE, Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.DARK_PRISMARINE));
    public static final Block CHISELED_PRISMARINE_BRICKS = register(StocksBlocksItemIds.CHISELED_PRISMARINE_BRICKS, Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.PRISMARINE_BRICKS));
    public static final Block CHISELED_PURPUR = register(StocksBlocksItemIds.CHISELED_PURPUR, Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.PURPUR_BLOCK));

    public static final Block TERRACOTTA_BRICKS = register(StocksBlocksItemIds.TERRACOTTA_BRICKS, Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA));
    public static final Block CRACKED_TERRACOTTA_BRICKS = register(StocksBlocksItemIds.CRACKED_TERRACOTTA_BRICKS, Block::new, BlockBehaviour.Properties.ofFullCopy(TERRACOTTA_BRICKS));
    public static final Block TERRACOTTA_BRICK_STAIRS = register(StocksBlocksItemIds.TERRACOTTA_BRICK_STAIRS, settings -> new StairBlock(TERRACOTTA_BRICKS.defaultBlockState(), settings), BlockBehaviour.Properties.ofFullCopy(TERRACOTTA_BRICKS));
    public static final Block TERRACOTTA_BRICK_SLAB = register(StocksBlocksItemIds.TERRACOTTA_BRICK_SLAB, SlabBlock::new, BlockBehaviour.Properties.ofFullCopy(TERRACOTTA_BRICKS));
    public static final Block TERRACOTTA_BRICK_WALL = register(StocksBlocksItemIds.TERRACOTTA_BRICK_WALL, WallBlock::new, BlockBehaviour.Properties.ofFullCopy(TERRACOTTA_BRICKS));
    public static final Block CHISELED_TERRACOTTA = register(StocksBlocksItemIds.CHISELED_TERRACOTTA, Block::new, BlockBehaviour.Properties.ofFullCopy(TERRACOTTA_BRICKS));
    public static final Block TERRACOTTA_PILLAR = register(StocksBlocksItemIds.TERRACOTTA_PILLAR, RotatedPillarBlock::new, BlockBehaviour.Properties.ofFullCopy(TERRACOTTA_BRICKS));

    public static final Block YELLOW_TERRACOTTA_BRICKS = register(StocksBlocksItemIds.YELLOW_TERRACOTTA_BRICKS, Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.DYED_TERRACOTTA.yellow()));
    public static final Block CRACKED_YELLOW_TERRACOTTA_BRICKS = register(StocksBlocksItemIds.CRACKED_YELLOW_TERRACOTTA_BRICKS, Block::new, BlockBehaviour.Properties.ofFullCopy(YELLOW_TERRACOTTA_BRICKS));
    public static final Block YELLOW_TERRACOTTA_BRICK_STAIRS = register(StocksBlocksItemIds.YELLOW_TERRACOTTA_BRICK_STAIRS, settings -> new StairBlock(YELLOW_TERRACOTTA_BRICKS.defaultBlockState(), settings), BlockBehaviour.Properties.ofFullCopy(StocksBlocks.YELLOW_TERRACOTTA_BRICKS));
    public static final Block YELLOW_TERRACOTTA_BRICK_SLAB = register(StocksBlocksItemIds.YELLOW_TERRACOTTA_BRICK_SLAB, SlabBlock::new, BlockBehaviour.Properties.ofFullCopy(YELLOW_TERRACOTTA_BRICKS));
    public static final Block YELLOW_TERRACOTTA_BRICK_WALL = register(StocksBlocksItemIds.YELLOW_TERRACOTTA_BRICK_WALL, WallBlock::new, BlockBehaviour.Properties.ofFullCopy(YELLOW_TERRACOTTA_BRICKS));
    public static final Block YELLOW_CHISELED_TERRACOTTA = register(StocksBlocksItemIds.YELLOW_CHISELED_TERRACOTTA, Block::new, BlockBehaviour.Properties.ofFullCopy(YELLOW_TERRACOTTA_BRICKS));
    public static final Block YELLOW_TERRACOTTA_PILLAR = register(StocksBlocksItemIds.YELLOW_TERRACOTTA_PILLAR, RotatedPillarBlock::new, BlockBehaviour.Properties.ofFullCopy(YELLOW_TERRACOTTA_BRICKS));

    public static final Block LIGHT_GRAY_TERRACOTTA_BRICKS = register(StocksBlocksItemIds.LIGHT_GRAY_TERRACOTTA_BRICKS, Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.DYED_TERRACOTTA.lightGray()));
    public static final Block CRACKED_LIGHT_GRAY_TERRACOTTA_BRICKS = register(StocksBlocksItemIds.CRACKED_LIGHT_GRAY_TERRACOTTA_BRICKS, Block::new, BlockBehaviour.Properties.ofFullCopy(LIGHT_GRAY_TERRACOTTA_BRICKS));
    public static final Block LIGHT_GRAY_TERRACOTTA_BRICK_STAIRS = register(StocksBlocksItemIds.LIGHT_GRAY_TERRACOTTA_BRICK_STAIRS, settings -> new StairBlock(LIGHT_GRAY_TERRACOTTA_BRICKS.defaultBlockState(), settings), BlockBehaviour.Properties.ofFullCopy(StocksBlocks.LIGHT_GRAY_TERRACOTTA_BRICKS));
    public static final Block LIGHT_GRAY_TERRACOTTA_BRICK_SLAB = register(StocksBlocksItemIds.LIGHT_GRAY_TERRACOTTA_BRICK_SLAB, SlabBlock::new, BlockBehaviour.Properties.ofFullCopy(LIGHT_GRAY_TERRACOTTA_BRICKS));
    public static final Block LIGHT_GRAY_TERRACOTTA_BRICK_WALL = register(StocksBlocksItemIds.LIGHT_GRAY_TERRACOTTA_BRICK_WALL, WallBlock::new, BlockBehaviour.Properties.ofFullCopy(LIGHT_GRAY_TERRACOTTA_BRICKS));
    public static final Block LIGHT_GRAY_CHISELED_TERRACOTTA = register(StocksBlocksItemIds.LIGHT_GRAY_CHISELED_TERRACOTTA, Block::new, BlockBehaviour.Properties.ofFullCopy(LIGHT_GRAY_TERRACOTTA_BRICKS));
    public static final Block LIGHT_GRAY_TERRACOTTA_PILLAR = register(StocksBlocksItemIds.LIGHT_GRAY_TERRACOTTA_PILLAR, RotatedPillarBlock::new, BlockBehaviour.Properties.ofFullCopy(LIGHT_GRAY_TERRACOTTA_BRICKS));

    public static final Block WHITE_TERRACOTTA_BRICKS = register(StocksBlocksItemIds.WHITE_TERRACOTTA_BRICKS, Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.DYED_TERRACOTTA.white()));
    public static final Block CRACKED_WHITE_TERRACOTTA_BRICKS = register(StocksBlocksItemIds.CRACKED_WHITE_TERRACOTTA_BRICKS, Block::new, BlockBehaviour.Properties.ofFullCopy(WHITE_TERRACOTTA_BRICKS));
    public static final Block WHITE_TERRACOTTA_BRICK_STAIRS = register(StocksBlocksItemIds.WHITE_TERRACOTTA_BRICK_STAIRS, settings -> new StairBlock(WHITE_TERRACOTTA_BRICKS.defaultBlockState(), settings), BlockBehaviour.Properties.ofFullCopy(StocksBlocks.WHITE_TERRACOTTA_BRICKS));
    public static final Block WHITE_TERRACOTTA_BRICK_SLAB = register(StocksBlocksItemIds.WHITE_TERRACOTTA_BRICK_SLAB, SlabBlock::new, BlockBehaviour.Properties.ofFullCopy(WHITE_TERRACOTTA_BRICKS));
    public static final Block WHITE_TERRACOTTA_BRICK_WALL = register(StocksBlocksItemIds.WHITE_TERRACOTTA_BRICK_WALL, WallBlock::new, BlockBehaviour.Properties.ofFullCopy(WHITE_TERRACOTTA_BRICKS));
    public static final Block WHITE_CHISELED_TERRACOTTA = register(StocksBlocksItemIds.WHITE_CHISELED_TERRACOTTA, Block::new, BlockBehaviour.Properties.ofFullCopy(WHITE_TERRACOTTA_BRICKS));
    public static final Block WHITE_TERRACOTTA_PILLAR = register(StocksBlocksItemIds.WHITE_TERRACOTTA_PILLAR, RotatedPillarBlock::new, BlockBehaviour.Properties.ofFullCopy(WHITE_TERRACOTTA_BRICKS));

    public static final Block GREEN_TERRACOTTA_BRICKS = register(StocksBlocksItemIds.GREEN_TERRACOTTA_BRICKS, Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.DYED_TERRACOTTA.green()));
    public static final Block CRACKED_GREEN_TERRACOTTA_BRICKS = register(StocksBlocksItemIds.CRACKED_GREEN_TERRACOTTA_BRICKS, Block::new, BlockBehaviour.Properties.ofFullCopy(GREEN_TERRACOTTA_BRICKS));
    public static final Block GREEN_TERRACOTTA_BRICK_STAIRS = register(StocksBlocksItemIds.GREEN_TERRACOTTA_BRICK_STAIRS, settings -> new StairBlock(GREEN_TERRACOTTA_BRICKS.defaultBlockState(), settings), BlockBehaviour.Properties.ofFullCopy(StocksBlocks.GREEN_TERRACOTTA_BRICKS));
    public static final Block GREEN_TERRACOTTA_BRICK_SLAB = register(StocksBlocksItemIds.GREEN_TERRACOTTA_BRICK_SLAB, SlabBlock::new, BlockBehaviour.Properties.ofFullCopy(GREEN_TERRACOTTA_BRICKS));
    public static final Block GREEN_TERRACOTTA_BRICK_WALL = register(StocksBlocksItemIds.GREEN_TERRACOTTA_BRICK_WALL, WallBlock::new, BlockBehaviour.Properties.ofFullCopy(GREEN_TERRACOTTA_BRICKS));
    public static final Block GREEN_CHISELED_TERRACOTTA = register(StocksBlocksItemIds.GREEN_CHISELED_TERRACOTTA, Block::new, BlockBehaviour.Properties.ofFullCopy(GREEN_TERRACOTTA_BRICKS));
    public static final Block GREEN_TERRACOTTA_PILLAR = register(StocksBlocksItemIds.GREEN_TERRACOTTA_PILLAR, RotatedPillarBlock::new, BlockBehaviour.Properties.ofFullCopy(GREEN_TERRACOTTA_BRICKS));

    public static final Block ORANGE_TERRACOTTA_BRICKS = register(StocksBlocksItemIds.ORANGE_TERRACOTTA_BRICKS, Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.DYED_TERRACOTTA.orange()));
    public static final Block CRACKED_ORANGE_TERRACOTTA_BRICKS = register(StocksBlocksItemIds.CRACKED_ORANGE_TERRACOTTA_BRICKS, Block::new, BlockBehaviour.Properties.ofFullCopy(ORANGE_TERRACOTTA_BRICKS));
    public static final Block ORANGE_TERRACOTTA_BRICK_STAIRS = register(StocksBlocksItemIds.ORANGE_TERRACOTTA_BRICK_STAIRS, settings -> new StairBlock(ORANGE_TERRACOTTA_BRICKS.defaultBlockState(), settings), BlockBehaviour.Properties.ofFullCopy(StocksBlocks.ORANGE_TERRACOTTA_BRICKS));
    public static final Block ORANGE_TERRACOTTA_BRICK_SLAB = register(StocksBlocksItemIds.ORANGE_TERRACOTTA_BRICK_SLAB, SlabBlock::new, BlockBehaviour.Properties.ofFullCopy(ORANGE_TERRACOTTA_BRICKS));
    public static final Block ORANGE_TERRACOTTA_BRICK_WALL = register(StocksBlocksItemIds.ORANGE_TERRACOTTA_BRICK_WALL, WallBlock::new, BlockBehaviour.Properties.ofFullCopy(ORANGE_TERRACOTTA_BRICKS));
    public static final Block ORANGE_CHISELED_TERRACOTTA = register(StocksBlocksItemIds.ORANGE_CHISELED_TERRACOTTA, Block::new, BlockBehaviour.Properties.ofFullCopy(ORANGE_TERRACOTTA_BRICKS));
    public static final Block ORANGE_TERRACOTTA_PILLAR = register(StocksBlocksItemIds.ORANGE_TERRACOTTA_PILLAR, RotatedPillarBlock::new, BlockBehaviour.Properties.ofFullCopy(ORANGE_TERRACOTTA_BRICKS));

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
    public static final BlockFamily POLISHED_GRANITE_STOCKS =
            new BlockFamily.Builder(Blocks.POLISHED_GRANITE)
                    .bricks(GRANITE_BRICKS)
                    .pillar(GRANITE_PILLAR)
                    .generateStonecutterRecipe()
                    .getFamily();
    public static final BlockFamily GRANITE_BRICK_FAMILY =
            new BlockFamily.Builder(GRANITE_BRICKS)
                    .stairs(GRANITE_BRICK_STAIRS)
                    .slab(GRANITE_BRICK_SLAB)
                    .wall(GRANITE_BRICK_WALL)
                    .tiles(GRANITE_TILES)
                    .cracked(CRACKED_GRANITE_BRICKS)
                    .generateStonecutterRecipe()
                    .getFamily();
    public static final BlockFamily POLISHED_DIORITE_STOCKS =
            new BlockFamily.Builder(Blocks.POLISHED_DIORITE)
                    .bricks(DIORITE_BRICKS)
                    .pillar(DIORITE_PILLAR)
                    .generateStonecutterRecipe()
                    .getFamily();
    public static final BlockFamily DIORITE_BRICK_FAMILY =
            new BlockFamily.Builder(DIORITE_BRICKS)
                    .stairs(DIORITE_BRICK_STAIRS)
                    .slab(DIORITE_BRICK_SLAB)
                    .wall(DIORITE_BRICK_WALL)
                    .tiles(DIORITE_TILES)
                    .cracked(CRACKED_DIORITE_BRICKS)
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
    public static final BlockFamily POLISHED_DRIPSTONE_FAMILY =
            new BlockFamily.Builder(POLISHED_DRIPSTONE)
                    .bricks(DRIPSTONE_BRICKS)
                    .pillar(DRIPSTONE_PILLAR)
                    .stairs(POLISHED_DRIPSTONE_STAIRS)
                    .slab(POLISHED_DRIPSTONE_SLAB)
                    .pillar(DRIPSTONE_PILLAR)
                    .generateStonecutterRecipe()
                    .getFamily();
    public static final BlockFamily DRIPSTONE_BRICK_FAMILY =
            new BlockFamily.Builder(DRIPSTONE_BRICKS)
                    .stairs(DRIPSTONE_BRICK_STAIRS)
                    .slab(DRIPSTONE_BRICK_SLAB)
                    .wall(DRIPSTONE_BRICK_WALL)
                    .cracked(CRACKED_DRIPSTONE_BRICKS)
                    .tiles(DRIPSTONE_TILES)
                    .generateStonecutterRecipe()
                    .getFamily();
    public static final BlockFamily POLISHED_BEDROCK_FAMILY =
            new BlockFamily.Builder(POLISHED_BEDROCK)
                    .stairs(POLISHED_BEDROCK_STAIRS)
                    .slab(POLISHED_BEDROCK_SLAB)
                    .pillar(BEDROCK_PILLAR)
                    .chiseled(CHISELED_BEDROCK)
                    .generateStonecutterRecipe()
                    .getFamily();
    public static final BlockFamily BASALT_BRICK_FAMILY =
            new BlockFamily.Builder(BASALT_BRICKS)
                    .stairs(BASALT_BRICK_STAIRS)
                    .slab(BASALT_BRICK_SLAB)
                    .pillar(BASALT_BRICK_WALL)
                    .tiles(BASALT_TILES)
                    .chiseled(CHISELED_BASALT)
                    .generateStonecutterRecipe()
                    .getFamily();
    public static final BlockFamily SULFUR_BRICK_STOCKS =
            new BlockFamily.Builder(Blocks.SULFUR_BRICKS)
                    .cracked(CRACKED_SULFUR_BRICKS)
                    .pillar(SULFUR_PILLAR)
                    .generateStonecutterRecipe()
                    .getFamily();
    public static final BlockFamily CINNABAR_BRICK_STOCKS =
            new BlockFamily.Builder(Blocks.CINNABAR_BRICKS)
                    .cracked(CRACKED_CINNABAR_BRICKS)
                    .pillar(CINNABAR_PILLAR)
                    .generateStonecutterRecipe()
                    .getFamily();
    public static final BlockFamily ENDSTONE_STOCKS =
            new BlockFamily.Builder(Blocks.END_STONE_BRICKS)
                    .cracked(CRACKED_END_STONE_BRICKS)
                    .chiseled(CHISELED_END_STONE)
                    .pillar(END_STONE_PILLAR)
                    .generateStonecutterRecipe()
                    .getFamily();

    public static final BlockFamily TERRACOTTA_BRICK_FAMILY =
            new BlockFamily.Builder(TERRACOTTA_BRICKS)
                    .stairs(TERRACOTTA_BRICK_STAIRS)
                    .slab(TERRACOTTA_BRICK_SLAB)
                    .wall(TERRACOTTA_BRICK_WALL)
                    .cracked(CRACKED_TERRACOTTA_BRICKS)
                    .chiseled(CHISELED_TERRACOTTA)
                    .pillar(TERRACOTTA_PILLAR)
                    .generateStonecutterRecipe()
                    .getFamily();
    public static final BlockFamily YELLOW_TERRACOTTA_BRICK_FAMILY =
            new BlockFamily.Builder(YELLOW_TERRACOTTA_BRICKS)
                    .stairs(YELLOW_TERRACOTTA_BRICK_STAIRS)
                    .slab(YELLOW_TERRACOTTA_BRICK_SLAB)
                    .wall(YELLOW_TERRACOTTA_BRICK_WALL)
                    .cracked(CRACKED_YELLOW_TERRACOTTA_BRICKS)
                    .chiseled(YELLOW_CHISELED_TERRACOTTA)
                    .pillar(YELLOW_TERRACOTTA_PILLAR)
                    .generateStonecutterRecipe()
                    .getFamily();
    public static final BlockFamily LIGHT_GRAY_TERRACOTTA_BRICK_FAMILY =
            new BlockFamily.Builder(LIGHT_GRAY_TERRACOTTA_BRICKS)
                    .stairs(LIGHT_GRAY_TERRACOTTA_BRICK_STAIRS)
                    .slab(LIGHT_GRAY_TERRACOTTA_BRICK_SLAB)
                    .wall(LIGHT_GRAY_TERRACOTTA_BRICK_WALL)
                    .cracked(CRACKED_LIGHT_GRAY_TERRACOTTA_BRICKS)
                    .chiseled(LIGHT_GRAY_CHISELED_TERRACOTTA)
                    .pillar(LIGHT_GRAY_TERRACOTTA_PILLAR)
                    .generateStonecutterRecipe()
                    .getFamily();
    public static final BlockFamily WHITE_TERRACOTTA_BRICK_FAMILY =
            new BlockFamily.Builder(WHITE_TERRACOTTA_BRICKS)
                    .stairs(WHITE_TERRACOTTA_BRICK_STAIRS)
                    .slab(WHITE_TERRACOTTA_BRICK_SLAB)
                    .wall(WHITE_TERRACOTTA_BRICK_WALL)
                    .cracked(CRACKED_WHITE_TERRACOTTA_BRICKS)
                    .chiseled(WHITE_CHISELED_TERRACOTTA)
                    .pillar(WHITE_TERRACOTTA_PILLAR)
                    .generateStonecutterRecipe()
                    .getFamily();
    public static final BlockFamily GREEN_TERRACOTTA_BRICK_FAMILY =
            new BlockFamily.Builder(GREEN_TERRACOTTA_BRICKS)
                    .stairs(GREEN_TERRACOTTA_BRICK_STAIRS)
                    .slab(GREEN_TERRACOTTA_BRICK_SLAB)
                    .wall(GREEN_TERRACOTTA_BRICK_WALL)
                    .cracked(CRACKED_GREEN_TERRACOTTA_BRICKS)
                    .chiseled(GREEN_CHISELED_TERRACOTTA)
                    .pillar(GREEN_TERRACOTTA_PILLAR)
                    .generateStonecutterRecipe()
                    .getFamily();
    public static final BlockFamily ORANGE_TERRACOTTA_BRICK_FAMILY =
            new BlockFamily.Builder(ORANGE_TERRACOTTA_BRICKS)
                    .stairs(ORANGE_TERRACOTTA_BRICK_STAIRS)
                    .slab(ORANGE_TERRACOTTA_BRICK_SLAB)
                    .wall(ORANGE_TERRACOTTA_BRICK_WALL)
                    .cracked(CRACKED_ORANGE_TERRACOTTA_BRICKS)
                    .chiseled(ORANGE_CHISELED_TERRACOTTA)
                    .pillar(ORANGE_TERRACOTTA_PILLAR)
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
            creativeTab.accept(Items.DRIPSTONE_BLOCK);
            creativeTab.accept(Items.OBSIDIAN);
            creativeTab.accept(Items.CRYING_OBSIDIAN);
            creativeTab.accept(Items.BEDROCK);
            creativeTab.accept(Items.MAGMA_BLOCK);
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
            creativeTab.insertAfter(Items.POLISHED_GRANITE_SLAB,StocksBlocks.GRANITE_BRICKS.asItem());
            creativeTab.insertAfter(StocksBlocks.GRANITE_BRICKS.asItem(),StocksBlocks.GRANITE_BRICK_STAIRS.asItem());
            creativeTab.insertAfter(StocksBlocks.GRANITE_BRICK_STAIRS.asItem(),StocksBlocks.GRANITE_BRICK_SLAB.asItem());
            creativeTab.insertAfter(StocksBlocks.GRANITE_BRICK_SLAB.asItem(),StocksBlocks.GRANITE_BRICK_WALL.asItem());
            creativeTab.insertAfter(StocksBlocks.GRANITE_BRICK_WALL.asItem(),StocksBlocks.GRANITE_TILES.asItem());
            creativeTab.insertAfter(StocksBlocks.GRANITE_TILES.asItem(),StocksBlocks.GRANITE_PILLAR.asItem());
            creativeTab.insertAfter(StocksBlocks.GRANITE_PILLAR.asItem(),StocksBlocks.CHISELED_GRANITE.asItem());
            creativeTab.insertAfter(StocksBlocks.CHISELED_GRANITE.asItem(),StocksBlocks.CRACKED_GRANITE_BRICKS.asItem());
            creativeTab.insertAfter(StocksBlocks.CRACKED_GRANITE_BRICKS.asItem(),StocksBlocks.MOSSY_GRANITE_BRICKS.asItem());
            creativeTab.insertAfter(Items.POLISHED_DIORITE_SLAB,StocksBlocks.DIORITE_BRICKS.asItem());
            creativeTab.insertAfter(StocksBlocks.DIORITE_BRICKS.asItem(),StocksBlocks.DIORITE_BRICK_STAIRS.asItem());
            creativeTab.insertAfter(StocksBlocks.DIORITE_BRICK_STAIRS.asItem(),StocksBlocks.DIORITE_BRICK_SLAB.asItem());
            creativeTab.insertAfter(StocksBlocks.DIORITE_BRICK_SLAB.asItem(),StocksBlocks.DIORITE_BRICK_WALL.asItem());
            creativeTab.insertAfter(StocksBlocks.DIORITE_BRICK_WALL.asItem(),StocksBlocks.DIORITE_TILES.asItem());
            creativeTab.insertAfter(StocksBlocks.DIORITE_TILES.asItem(),StocksBlocks.DIORITE_PILLAR.asItem());
            creativeTab.insertAfter(StocksBlocks.DIORITE_PILLAR.asItem(),StocksBlocks.CHISELED_DIORITE.asItem());
            creativeTab.insertAfter(StocksBlocks.CHISELED_DIORITE.asItem(),StocksBlocks.CRACKED_DIORITE_BRICKS.asItem());
            creativeTab.insertAfter(StocksBlocks.CRACKED_DIORITE_BRICKS.asItem(),StocksBlocks.MOSSY_DIORITE_BRICKS.asItem());
            creativeTab.insertAfter(Items.DRIPSTONE_BLOCK,POLISHED_DRIPSTONE.asItem());
            creativeTab.insertAfter(POLISHED_DRIPSTONE.asItem(),POLISHED_DRIPSTONE_STAIRS.asItem());
            creativeTab.insertAfter(POLISHED_DRIPSTONE_STAIRS.asItem(),POLISHED_DRIPSTONE_SLAB.asItem());
            creativeTab.insertAfter(POLISHED_DRIPSTONE_SLAB,DRIPSTONE_BRICKS.asItem());
            creativeTab.insertAfter(DRIPSTONE_BRICKS.asItem(),DRIPSTONE_BRICK_STAIRS.asItem());
            creativeTab.insertAfter(DRIPSTONE_BRICK_STAIRS.asItem(),DRIPSTONE_BRICK_SLAB.asItem());
            creativeTab.insertAfter(DRIPSTONE_BRICK_SLAB.asItem(),DRIPSTONE_BRICK_WALL.asItem());
            creativeTab.insertAfter(DRIPSTONE_BRICK_WALL.asItem(),DRIPSTONE_TILES.asItem());
            creativeTab.insertAfter(DRIPSTONE_TILES.asItem(),DRIPSTONE_PILLAR.asItem());
            creativeTab.insertAfter(DRIPSTONE_PILLAR.asItem(),CHISELED_DRIPSTONE.asItem());
            creativeTab.insertAfter(CHISELED_DRIPSTONE.asItem(),CRACKED_DRIPSTONE_BRICKS.asItem());
            creativeTab.insertAfter(CRACKED_DRIPSTONE_BRICKS.asItem(),MOSSY_DRIPSTONE_BRICKS.asItem());
            creativeTab.insertAfter(Items.CHISELED_RESIN_BRICKS,RESIN_BRICK_PILLAR.asItem());
            creativeTab.accept(CAST_IRON_BLOCK);
            creativeTab.insertAfter(CAST_IRON_BLOCK.asItem(),CAST_IRON_PILLAR.asItem());
            creativeTab.insertAfter(Items.DRIPSTONE_BLOCK,SMOOTH_DRIPSTONE.asItem());
            creativeTab.insertAfter(Items.CRACKED_DEEPSLATE_BRICKS,COVERED_DEEPSLATE_BRICKS.asItem());
            creativeTab.accept(SUGAR_CUBE);
            creativeTab.insertAfter(Items.SMOOTH_BASALT,BASALT_BRICKS.asItem());
            creativeTab.insertAfter(BASALT_BRICKS.asItem(),BASALT_BRICK_STAIRS.asItem());
            creativeTab.insertAfter(BASALT_BRICK_STAIRS.asItem(),BASALT_BRICK_SLAB.asItem());
            creativeTab.insertAfter(BASALT_BRICK_SLAB.asItem(),BASALT_BRICK_WALL.asItem());
            creativeTab.insertAfter(BASALT_BRICK_WALL.asItem(),BASALT_TILES.asItem());
            creativeTab.insertAfter(BASALT_TILES.asItem(),CHISELED_BASALT.asItem());
            creativeTab.insertAfter(Items.RED_NETHER_BRICKS, CHISELED_RED_NETHER_BRICKS.asItem());
            creativeTab.insertAfter(Items.RED_NETHER_BRICK_WALL, CRACKED_RED_NETHER_BRICKS.asItem());
            creativeTab.insertAfter(Items.SULFUR_BRICK_WALL, CRACKED_SULFUR_BRICKS.asItem());
            creativeTab.insertAfter(Items.CHISELED_SULFUR, SULFUR_PILLAR.asItem());
            creativeTab.insertAfter(Items.CINNABAR_BRICK_WALL, CRACKED_CINNABAR_BRICKS.asItem());
            creativeTab.insertAfter(Items.CHISELED_CINNABAR, CINNABAR_PILLAR.asItem());
            creativeTab.insertAfter(Items.END_STONE_BRICK_WALL, END_STONE_PILLAR.asItem());
            creativeTab.insertAfter(Items.END_STONE_BRICK_WALL, CHISELED_END_STONE.asItem());
            creativeTab.insertAfter(Items.END_STONE_BRICK_WALL, CRACKED_END_STONE_BRICKS.asItem());
            creativeTab.insertAfter(Items.PRISMARINE_BRICK_SLAB, CHISELED_PRISMARINE_BRICKS.asItem());
            creativeTab.insertAfter(Items.DARK_PRISMARINE_SLAB, CHISELED_DARK_PRISMARINE.asItem());
            creativeTab.insertBefore(Items.PURPUR_PILLAR, CHISELED_PURPUR.asItem());
        });

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.COLORED_BLOCKS).register((creativeTab) -> {
            creativeTab.insertAfter(Items.TINTED_GLASS,StocksBlocks.OBSIDIAN_GLASS.asItem());
            creativeTab.insertAfter(Items.GLASS_PANE,StocksBlocks.OBSIDIAN_GLASS_PANE.asItem());
            creativeTab.insertAfter(Items.GLAZED_TERRACOTTA.pink().asItem(),CARVED_BONE_BLOCK.asItem());
            creativeTab.insertAfter(CARVED_BONE_BLOCK.asItem(),PINK_CARVED_BONE_BLOCK.asItem());
            creativeTab.insertAfter(CARVED_BONE_BLOCK.asItem(),MAGENTA_CARVED_BONE_BLOCK.asItem());
            creativeTab.insertAfter(CARVED_BONE_BLOCK.asItem(),PURPLE_CARVED_BONE_BLOCK.asItem());
            creativeTab.insertAfter(CARVED_BONE_BLOCK.asItem(),BLUE_CARVED_BONE_BLOCK.asItem());
            creativeTab.insertAfter(CARVED_BONE_BLOCK.asItem(),LIGHT_BLUE_CARVED_BONE_BLOCK.asItem());
            creativeTab.insertAfter(CARVED_BONE_BLOCK.asItem(),CYAN_CARVED_BONE_BLOCK.asItem());
            creativeTab.insertAfter(CARVED_BONE_BLOCK.asItem(),GREEN_CARVED_BONE_BLOCK.asItem());
            creativeTab.insertAfter(CARVED_BONE_BLOCK.asItem(),LIME_CARVED_BONE_BLOCK.asItem());
            creativeTab.insertAfter(CARVED_BONE_BLOCK.asItem(),YELLOW_CARVED_BONE_BLOCK.asItem());
            creativeTab.insertAfter(CARVED_BONE_BLOCK.asItem(),ORANGE_CARVED_BONE_BLOCK.asItem());
            creativeTab.insertAfter(CARVED_BONE_BLOCK.asItem(),RED_CARVED_BONE_BLOCK.asItem());
            creativeTab.insertAfter(CARVED_BONE_BLOCK.asItem(),BROWN_CARVED_BONE_BLOCK.asItem());
            creativeTab.insertAfter(CARVED_BONE_BLOCK.asItem(),BLACK_CARVED_BONE_BLOCK.asItem());
            creativeTab.insertAfter(CARVED_BONE_BLOCK.asItem(),GRAY_CARVED_BONE_BLOCK.asItem());
            creativeTab.insertAfter(CARVED_BONE_BLOCK.asItem(),LIGHT_GRAY_CARVED_BONE_BLOCK.asItem());
            creativeTab.insertAfter(CARVED_BONE_BLOCK.asItem(),WHITE_CARVED_BONE_BLOCK.asItem());
            creativeTab.insertAfter(Items.TERRACOTTA,TERRACOTTA_BRICKS.asItem());
            creativeTab.insertAfter(TERRACOTTA_BRICKS.asItem(),TERRACOTTA_BRICK_STAIRS.asItem());
            creativeTab.insertAfter(TERRACOTTA_BRICK_STAIRS.asItem(),TERRACOTTA_BRICK_SLAB.asItem());
            creativeTab.insertAfter(TERRACOTTA_BRICK_SLAB.asItem(),TERRACOTTA_BRICK_WALL.asItem());
            creativeTab.insertAfter(TERRACOTTA_BRICK_WALL.asItem(),CRACKED_TERRACOTTA_BRICKS.asItem());
            creativeTab.insertAfter(CRACKED_TERRACOTTA_BRICKS.asItem(),CHISELED_TERRACOTTA.asItem());
            creativeTab.insertAfter(CHISELED_TERRACOTTA.asItem(),TERRACOTTA_PILLAR.asItem());
            creativeTab.insertAfter(Items.DYED_TERRACOTTA.yellow(),YELLOW_TERRACOTTA_BRICKS.asItem());
            creativeTab.insertAfter(YELLOW_TERRACOTTA_BRICKS.asItem(),YELLOW_TERRACOTTA_BRICK_STAIRS.asItem());
            creativeTab.insertAfter(YELLOW_TERRACOTTA_BRICK_STAIRS.asItem(),YELLOW_TERRACOTTA_BRICK_SLAB.asItem());
            creativeTab.insertAfter(YELLOW_TERRACOTTA_BRICK_SLAB.asItem(),YELLOW_TERRACOTTA_BRICK_WALL.asItem());
            creativeTab.insertAfter(YELLOW_TERRACOTTA_BRICK_WALL.asItem(),CRACKED_YELLOW_TERRACOTTA_BRICKS.asItem());
            creativeTab.insertAfter(CRACKED_YELLOW_TERRACOTTA_BRICKS.asItem(),YELLOW_CHISELED_TERRACOTTA.asItem());
            creativeTab.insertAfter(YELLOW_CHISELED_TERRACOTTA.asItem(),YELLOW_TERRACOTTA_PILLAR.asItem());
            creativeTab.insertAfter(Items.DYED_TERRACOTTA.lightGray(),LIGHT_GRAY_TERRACOTTA_BRICKS.asItem());
            creativeTab.insertAfter(LIGHT_GRAY_TERRACOTTA_BRICKS.asItem(),LIGHT_GRAY_TERRACOTTA_BRICK_STAIRS.asItem());
            creativeTab.insertAfter(LIGHT_GRAY_TERRACOTTA_BRICK_STAIRS.asItem(),LIGHT_GRAY_TERRACOTTA_BRICK_SLAB.asItem());
            creativeTab.insertAfter(LIGHT_GRAY_TERRACOTTA_BRICK_SLAB.asItem(),LIGHT_GRAY_TERRACOTTA_BRICK_WALL.asItem());
            creativeTab.insertAfter(LIGHT_GRAY_TERRACOTTA_BRICK_WALL.asItem(),CRACKED_LIGHT_GRAY_TERRACOTTA_BRICKS.asItem());
            creativeTab.insertAfter(CRACKED_LIGHT_GRAY_TERRACOTTA_BRICKS.asItem(),LIGHT_GRAY_CHISELED_TERRACOTTA.asItem());
            creativeTab.insertAfter(LIGHT_GRAY_CHISELED_TERRACOTTA.asItem(),LIGHT_GRAY_TERRACOTTA_PILLAR.asItem());
            creativeTab.insertAfter(Items.DYED_TERRACOTTA.white(),WHITE_TERRACOTTA_BRICKS.asItem());
            creativeTab.insertAfter(WHITE_TERRACOTTA_BRICKS.asItem(),WHITE_TERRACOTTA_BRICK_STAIRS.asItem());
            creativeTab.insertAfter(WHITE_TERRACOTTA_BRICK_STAIRS.asItem(),WHITE_TERRACOTTA_BRICK_SLAB.asItem());
            creativeTab.insertAfter(WHITE_TERRACOTTA_BRICK_SLAB.asItem(),WHITE_TERRACOTTA_BRICK_WALL.asItem());
            creativeTab.insertAfter(WHITE_TERRACOTTA_BRICK_WALL.asItem(),CRACKED_WHITE_TERRACOTTA_BRICKS.asItem());
            creativeTab.insertAfter(CRACKED_WHITE_TERRACOTTA_BRICKS.asItem(),WHITE_CHISELED_TERRACOTTA.asItem());
            creativeTab.insertAfter(WHITE_CHISELED_TERRACOTTA.asItem(),WHITE_TERRACOTTA_PILLAR.asItem());
            creativeTab.insertAfter(Items.DYED_TERRACOTTA.green(),GREEN_TERRACOTTA_BRICKS.asItem());
            creativeTab.insertAfter(GREEN_TERRACOTTA_BRICKS.asItem(),GREEN_TERRACOTTA_BRICK_STAIRS.asItem());
            creativeTab.insertAfter(GREEN_TERRACOTTA_BRICK_STAIRS.asItem(),GREEN_TERRACOTTA_BRICK_SLAB.asItem());
            creativeTab.insertAfter(GREEN_TERRACOTTA_BRICK_SLAB.asItem(),GREEN_TERRACOTTA_BRICK_WALL.asItem());
            creativeTab.insertAfter(GREEN_TERRACOTTA_BRICK_WALL.asItem(),CRACKED_GREEN_TERRACOTTA_BRICKS.asItem());
            creativeTab.insertAfter(CRACKED_GREEN_TERRACOTTA_BRICKS.asItem(),GREEN_CHISELED_TERRACOTTA.asItem());
            creativeTab.insertAfter(GREEN_CHISELED_TERRACOTTA.asItem(),GREEN_TERRACOTTA_PILLAR.asItem());
            creativeTab.insertAfter(Items.DYED_TERRACOTTA.orange(),ORANGE_TERRACOTTA_BRICKS.asItem());
            creativeTab.insertAfter(ORANGE_TERRACOTTA_BRICKS.asItem(),ORANGE_TERRACOTTA_BRICK_STAIRS.asItem());
            creativeTab.insertAfter(ORANGE_TERRACOTTA_BRICK_STAIRS.asItem(),ORANGE_TERRACOTTA_BRICK_SLAB.asItem());
            creativeTab.insertAfter(ORANGE_TERRACOTTA_BRICK_SLAB.asItem(),ORANGE_TERRACOTTA_BRICK_WALL.asItem());
            creativeTab.insertAfter(ORANGE_TERRACOTTA_BRICK_WALL.asItem(),CRACKED_ORANGE_TERRACOTTA_BRICKS.asItem());
            creativeTab.insertAfter(CRACKED_ORANGE_TERRACOTTA_BRICKS.asItem(),ORANGE_CHISELED_TERRACOTTA.asItem());
            creativeTab.insertAfter(ORANGE_CHISELED_TERRACOTTA.asItem(),ORANGE_TERRACOTTA_PILLAR.asItem());

        });
    }
}
