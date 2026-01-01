package io.fabianbuthere.lumora.item;

import io.fabianbuthere.lumora.Lumora;
import io.fabianbuthere.lumora.block.ModBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Lumora.MOD_ID);

    public static final RegistryObject<CreativeModeTab> LUMORA_TAB = CREATIVE_MODE_TABS.register("lumora", () -> CreativeModeTab.builder()
            .icon(() -> new ItemStack(ModBlocks.LARGE_CANDLE.get().asItem()))
            .title(Component.translatable("creative_tab.lumora"))
            .displayItems((pParameters, pOutput) -> {
                pOutput.accept(ModItems.BEESWAX.get());
                pOutput.accept(ModItems.CANDLE_WAX.get());

                pOutput.accept(ModBlocks.LARGE_CANDLE.get());
                for (var entry : ModBlocks.COLORED_LARGE_CANDLES) {
                    pOutput.accept(entry.getA().get());
                }

                pOutput.accept(ModBlocks.HONEY_SCENTED_CANDLE.get());
            })
            .build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
