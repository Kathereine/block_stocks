package kath.blocks.client.datagen;

import kath.blocks.StocksBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.advancements.Advancement;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Recipe;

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

                shaped(RecipeCategory.BUILDING_BLOCKS, StocksBlocks.ANDESITE_BRICKS.asItem())
                        .pattern("ss")
                        .pattern("ss")
                        .define('s', Items.POLISHED_ANDESITE)
                        .unlockedBy(getHasName(Items.POLISHED_ANDESITE), has(Items.POLISHED_ANDESITE))
                        .save(output);
                shaped(RecipeCategory.BUILDING_BLOCKS, StocksBlocks.ANDESITE_BRICK_STAIRS.asItem(), 4)
                        .pattern("s  ")
                        .pattern("ss ")
                        .pattern("sss")
                        .define('s', StocksBlocks.ANDESITE_BRICK_SLAB.asItem())
                        .unlockedBy(getHasName(StocksBlocks.ANDESITE_BRICK_SLAB.asItem()), has(StocksBlocks.ANDESITE_BRICK_SLAB.asItem()))
                        .save(output);
                shaped(RecipeCategory.BUILDING_BLOCKS, StocksBlocks.ANDESITE_BRICK_SLAB.asItem(), 6)
                        .pattern("sss")
                        .define('s', StocksBlocks.ANDESITE_BRICK_SLAB.asItem())
                        .unlockedBy(getHasName(StocksBlocks.ANDESITE_BRICK_SLAB.asItem()), has(StocksBlocks.ANDESITE_BRICK_SLAB.asItem()))
                        .save(output);
                shaped(RecipeCategory.BUILDING_BLOCKS, StocksBlocks.ANDESITE_BRICK_WALL.asItem(), 6)
                        .pattern("sss")
                        .pattern("sss")
                        .define('s', StocksBlocks.ANDESITE_BRICK_SLAB.asItem())
                        .unlockedBy(getHasName(StocksBlocks.ANDESITE_BRICK_SLAB.asItem()), has(StocksBlocks.ANDESITE_BRICK_SLAB.asItem()))
                        .save(output);
            }
        };
    }

    @Override
    public String getName() {
        return "StocksRecipeProvider";
    }
}
