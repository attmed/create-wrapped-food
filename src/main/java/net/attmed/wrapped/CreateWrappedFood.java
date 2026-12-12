package net.attmed.wrapped;

import net.attmed.wrapped.items.food.ChocolateItems;
import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.server.ServerStartingEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(CreateWrappedFood.MODID)
public class CreateWrappedFood {
    // Define mod id in a common place for everything to reference
    public static final String MODID = "create_wrapped_food";
    // Directly reference a slf4j logger
    public static final Logger LOGGER = LogUtils.getLogger();

    // Create a Deferred Register to hold CreativeModeTabs which will all be registered under the "create_wrapped" namespace
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MODID);


    // Creates a creative tab with the id "create_wrapped:wrapped_food_tab" for the mod items
    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> WRAPPED_FOOD_TAB = CREATIVE_MODE_TABS.register("wrapped_food_tab", () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.create_wrapped_food"))
            .withTabsBefore(CreativeModeTabs.SPAWN_EGGS)
            .icon(() -> ChocolateItems.WRAPPED_CHOCOLATE.get().getDefaultInstance())
            .displayItems((parameters, output) -> {

                output.accept(ChocolateItems.WRAPPED_CHOCOLATE.get());
                output.accept(ChocolateItems.WRAPPED_CHOCOLATE_BAR.get());
                output.accept(ChocolateItems.WRAPPING_PAPER.get());

            }).build());


    public CreateWrappedFood(IEventBus modEventBus, ModContainer modContainer) {
        modEventBus.addListener(this::commonSetup);
        ChocolateItems.ITEMS.register(modEventBus);
        CREATIVE_MODE_TABS.register(modEventBus);
        NeoForge.EVENT_BUS.register(this);

        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }

    private void commonSetup(FMLCommonSetupEvent event) {
    }
}
