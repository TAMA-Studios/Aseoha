package com.code.aseoha;

import net.minecraft.item.crafting.IRecipeSerializer;
import net.minecraft.item.crafting.SmithingRecipe;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.StringTextComponent;
import net.minecraft.util.text.TranslationTextComponent;

public class Constants {
    public final static TranslationTextComponent WORKBENCH_CATEGORY = new TranslationTextComponent("aseoha.jei.category.workbench");
    public final static ITextComponent AffirmativeK9 = new StringTextComponent("[K9] Affirmative, Master!");
    public final static ITextComponent DoesNotComputeK9 = new StringTextComponent("[K9] Error, Statement Does Not Compute, Aborting!");
    public final static ITextComponent InsufficientDataK9 = new StringTextComponent("[K9] Insufficient Data!");
    public static final TranslationTextComponent TOOLTIP_REENABLED = new TranslationTextComponent("tooltip.item.info.reenabled");
//    public static final ITag.INamedTag<Item> BOOKSHELF_BOOKS = bind("bookshelf_books");
    public final static String waysOfSayingK9[] = {"k9", "k-9", "k 9"};

    IRecipeSerializer<SmithingRecipe> WORKBENCH = IRecipeSerializer.register("aseoha_workbench", new SmithingRecipe.Serializer());

}
