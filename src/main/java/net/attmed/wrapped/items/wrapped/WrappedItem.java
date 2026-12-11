package net.attmed.wrapped.items.wrapped;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

import java.util.function.Supplier;

public class WrappedItem extends Item {
    private final Supplier<Item> wrapped_item;
    private final Supplier<SoundEvent> sound;
    public WrappedItem(Properties properties, Supplier<Item> wrapped_item, Supplier<SoundEvent> sound) {
        super(properties);
        this.wrapped_item = wrapped_item;
        this.sound = sound;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand usedHand) {
        //Get Held Item
        ItemStack heldstack = player.getItemInHand(usedHand);
        //Play Tear Sound
        level.playSound(player, player.getX(), player.getY(), player.getZ(), sound.get(), SoundSource.PLAYERS, 1.0F, 1.0F);

        //Change Item
        if(!level.isClientSide)
        {
            ItemStack convertedItem =  new ItemStack(wrapped_item.get());
            if(heldstack.getCount() == 1)
            {
                return InteractionResultHolder.sidedSuccess(convertedItem, level.isClientSide);
            }
            if(!player.getAbilities().instabuild)
            {
                heldstack.shrink(1);
            }
            if(!player.getInventory().add(convertedItem))
            {
                player.drop(convertedItem, false);
            }
        }

        return InteractionResultHolder.sidedSuccess(heldstack, level.isClientSide);
    }
}
