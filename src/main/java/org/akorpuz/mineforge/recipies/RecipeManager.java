package org.akorpuz.mineforge.recipies;

import net.minecraft.advancements.critereon.ItemPredicate;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import org.akorpuz.mineforge.items.ModItems;

import java.util.concurrent.CompletableFuture;

public class RecipeManager extends RecipeProvider {
    public RecipeManager(PackOutput output, CompletableFuture<HolderLookup.Provider> LookupProvider){
        super(output,LookupProvider);
    }
    @Override
    protected void buildRecipes(RecipeOutput output){
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.CRUCIBLE_COPPER.get())
                .pattern("PPP")
                .pattern("PPP")
                .pattern(" C ")
                .define('P',ModItems.COPPER_DUST.get())
                .define('C',ModItems.CRUCIBLE.get())
                .unlockedBy("has_copper", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(ModItems.CRUCIBLE.get()).build()))
                .save(output);
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.CRUCIBLE_IRON.get())
                .pattern("PPP")
                .pattern("PPP")
                .pattern(" C ")
                .define('P',ModItems.IRON_DUST.get())
                .define('C',ModItems.CRUCIBLE.get())
                .unlockedBy("has_iron", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(ModItems.CRUCIBLE.get()).build()))
                .save(output);
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.CRUCIBLE_GOLD.get())
                .pattern("PPP")
                .pattern("PPP")
                .pattern(" C ")
                .define('P',ModItems.GOLD_DUST.get())
                .define('C',ModItems.CRUCIBLE.get())
                .unlockedBy("has_GOLD", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(ModItems.CRUCIBLE.get()).build()))
                .save(output);
    }
}
