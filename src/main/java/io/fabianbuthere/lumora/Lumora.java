package io.fabianbuthere.lumora;

import com.mojang.logging.LogUtils;
import io.fabianbuthere.lumora.block.ModBlocks;
import io.fabianbuthere.lumora.item.ModCreativeModeTabs;
import io.fabianbuthere.lumora.item.ModItems;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;

@Mod(Lumora.MOD_ID)
public class Lumora
{
    public static final String MOD_ID = "lumora";
    public static final Logger LOGGER = LogUtils.getLogger();

    public Lumora(FMLJavaModLoadingContext context)
    {
        IEventBus modEventBus = context.getModEventBus();

        modEventBus.addListener(this::commonSetup);

        ModBlocks.register(modEventBus);
        ModItems.register(modEventBus);

        ModCreativeModeTabs.register(modEventBus);

        MinecraftForge.EVENT_BUS.register(this);
    }

    @SuppressWarnings("removal")
    public Lumora() {
        this(FMLJavaModLoadingContext.get());
    }

    private void commonSetup(final FMLCommonSetupEvent event)
    {
        LOGGER.info("Lumora initialized!");
    }
}
