package io.fabianbuthere.lumora.event;

import io.fabianbuthere.lumora.Lumora;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = Lumora.MOD_ID, value = Dist.CLIENT)
public class ClientEventHandling {
    // Use for client side runtime events
}
