package io.fabianbuthere.lumora.event;

import io.fabianbuthere.lumora.Lumora;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = Lumora.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class ServerBusEventHandling {
    // Use for server side lifecycle events
    // Make sure to manually ensure server side only handling
}
