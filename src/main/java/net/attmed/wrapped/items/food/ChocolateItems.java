package net.attmed.wrapped.items.food;

import com.simibubi.create.AllItems;
import net.attmed.wrapped.CreateWrappedFood;
import net.attmed.wrapped.items.wrapped.WrappedItem;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ChocolateItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(CreateWrappedFood.MODID);

    //Wrapper Paper
    public static final DeferredItem<Item> WRAPPED_PAPER = ITEMS.registerSimpleItem("wrapper_paper");
    //Wrapped Chocolate
    public static final DeferredItem<Item> WRAPPED_CHOCOLATE =
            ITEMS.registerItem("wrapped_chocolate",properties ->
                    new Item(properties.food(
                            new FoodProperties.Builder()
                                    .nutrition(6)
                                    .saturationModifier(0.8F)
                                    .usingConvertsTo(WRAPPED_PAPER)
                                    .build()
                    )));
    public static final DeferredItem<Item> WRAPPED_CHOCOLATE_BAR = ITEMS.registerItem("wrapped_chocolate_bar",
            properties -> new WrappedItem(
                    properties,
                    WRAPPED_CHOCOLATE::asItem,
                    () -> SoundEvents.BUNDLE_REMOVE_ONE)
    );
}
