package net.attmed.wrapped.datagen;

import com.simibubi.create.api.data.recipe.SequencedAssemblyRecipeGen;
import com.simibubi.create.content.kinetics.deployer.DeployerApplicationRecipe;
import com.simibubi.create.content.kinetics.press.PressingRecipe;
import net.attmed.wrapped.items.food.ChocolateItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.Items;

import java.util.concurrent.CompletableFuture;

public class ModSequencedAssemblyGenerator extends SequencedAssemblyRecipeGen {

    public GeneratedRecipe WRAPPING_PAPER_RECIPE = create("wrapping_paper_recipe", b -> b
            .require(Items.PAPER)
            .loops(1)
            .transitionTo(ChocolateItems.INCOMPLETE_WRAPPING_PAPER)
            .addOutput(ChocolateItems.WRAPPING_PAPER.get(), 1)
            .addStep(DeployerApplicationRecipe::new, rb -> rb.require(Items.HONEYCOMB))
            .addStep(DeployerApplicationRecipe::new, rb -> rb.require(Items.IRON_NUGGET))
            .addStep(PressingRecipe::new, rb -> rb)
            .addStep(DeployerApplicationRecipe::new, rb -> rb.require(Items.BROWN_DYE)));

    public ModSequencedAssemblyGenerator(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries, "create_wrapped_food");
    }
}
