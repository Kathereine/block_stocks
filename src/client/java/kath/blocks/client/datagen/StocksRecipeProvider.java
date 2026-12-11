package kath.blocks.client.datagen;

import kath.blocks.StocksBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.advancements.Advancement;
import net.minecraft.core.HolderLookup;
// import net.minecraft.core.registries.Registries;
import net.minecraft.data.BlockFamily;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.worldgen.BootstrapContext;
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
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS,Items.STONE,StocksBlocks.STONE_PILLAR.asItem());
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS,Items.STONE_BRICKS,StocksBlocks.STONE_TILES.asItem());
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS,Items.STONE,StocksBlocks.STONE_TILES.asItem());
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
