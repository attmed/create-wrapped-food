package net.attmed.wrapped.items.food;

import com.simibubi.create.content.processing.sequenced.SequencedAssemblyItem;
import net.attmed.wrapped.CreateWrappedFood;
import net.attmed.wrapped.items.wrapped.WrappedItem;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ChocolateItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(CreateWrappedFood.MODID);

    //Wrapper Paper
    public static final DeferredItem<Item> WRAPPING_PAPER = ITEMS.registerSimpleItem("wrapping_paper");
    //Wrapped Chocolate
    public static final DeferredItem<Item> WRAPPED_CHOCOLATE =
            ITEMS.registerItem("wrapped_chocolate",properties ->
                    new Item(properties.food(
                            new FoodProperties.Builder()
                                    .nutrition(6)
                                    .saturationModifier(0.8F)
                                    .usingConvertsTo(WRAPPING_PAPER)
                                    .build()
                    )));
    //Wrapped Chocolate bar (the one that you right click to open)
    public static final DeferredItem<Item> WRAPPED_CHOCOLATE_BAR = ITEMS.registerItem("wrapped_chocolate_bar",
            properties -> new WrappedItem(
                    properties,
                    WRAPPED_CHOCOLATE::asItem,
                    () -> SoundEvents.BUNDLE_REMOVE_ONE)
    );
    public static final DeferredItem<SequencedAssemblyItem> INCOMPLETE_WRAPPING_PAPER = ITEMS.registerItem("incomplete_wrapping_paper", SequencedAssemblyItem::new);

}
