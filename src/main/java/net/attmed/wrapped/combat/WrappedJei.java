package net.attmed.wrapped.combat;

import com.simibubi.create.AllRecipeTypes;
import com.simibubi.create.content.kinetics.deployer.DeployerApplicationRecipe;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.constants.VanillaTypes;
import mezz.jei.api.recipe.IFocus;
import mezz.jei.api.recipe.RecipeIngredientRole;
import mezz.jei.api.recipe.RecipeType;
import mezz.jei.api.recipe.advanced.IRecipeManagerPlugin;
import mezz.jei.api.recipe.category.IRecipeCategory;
import mezz.jei.api.registration.IAdvancedRegistration;
import net.attmed.wrapped.items.food.ChocolateItems;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.crafting.RecipeHolder;

import java.util.List;
@JeiPlugin
public class WrappedJei implements IModPlugin {
    public static final RecipeType<RecipeHolder<DeployerApplicationRecipe>> DEPLOYING_TYPE =
            RecipeType.createRecipeHolderType(ResourceLocation.fromNamespaceAndPath("create","deploying"));
    @Override
    public ResourceLocation getPluginUid() {
        return ResourceLocation.fromNamespaceAndPath("create_wrapped_food","jei_plugin");
    }

    @Override
    public void registerAdvanced(IAdvancedRegistration registration) {
        registration.addRecipeManagerPlugin(new IRecipeManagerPlugin() {
            @Override
            public <V> List<RecipeType<?>> getRecipeTypes(IFocus<V> focus) {
                if(isChocolateBarOutputFocus(focus))
                    return List.of(DEPLOYING_TYPE);
                return List.of();
            }

            @Override
            public <T, V> List<T> getRecipes(IRecipeCategory<T> recipeCategory, IFocus<V> focus) {
                if(recipeCategory.getRecipeType().equals(DEPLOYING_TYPE) && isChocolateBarOutputFocus(focus))
                {
                    var level = Minecraft.getInstance().level;
                    if(level == null)
                    {
                        return List.of();
                    }
                    @SuppressWarnings("unchecked")
                    List<T> matchingRecipes = (List<T>) level.getRecipeManager()
                            .getRecipes()
                            .stream()
                            .filter(holder -> holder.value().getType() == AllRecipeTypes.DEPLOYING.getType())
                            .filter(holder -> holder.value().getResultItem(level.registryAccess()).is(ChocolateItems.WRAPPED_CHOCOLATE_BAR.get()))
                            .toList();

                    return matchingRecipes;
                }
                return List.of();
            }

            @Override
            public <T> List<T> getRecipes(IRecipeCategory<T> recipeCategory) {
                return List.of();
            }
            private <V> boolean isChocolateBarOutputFocus(IFocus<V> focus) {
                if (focus.getRole() != RecipeIngredientRole.OUTPUT) {
                    return false;
                }
                return focus.getTypedValue().getIngredient(VanillaTypes.ITEM_STACK)
                        .map(stack -> stack.is(ChocolateItems.WRAPPED_CHOCOLATE.get()))
                        .orElse(false);
            }
        });
    }
}
