package kath.blocks.client.datagen;

import kath.blocks.StocksBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.advancements.Advancement;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.BlockFamily;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;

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
                HolderLookup.RegistryLookup<Item> itemLookup = registries.lookupOrThrow(Registries.ITEM);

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
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS,
                        StocksBlocks.ANDESITE_BRICK_FAMILY.get(BlockFamily.Variant.BRICKS).asItem(),
                        Items.ANDESITE);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS,
                        StocksBlocks.ANDESITE_BRICK_FAMILY.get(BlockFamily.Variant.BRICKS).asItem(),
                        Items.POLISHED_ANDESITE);
            }

            private void generateStonecutterFamilyRecipesNewBase(BlockFamily family, Block block) {
                family.getVariants().forEach((variant, vblock) -> {
                    this.generateStonecutterRecipe(family, variant, block);
                });

            }
        };
    }

    @Override
    public String getName() {
        return "StocksRecipeProvider";
    }
}
