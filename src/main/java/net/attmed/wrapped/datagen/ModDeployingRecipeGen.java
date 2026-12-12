package net.attmed.wrapped.datagen;

import com.simibubi.create.AllItems;
import com.simibubi.create.api.data.recipe.DeployingRecipeGen;
import net.attmed.wrapped.items.food.ChocolateItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;

import java.util.concurrent.CompletableFuture;

public class ModDeployingRecipeGen extends DeployingRecipeGen {
    GeneratedRecipe WRAPPING_CHOCOLATE = create("wrapping_chocolate",b -> b
            .require(AllItems.BAR_OF_CHOCOLATE)
            .require(ChocolateItems.WRAPPING_PAPER)
            .output(ChocolateItems.WRAPPED_CHOCOLATE_BAR));
    public ModDeployingRecipeGen(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries, "create_wrapped_food");
    }
}
