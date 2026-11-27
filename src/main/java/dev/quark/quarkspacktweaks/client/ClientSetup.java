package dev.quark.quarkspacktweaks.client;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.common.NeoForge;

/** Loaded only on the physical client. */
public final class ClientSetup {
    private ClientSetup() {}

    public static void register(IEventBus modBus) {
        modBus.addListener((FMLClientSetupEvent e) -> CastGlow.init());
        NeoForge.EVENT_BUS.addListener(CastGlow::onClientTick);
    }
}
