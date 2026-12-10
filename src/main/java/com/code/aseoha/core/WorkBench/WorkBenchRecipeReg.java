package com.code.aseoha.core.WorkBench;

import com.code.aseoha.aseoha;
import com.code.aseoha.core.registries.forge.AseohaItems;
import net.minecraft.item.Items;

public class WorkBenchRecipeReg {
    public void Register(){
        aseoha.WorkBenchRecipeHandler.AddRecipe(Items.GREEN_DYE, Items.BOOK, null, null, AseohaItems.MANUAL.get());
    }
}
