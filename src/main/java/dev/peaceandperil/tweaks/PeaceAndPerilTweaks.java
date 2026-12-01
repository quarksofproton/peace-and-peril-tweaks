package dev.peaceandperil.tweaks;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.ModList;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.neoforge.common.NeoForge;
import dev.peaceandperil.tweaks.compat.ChampionsCleanup;
import org.slf4j.Logger;
import com.mojang.logging.LogUtils;

@Mod(PeaceAndPerilTweaks.MOD_ID)
public final class PeaceAndPerilTweaks {
    public static final String MOD_ID = "peace_and_peril_tweaks";
    public static final Logger LOGGER = LogUtils.getLogger();

    public PeaceAndPerilTweaks(IEventBus modBus, ModContainer container) {
        container.registerConfig(ModConfig.Type.COMMON, Config.COMMON_SPEC);
        container.registerConfig(ModConfig.Type.CLIENT, Config.CLIENT_SPEC);
        if (FMLEnvironment.dist == Dist.CLIENT) {
            dev.peaceandperil.tweaks.client.ClientSetup.register(modBus);
        }
        if (ModList.get().isLoaded("champions")) {
            NeoForge.EVENT_BUS.addListener(EventPriority.HIGH, ChampionsCleanup::onJoin);
        }
    }
}
