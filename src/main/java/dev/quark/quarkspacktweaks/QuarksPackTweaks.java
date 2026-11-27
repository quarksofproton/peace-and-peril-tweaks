package dev.quark.quarkspacktweaks;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import org.slf4j.Logger;
import com.mojang.logging.LogUtils;

@Mod(QuarksPackTweaks.MOD_ID)
public final class QuarksPackTweaks {
    public static final String MOD_ID = "quarkspack_tweaks";
    public static final Logger LOGGER = LogUtils.getLogger();

    public QuarksPackTweaks(IEventBus modBus, ModContainer container) {
        container.registerConfig(ModConfig.Type.COMMON, Config.COMMON_SPEC);
        container.registerConfig(ModConfig.Type.CLIENT, Config.CLIENT_SPEC);
    }
}
