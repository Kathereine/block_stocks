package kath.blocks.client.datagen;

import kath.blocks.BlockStocks;
import kath.blocks.StocksBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.advancements.Advancement;
import net.minecraft.core.HolderLookup;
// import net.minecraft.core.registries.Registries;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.BlockFamily;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.flag.FeatureFlags;
// import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

import java.util.concurrent.CompletableFuture;

public class StocksRecipeProvider extends FabricRecipeProvider {
    public StocksRecipeProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected RecipeProvider createRecipeProvider(HolderLookup.Provider registries, BootstrapContext<Recipe<?>> recipeContext, BootstrapContext<Advancement> advancementContext) {
        return new RecipeProvider(recipeContext, advancementContext) {
            @Override
            public void buildRecipes() {
                // HolderLookup.RegistryLookup<Item> itemLookup = registries.lookupOrThrow(Registries.ITEM);

                generateRecipes(StocksBlocks.POLISHED_ANDESITE_STOCKS,FeatureFlags.DEFAULT_FLAGS);
                generateRecipes(StocksBlocks.ANDESITE_BRICK_FAMILY,FeatureFlags.DEFAULT_FLAGS);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS,StocksBlocks.CHISELED_ANDESITE.asItem(),Items.POLISHED_ANDESITE);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS,StocksBlocks.CHISELED_ANDESITE.asItem(),Items.ANDESITE);
                shapeless(RecipeCategory.BUILDING_BLOCKS, StocksBlocks.MOSSY_ANDESITE_BRICKS.asItem())
                        .requires(StocksBlocks.ANDESITE_BRICKS.asItem())
                        .requires(Items.MOSS_BLOCK)
                        .unlockedBy(getHasName(StocksBlocks.ANDESITE_BRICKS.asItem()), has(StocksBlocks.ANDESITE_BRICKS.asItem()))
                        .save(output);
                shaped(RecipeCategory.BUILDING_BLOCKS, StocksBlocks.CHISELED_ANDESITE.asItem())
                        .pattern("s")
                        .pattern("s")
                        .define('s', Items.POLISHED_ANDESITE_SLAB)
                        .unlockedBy(getHasName(Items.POLISHED_ANDESITE_SLAB), has(Items.POLISHED_ANDESITE_SLAB))
                        .save(output);
                generateStonecutterFamilyRecipesNewBase(StocksBlocks.ANDESITE_BRICK_FAMILY, Blocks.ANDESITE);
                generateStonecutterFamilyRecipesNewBase(StocksBlocks.ANDESITE_BRICK_FAMILY, Blocks.POLISHED_ANDESITE);
                generateStonecutterFamilyRecipesNewBase(StocksBlocks.POLISHED_ANDESITE_STOCKS,Blocks.ANDESITE);
                generateRecipes(StocksBlocks.MAGMA_BRICK_FAMILY, FeatureFlags.DEFAULT_FLAGS);
                generateStonecutterFamilyRecipesNewBase(StocksBlocks.MAGMA_BRICK_FAMILY,Blocks.MAGMA_BLOCK);
                shaped(RecipeCategory.BUILDING_BLOCKS, StocksBlocks.MUD_BRICK_PILLAR.asItem(), 2)
                        .pattern("s")
                        .pattern("s")
                        .define('s', Items.MUD_BRICKS)
                        .unlockedBy(getHasName(Items.MUD_BRICKS), has(Items.MUD_BRICKS))
                        .save(output);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS,StocksBlocks.MUD_BRICK_PILLAR.asItem(),Items.MUD_BRICKS);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS,StocksBlocks.MUD_BRICK_PILLAR.asItem(),Items.MUD);
                shaped(RecipeCategory.BUILDING_BLOCKS, StocksBlocks.DARK_PRISMARINE_PILLAR.asItem(), 2)
                        .pattern("s")
                        .pattern("s")
                        .define('s', Items.DARK_PRISMARINE)
                        .unlockedBy(getHasName(Items.DARK_PRISMARINE), has(Items.DARK_PRISMARINE))
                        .save(output);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS,StocksBlocks.DARK_PRISMARINE_PILLAR.asItem(),Items.DARK_PRISMARINE);
                shaped(RecipeCategory.BUILDING_BLOCKS, StocksBlocks.PRISMARINE_PILLAR.asItem(), 2)
                        .pattern("s")
                        .pattern("s")
                        .define('s', Items.PRISMARINE)
                        .unlockedBy(getHasName(Items.PRISMARINE), has(Items.PRISMARINE))
                        .save(output);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS,StocksBlocks.PRISMARINE_PILLAR.asItem(),Items.PRISMARINE);
                shaped(RecipeCategory.BUILDING_BLOCKS, StocksBlocks.STONE_PILLAR.asItem(),2)
                        .pattern("s")
                        .pattern("s")
                        .define('s', Items.STONE)
                        .unlockedBy(getHasName(Items.STONE), has(Items.STONE))
                        .save(output);
                shaped(RecipeCategory.BUILDING_BLOCKS, StocksBlocks.STONE_TILES.asItem(),4)
                        .pattern("ss")
                        .pattern("ss")
                        .define('s', Items.STONE_BRICKS)
                        .unlockedBy(getHasName(Items.STONE_BRICKS), has(Items.STONE_BRICKS))
                        .save(output);
                shaped(RecipeCategory.BUILDING_BLOCKS, StocksBlocks.SUGAR_CUBE.asItem(),1)
                        .pattern("ss")
                        .pattern("ss")
                        .define('s', Items.SUGAR)
                        .unlockedBy(getHasName(Items.SUGAR), has(Items.SUGAR))
                        .save(output);
                shapeless(RecipeCategory.BUILDING_BLOCKS, Items.SUGAR)
                        .requires(StocksBlocks.SUGAR_CUBE.asItem())
                        .unlockedBy(getHasName(StocksBlocks.SUGAR_CUBE.asItem()), has(StocksBlocks.SUGAR_CUBE.asItem()))
                        .save(output);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS,Items.STONE,StocksBlocks.STONE_PILLAR.asItem());
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS,Items.STONE_BRICKS,StocksBlocks.STONE_TILES.asItem());
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS,Items.STONE,StocksBlocks.STONE_TILES.asItem());
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS,StocksBlocks.CAST_IRON_BLOCK,Items.ANVIL);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS,StocksBlocks.CAST_IRON_BLOCK,Items.CHIPPED_ANVIL);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS,StocksBlocks.CAST_IRON_BLOCK,Items.DAMAGED_ANVIL);
                shaped(RecipeCategory.BUILDING_BLOCKS, StocksBlocks.CAST_IRON_PILLAR.asItem(),2)
                        .pattern("s")
                        .pattern("s")
                        .define('s', StocksBlocks.CAST_IRON_BLOCK.asItem())
                        .unlockedBy(getHasName(StocksBlocks.CAST_IRON_BLOCK.asItem()), has(StocksBlocks.CAST_IRON_BLOCK.asItem()))
                        .save(output);
                generateRecipes(StocksBlocks.POLISHED_GRANITE_STOCKS,FeatureFlags.DEFAULT_FLAGS);
                generateRecipes(StocksBlocks.GRANITE_BRICK_FAMILY,FeatureFlags.DEFAULT_FLAGS);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS,StocksBlocks.CHISELED_GRANITE.asItem(),Items.POLISHED_GRANITE);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS,StocksBlocks.CHISELED_GRANITE.asItem(),Items.GRANITE);
                shapeless(RecipeCategory.BUILDING_BLOCKS, StocksBlocks.MOSSY_GRANITE_BRICKS.asItem())
                        .requires(StocksBlocks.GRANITE_BRICKS.asItem())
                        .requires(Items.MOSS_BLOCK)
                        .unlockedBy(getHasName(StocksBlocks.GRANITE_BRICKS.asItem()), has(StocksBlocks.GRANITE_BRICKS.asItem()))
                        .save(output);
                shaped(RecipeCategory.BUILDING_BLOCKS, StocksBlocks.CHISELED_GRANITE.asItem())
                        .pattern("s")
                        .pattern("s")
                        .define('s', Items.POLISHED_GRANITE_SLAB)
                        .unlockedBy(getHasName(Items.POLISHED_GRANITE_SLAB), has(Items.POLISHED_GRANITE_SLAB))
                        .save(output);
                generateStonecutterFamilyRecipesNewBase(StocksBlocks.GRANITE_BRICK_FAMILY, Blocks.GRANITE);
                generateStonecutterFamilyRecipesNewBase(StocksBlocks.GRANITE_BRICK_FAMILY, Blocks.POLISHED_GRANITE);
                generateStonecutterFamilyRecipesNewBase(StocksBlocks.POLISHED_GRANITE_STOCKS,Blocks.GRANITE);
                generateRecipes(StocksBlocks.POLISHED_DIORITE_STOCKS,FeatureFlags.DEFAULT_FLAGS);
                generateRecipes(StocksBlocks.DIORITE_BRICK_FAMILY,FeatureFlags.DEFAULT_FLAGS);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS,StocksBlocks.CHISELED_DIORITE.asItem(),Items.POLISHED_DIORITE);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS,StocksBlocks.CHISELED_DIORITE.asItem(),Items.DIORITE);
                shapeless(RecipeCategory.BUILDING_BLOCKS, StocksBlocks.MOSSY_DIORITE_BRICKS.asItem())
                        .requires(StocksBlocks.DIORITE_BRICKS.asItem())
                        .requires(Items.MOSS_BLOCK)
                        .unlockedBy(getHasName(StocksBlocks.DIORITE_BRICKS.asItem()), has(StocksBlocks.DIORITE_BRICKS.asItem()))
                        .save(output);
                shaped(RecipeCategory.BUILDING_BLOCKS, StocksBlocks.CHISELED_DIORITE.asItem())
                        .pattern("s")
                        .pattern("s")
                        .define('s', Items.POLISHED_DIORITE_SLAB)
                        .unlockedBy(getHasName(Items.POLISHED_DIORITE_SLAB), has(Items.POLISHED_DIORITE_SLAB))
                        .save(output);
                generateStonecutterFamilyRecipesNewBase(StocksBlocks.DIORITE_BRICK_FAMILY, Blocks.DIORITE);
                generateStonecutterFamilyRecipesNewBase(StocksBlocks.DIORITE_BRICK_FAMILY, Blocks.POLISHED_DIORITE);
                generateStonecutterFamilyRecipesNewBase(StocksBlocks.POLISHED_DIORITE_STOCKS,Blocks.DIORITE);
                generateRecipes(StocksBlocks.POLISHED_DRIPSTONE_FAMILY,FeatureFlags.DEFAULT_FLAGS);
                generateRecipes(StocksBlocks.DRIPSTONE_BRICK_FAMILY,FeatureFlags.DEFAULT_FLAGS);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS,StocksBlocks.CHISELED_DRIPSTONE.asItem(),StocksBlocks.POLISHED_DRIPSTONE.asItem());
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS,StocksBlocks.POLISHED_DRIPSTONE.asItem(),Items.DRIPSTONE_BLOCK);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS,StocksBlocks.CHISELED_DRIPSTONE.asItem(),Items.DRIPSTONE_BLOCK);
                shapeless(RecipeCategory.BUILDING_BLOCKS, StocksBlocks.MOSSY_DRIPSTONE_BRICKS.asItem())
                        .requires(StocksBlocks.DRIPSTONE_BRICKS.asItem())
                        .requires(Items.MOSS_BLOCK)
                        .unlockedBy(getHasName(StocksBlocks.DRIPSTONE_BRICKS.asItem()), has(StocksBlocks.DRIPSTONE_BRICKS.asItem()))
                        .save(output);
                shaped(RecipeCategory.BUILDING_BLOCKS, StocksBlocks.CHISELED_DRIPSTONE.asItem())
                        .pattern("s")
                        .pattern("s")
                        .define('s', StocksBlocks.POLISHED_DRIPSTONE_SLAB.asItem())
                        .unlockedBy(getHasName(StocksBlocks.POLISHED_DRIPSTONE_SLAB.asItem()), has(StocksBlocks.POLISHED_DRIPSTONE_SLAB.asItem()))
                        .save(output);
                generateStonecutterFamilyRecipesNewBase(StocksBlocks.DRIPSTONE_BRICK_FAMILY, Blocks.DRIPSTONE_BLOCK);
                generateStonecutterFamilyRecipesNewBase(StocksBlocks.DRIPSTONE_BRICK_FAMILY, StocksBlocks.POLISHED_DRIPSTONE);
                generateStonecutterFamilyRecipesNewBase(StocksBlocks.POLISHED_DRIPSTONE_FAMILY,Blocks.DRIPSTONE_BLOCK);
                smeltingResultFromBase(StocksBlocks.SMOOTH_DRIPSTONE.asItem(),Items.DRIPSTONE_BLOCK);
                shaped(RecipeCategory.BUILDING_BLOCKS, StocksBlocks.CARVED_BONE_BLOCK.asItem(),1)
                        .pattern("ss")
                        .pattern("ss")
                        .define('s', Items.BONE)
                        .unlockedBy(getHasName(Items.BONE), has(Items.BONE))
                        .save(output);
                shapeless(RecipeCategory.BUILDING_BLOCKS,StocksBlocks.RED_CARVED_BONE_BLOCK.asItem())
                        .requires(Items.DYE.red())
                        .requires(TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(BlockStocks.MOD_ID,"carved_bone_blocks")))
                        .unlockedBy(getHasName(StocksBlocks.CARVED_BONE_BLOCK.asItem()), has(StocksBlocks.CARVED_BONE_BLOCK.asItem()))
                        .save(output);
                shapeless(RecipeCategory.BUILDING_BLOCKS,StocksBlocks.ORANGE_CARVED_BONE_BLOCK.asItem())
                        .requires(Items.DYE.orange())
                        .requires(TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(BlockStocks.MOD_ID,"carved_bone_blocks")))
                        .unlockedBy(getHasName(StocksBlocks.CARVED_BONE_BLOCK.asItem()), has(StocksBlocks.CARVED_BONE_BLOCK.asItem()))
                        .save(output);
                shapeless(RecipeCategory.BUILDING_BLOCKS,StocksBlocks.YELLOW_CARVED_BONE_BLOCK.asItem())
                        .requires(Items.DYE.yellow())
                        .requires(TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(BlockStocks.MOD_ID,"carved_bone_blocks")))
                        .unlockedBy(getHasName(StocksBlocks.CARVED_BONE_BLOCK.asItem()), has(StocksBlocks.CARVED_BONE_BLOCK.asItem()))
                        .save(output);
                shapeless(RecipeCategory.BUILDING_BLOCKS,StocksBlocks.LIME_CARVED_BONE_BLOCK.asItem())
                        .requires(Items.DYE.lime())
                        .requires(TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(BlockStocks.MOD_ID,"carved_bone_blocks")))
                        .unlockedBy(getHasName(StocksBlocks.CARVED_BONE_BLOCK.asItem()), has(StocksBlocks.CARVED_BONE_BLOCK.asItem()))
                        .save(output);
                shapeless(RecipeCategory.BUILDING_BLOCKS,StocksBlocks.GREEN_CARVED_BONE_BLOCK.asItem())
                        .requires(Items.DYE.green())
                        .requires(TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(BlockStocks.MOD_ID,"carved_bone_blocks")))
                        .unlockedBy(getHasName(StocksBlocks.CARVED_BONE_BLOCK.asItem()), has(StocksBlocks.CARVED_BONE_BLOCK.asItem()))
                        .save(output);
                shapeless(RecipeCategory.BUILDING_BLOCKS,StocksBlocks.CYAN_CARVED_BONE_BLOCK.asItem())
                        .requires(Items.DYE.cyan())
                        .requires(TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(BlockStocks.MOD_ID,"carved_bone_blocks")))
                        .unlockedBy(getHasName(StocksBlocks.CARVED_BONE_BLOCK.asItem()), has(StocksBlocks.CARVED_BONE_BLOCK.asItem()))
                        .save(output);
                shapeless(RecipeCategory.BUILDING_BLOCKS,StocksBlocks.LIGHT_BLUE_CARVED_BONE_BLOCK.asItem())
                        .requires(Items.DYE.lightBlue())
                        .requires(TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(BlockStocks.MOD_ID,"carved_bone_blocks")))
                        .unlockedBy(getHasName(StocksBlocks.CARVED_BONE_BLOCK.asItem()), has(StocksBlocks.CARVED_BONE_BLOCK.asItem()))
                        .save(output);
                shapeless(RecipeCategory.BUILDING_BLOCKS,StocksBlocks.BLUE_CARVED_BONE_BLOCK.asItem())
                        .requires(Items.DYE.blue())
                        .requires(TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(BlockStocks.MOD_ID,"carved_bone_blocks")))
                        .unlockedBy(getHasName(StocksBlocks.CARVED_BONE_BLOCK.asItem()), has(StocksBlocks.CARVED_BONE_BLOCK.asItem()))
                        .save(output);
                shapeless(RecipeCategory.BUILDING_BLOCKS,StocksBlocks.PURPLE_CARVED_BONE_BLOCK.asItem())
                        .requires(Items.DYE.purple())
                        .requires(TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(BlockStocks.MOD_ID,"carved_bone_blocks")))
                        .unlockedBy(getHasName(StocksBlocks.CARVED_BONE_BLOCK.asItem()), has(StocksBlocks.CARVED_BONE_BLOCK.asItem()))
                        .save(output);
                shapeless(RecipeCategory.BUILDING_BLOCKS,StocksBlocks.MAGENTA_CARVED_BONE_BLOCK.asItem())
                        .requires(Items.DYE.magenta())
                        .requires(TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(BlockStocks.MOD_ID,"carved_bone_blocks")))
                        .unlockedBy(getHasName(StocksBlocks.CARVED_BONE_BLOCK.asItem()), has(StocksBlocks.CARVED_BONE_BLOCK.asItem()))
                        .save(output);
                shapeless(RecipeCategory.BUILDING_BLOCKS,StocksBlocks.PINK_CARVED_BONE_BLOCK.asItem())
                        .requires(Items.DYE.pink())
                        .requires(TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(BlockStocks.MOD_ID,"carved_bone_blocks")))
                        .unlockedBy(getHasName(StocksBlocks.CARVED_BONE_BLOCK.asItem()), has(StocksBlocks.CARVED_BONE_BLOCK.asItem()))
                        .save(output);
                shapeless(RecipeCategory.BUILDING_BLOCKS,StocksBlocks.BROWN_CARVED_BONE_BLOCK.asItem())
                        .requires(Items.DYE.brown())
                        .requires(TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(BlockStocks.MOD_ID,"carved_bone_blocks")))
                        .unlockedBy(getHasName(StocksBlocks.CARVED_BONE_BLOCK.asItem()), has(StocksBlocks.CARVED_BONE_BLOCK.asItem()))
                        .save(output);
                shapeless(RecipeCategory.BUILDING_BLOCKS,StocksBlocks.BLACK_CARVED_BONE_BLOCK.asItem())
                        .requires(Items.DYE.black())
                        .requires(TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(BlockStocks.MOD_ID,"carved_bone_blocks")))
                        .unlockedBy(getHasName(StocksBlocks.CARVED_BONE_BLOCK.asItem()), has(StocksBlocks.CARVED_BONE_BLOCK.asItem()))
                        .save(output);
                shapeless(RecipeCategory.BUILDING_BLOCKS,StocksBlocks.GRAY_CARVED_BONE_BLOCK.asItem())
                        .requires(Items.DYE.gray())
                        .requires(TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(BlockStocks.MOD_ID,"carved_bone_blocks")))
                        .unlockedBy(getHasName(StocksBlocks.CARVED_BONE_BLOCK.asItem()), has(StocksBlocks.CARVED_BONE_BLOCK.asItem()))
                        .save(output);
                shapeless(RecipeCategory.BUILDING_BLOCKS,StocksBlocks.LIGHT_GRAY_CARVED_BONE_BLOCK.asItem())
                        .requires(Items.DYE.lightGray())
                        .requires(TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(BlockStocks.MOD_ID,"carved_bone_blocks")))
                        .unlockedBy(getHasName(StocksBlocks.CARVED_BONE_BLOCK.asItem()), has(StocksBlocks.CARVED_BONE_BLOCK.asItem()))
                        .save(output);
                shapeless(RecipeCategory.BUILDING_BLOCKS,StocksBlocks.WHITE_CARVED_BONE_BLOCK.asItem())
                        .requires(Items.DYE.white())
                        .requires(TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(BlockStocks.MOD_ID,"carved_bone_blocks")))
                        .unlockedBy(getHasName(StocksBlocks.CARVED_BONE_BLOCK.asItem()), has(StocksBlocks.CARVED_BONE_BLOCK.asItem()))
                        .save(output);
                generateRecipes(StocksBlocks.POLISHED_BEDROCK_FAMILY, FeatureFlags.DEFAULT_FLAGS);
                generateStonecutterFamilyRecipesNewBase(StocksBlocks.POLISHED_BEDROCK_FAMILY,Blocks.BEDROCK);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, StocksBlocks.POLISHED_BEDROCK, Items.BEDROCK);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, StocksBlocks.CARVED_BONE_BLOCK, Items.BONE_BLOCK);
                shapeless(RecipeCategory.BUILDING_BLOCKS, StocksBlocks.COVERED_DEEPSLATE_BRICKS.asItem())
                        .requires(Items.DEEPSLATE_BRICKS)
                        .requires(Items.MOSS_BLOCK)
                        .unlockedBy(getHasName(Items.DEEPSLATE_BRICKS), has(Items.DEEPSLATE_BRICKS))
                        .save(output);
                generateRecipes(StocksBlocks.BASALT_BRICK_FAMILY,FeatureFlags.DEFAULT_FLAGS);
                generateStonecutterFamilyRecipesNewBase(StocksBlocks.BASALT_BRICK_FAMILY,Blocks.SMOOTH_BASALT);
                shaped(RecipeCategory.BUILDING_BLOCKS, StocksBlocks.BASALT_BRICKS.asItem(),4)
                        .pattern("ss")
                        .pattern("ss")
                        .define('s', Items.SMOOTH_BASALT)
                        .unlockedBy(getHasName(Items.SMOOTH_BASALT), has(Items.SMOOTH_BASALT))
                        .save(output);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS,StocksBlocks.BASALT_BRICKS.asItem(),Items.SMOOTH_BASALT);
                smeltingResultFromBase(StocksBlocks.CRACKED_RED_NETHER_BRICKS,Items.RED_NETHER_BRICKS);
                shaped(RecipeCategory.BUILDING_BLOCKS, StocksBlocks.CHISELED_RED_NETHER_BRICKS.asItem())
                        .pattern("s")
                        .pattern("s")
                        .define('s', Items.RED_NETHER_BRICK_SLAB)
                        .unlockedBy(getHasName(Items.RED_NETHER_BRICK_SLAB), has(Items.RED_NETHER_BRICK_SLAB))
                        .save(output);
                generateRecipes(StocksBlocks.SULFUR_BRICK_STOCKS,FeatureFlags.DEFAULT_FLAGS);
                generateRecipes(StocksBlocks.CINNABAR_BRICK_STOCKS,FeatureFlags.DEFAULT_FLAGS);
                generateStonecutterFamilyRecipesNewBase(StocksBlocks.SULFUR_BRICK_STOCKS,Blocks.POLISHED_SULFUR);
                generateStonecutterFamilyRecipesNewBase(StocksBlocks.CINNABAR_BRICK_STOCKS,Blocks.POLISHED_CINNABAR);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS,StocksBlocks.SULFUR_PILLAR.asItem(),Items.SULFUR);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS,StocksBlocks.CINNABAR_PILLAR.asItem(),Items.CINNABAR);
                generateRecipes(StocksBlocks.TERRACOTTA_BRICK_FAMILY,FeatureFlags.DEFAULT_FLAGS);
                shaped(RecipeCategory.BUILDING_BLOCKS, StocksBlocks.TERRACOTTA_BRICKS.asItem(),4)
                        .pattern("ss")
                        .pattern("ss")
                        .define('s', Items.TERRACOTTA)
                        .unlockedBy(getHasName(Items.TERRACOTTA), has(Items.TERRACOTTA))
                        .save(output);
                generateStonecutterFamilyRecipesNewBase(StocksBlocks.TERRACOTTA_BRICK_FAMILY,Blocks.TERRACOTTA);
                generateRecipes(StocksBlocks.YELLOW_TERRACOTTA_BRICK_FAMILY,FeatureFlags.DEFAULT_FLAGS);
                shaped(RecipeCategory.BUILDING_BLOCKS, StocksBlocks.YELLOW_TERRACOTTA_BRICKS.asItem(),4)
                        .pattern("ss")
                        .pattern("ss")
                        .define('s', Items.DYED_TERRACOTTA.yellow())
                        .unlockedBy(getHasName(Items.DYED_TERRACOTTA.yellow()), has(Items.DYED_TERRACOTTA.yellow()))
                        .save(output);
                generateStonecutterFamilyRecipesNewBase(StocksBlocks.YELLOW_TERRACOTTA_BRICK_FAMILY,Blocks.DYED_TERRACOTTA.yellow());
                generateRecipes(StocksBlocks.LIGHT_GRAY_TERRACOTTA_BRICK_FAMILY,FeatureFlags.DEFAULT_FLAGS);
                shaped(RecipeCategory.BUILDING_BLOCKS, StocksBlocks.LIGHT_GRAY_TERRACOTTA_BRICKS.asItem(),4)
                        .pattern("ss")
                        .pattern("ss")
                        .define('s', Items.DYED_TERRACOTTA.lightGray())
                        .unlockedBy(getHasName(Items.DYED_TERRACOTTA.lightGray()), has(Items.DYED_TERRACOTTA.lightGray()))
                        .save(output);
                generateStonecutterFamilyRecipesNewBase(StocksBlocks.LIGHT_GRAY_TERRACOTTA_BRICK_FAMILY,Blocks.DYED_TERRACOTTA.lightGray());

                generateRecipes(StocksBlocks.WHITE_TERRACOTTA_BRICK_FAMILY,FeatureFlags.DEFAULT_FLAGS);
                shaped(RecipeCategory.BUILDING_BLOCKS, StocksBlocks.WHITE_TERRACOTTA_BRICKS.asItem(),4)
                        .pattern("ss")
                        .pattern("ss")
                        .define('s', Items.DYED_TERRACOTTA.white())
                        .unlockedBy(getHasName(Items.DYED_TERRACOTTA.white()), has(Items.DYED_TERRACOTTA.white()))
                        .save(output);
                generateStonecutterFamilyRecipesNewBase(StocksBlocks.WHITE_TERRACOTTA_BRICK_FAMILY,Blocks.DYED_TERRACOTTA.white());

                generateRecipes(StocksBlocks.GREEN_TERRACOTTA_BRICK_FAMILY,FeatureFlags.DEFAULT_FLAGS);
                shaped(RecipeCategory.BUILDING_BLOCKS, StocksBlocks.GREEN_TERRACOTTA_BRICKS.asItem(),4)
                        .pattern("ss")
                        .pattern("ss")
                        .define('s', Items.DYED_TERRACOTTA.green())
                        .unlockedBy(getHasName(Items.DYED_TERRACOTTA.green()), has(Items.DYED_TERRACOTTA.green()))
                        .save(output);
                generateStonecutterFamilyRecipesNewBase(StocksBlocks.GREEN_TERRACOTTA_BRICK_FAMILY,Blocks.DYED_TERRACOTTA.green());

                generateRecipes(StocksBlocks.ORANGE_TERRACOTTA_BRICK_FAMILY,FeatureFlags.DEFAULT_FLAGS);
                shaped(RecipeCategory.BUILDING_BLOCKS, StocksBlocks.ORANGE_TERRACOTTA_BRICKS.asItem(),4)
                        .pattern("ss")
                        .pattern("ss")
                        .define('s', Items.DYED_TERRACOTTA.orange())
                        .unlockedBy(getHasName(Items.DYED_TERRACOTTA.orange()), has(Items.DYED_TERRACOTTA.orange()))
                        .save(output);
                generateStonecutterFamilyRecipesNewBase(StocksBlocks.ORANGE_TERRACOTTA_BRICK_FAMILY,Blocks.DYED_TERRACOTTA.orange());

                shaped(RecipeCategory.BUILDING_BLOCKS, StocksBlocks.CHISELED_DARK_PRISMARINE.asItem(),1)
                        .pattern("s")
                        .pattern("s")
                        .define('s', Items.DARK_PRISMARINE_SLAB)
                        .unlockedBy(getHasName(Items.DARK_PRISMARINE_SLAB), has(Items.DARK_PRISMARINE_SLAB))
                        .save(output);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS,StocksBlocks.CHISELED_DARK_PRISMARINE.asItem(),Items.DARK_PRISMARINE);
                shaped(RecipeCategory.BUILDING_BLOCKS, StocksBlocks.CHISELED_PURPUR.asItem(),1)
                        .pattern("s")
                        .pattern("s")
                        .define('s', Items.PURPUR_SLAB)
                        .unlockedBy(getHasName(Items.PURPUR_SLAB), has(Items.PURPUR_SLAB))
                        .save(output);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS,StocksBlocks.CHISELED_PURPUR.asItem(),Items.PURPUR_BLOCK);
                shaped(RecipeCategory.BUILDING_BLOCKS, StocksBlocks.CHISELED_PRISMARINE_BRICKS.asItem(),1)
                        .pattern("s")
                        .pattern("s")
                        .define('s', Items.PRISMARINE_BRICK_SLAB)
                        .unlockedBy(getHasName(Items.PRISMARINE_BRICK_SLAB), has(Items.PRISMARINE_BRICK_SLAB))
                        .save(output);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS,StocksBlocks.CHISELED_PRISMARINE_BRICKS.asItem(),Items.PRISMARINE_BRICKS);
                shaped(RecipeCategory.BUILDING_BLOCKS, StocksBlocks.CHISELED_END_STONE.asItem(),1)
                        .pattern("s")
                        .pattern("s")
                        .define('s', Items.END_STONE_BRICK_SLAB)
                        .unlockedBy(getHasName(Items.END_STONE_BRICK_SLAB), has(Items.END_STONE_BRICK_SLAB))
                        .save(output);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS,StocksBlocks.CHISELED_END_STONE.asItem(),Items.END_STONE_BRICKS);
                shaped(RecipeCategory.BUILDING_BLOCKS, StocksBlocks.END_STONE_PILLAR.asItem(),2)
                        .pattern("s")
                        .pattern("s")
                        .define('s', Items.END_STONE_BRICKS)
                        .unlockedBy(getHasName(Items.END_STONE_BRICKS), has(Items.END_STONE_BRICKS))
                        .save(output);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS,StocksBlocks.END_STONE_PILLAR.asItem(),Items.END_STONE_BRICKS);
                generateStonecutterFamilyRecipesNewBase(StocksBlocks.ENDSTONE_STOCKS,Blocks.END_STONE);
                smeltingResultFromBase(StocksBlocks.CRACKED_END_STONE_BRICKS.asItem(),Items.END_STONE_BRICKS);
            }

            private void generateStonecutterFamilyRecipesNewBase(BlockFamily family, Block block) {
                family.getVariants().forEach((variant, _) -> this.generateStonecutterRecipe(family, variant, block));
            }
        };
    }

    @Override
    public String getName() {
        return "StocksRecipeProvider";
    }
}
