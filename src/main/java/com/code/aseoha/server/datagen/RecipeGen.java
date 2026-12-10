package com.code.aseoha.server.datagen;

import com.code.aseoha.core.registries.forge.AseohaBlocks;
import com.code.aseoha.core.registries.forge.AseohaItemGroups;
import com.code.aseoha.core.registries.forge.AseohaItems;
import net.minecraft.data.*;
import net.minecraft.item.Items;
import org.jetbrains.annotations.NotNull;

import java.util.function.Consumer;

public class RecipeGen extends RecipeProvider {
    public RecipeGen(DataGenerator generatorIn) {
        super(generatorIn);
    }

    @Override
    protected void buildShapelessRecipes(@NotNull Consumer<IFinishedRecipe> consumer) {
        ShapedRecipeBuilder.shaped(AseohaItems.RED_JELLY_BABY.get()).pattern("ES")
                .define('E', Items.SUGAR)
                .define('S', Items.RED_DYE)
                .group(AseohaItemGroups.ASEOHA_FOOD_GROUP.getRecipeFolderName()).unlockedBy("has_crafting_table", has(Items.SUGAR)).save(consumer);

        ShapelessRecipeBuilder.shapeless(AseohaItems.MANUAL.get()).requires(Items.BOOK).requires(Items.GREEN_DYE).unlockedBy("has_crafting_table", has(Items.BOOK)).save(consumer);

        ShapedRecipeBuilder.shaped(AseohaBlocks.WORKBENCH.get()).pattern("fif").pattern("ere").pattern("e e")
                .define('f', Items.SPRUCE_SLAB)
                .define('i', Items.IRON_INGOT)
                .define('r', Items.GOLD_INGOT)
                .define('e', Items.STICK).group(AseohaItemGroups.ASEOHA_GROUP.getRecipeFolderName()).unlockedBy("has_crafting_table", has(Items.GOLD_INGOT));
    }
}
