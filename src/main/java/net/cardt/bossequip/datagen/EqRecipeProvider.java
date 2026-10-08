package net.cardt.bossequip.datagen;

import net.cardt.bossequip.item.EqItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.common.conditions.IConditionBuilder;

import java.util.concurrent.CompletableFuture;

public class EqRecipeProvider extends RecipeProvider implements IConditionBuilder {
    public EqRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    protected void buildRecipes(RecipeOutput recipeOutput) {
        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, EqItems.HAUNTED_COMPASS.get())
                .pattern("xxx")
                .pattern("xvx")
                .pattern("xxx")
                .define('x', EqItems.HAUNTED_GEM.asItem())
                .define('v', Items.RECOVERY_COMPASS.asItem())
                .unlockedBy("has_haunted_gem", has(EqItems.HAUNTED_GEM.asItem()))
                .save(recipeOutput);
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, EqItems.BATTERY.get())
                .pattern("ncn")
                .pattern("crc")
                .pattern("ncn")
                .define('r', Items.REDSTONE_BLOCK.asItem())
                .define('n', Items.NETHERITE_INGOT.asItem())
                .define('c', Items.COPPER_INGOT.asItem())
                .unlockedBy("has_redstone_block", has(Items.REDSTONE_BLOCK.asItem()))
                .save(recipeOutput);
    }
}
