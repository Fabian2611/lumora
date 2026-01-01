package io.fabianbuthere.lumora.item;

import io.fabianbuthere.lumora.Lumora;
import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, Lumora.MOD_ID);

    public static final RegistryObject<Item> CANDLE_WAX = ITEMS.register("candle_wax",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> BEESWAX = ITEMS.register("beeswax",
            () -> new Item(new Item.Properties()));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
