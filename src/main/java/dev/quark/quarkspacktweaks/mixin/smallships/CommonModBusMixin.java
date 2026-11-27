package dev.quark.quarkspacktweaks.mixin.smallships;

import dev.quark.quarkspacktweaks.Config;
import net.neoforged.fml.event.config.ModConfigEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Small Ships 2.0.2 handles the base ModConfigEvent, so on Unloading it calls getFullPath() on a detached config and throws at every stop. */
@Mixin(targets = "com.talhanation.smallships.neoforge.common.CommonModBus", remap = false)
public abstract class CommonModBusMixin {
    @Inject(method = "initRegisterConfigs(Lnet/neoforged/fml/event/config/ModConfigEvent;)V", at = @At("HEAD"), cancellable = true)
    private static void qpt$skipUnloading(ModConfigEvent event, CallbackInfo ci) {
        if (event instanceof ModConfigEvent.Unloading && Config.get(Config.SMALLSHIPS_UNLOAD_FIX)) ci.cancel();
    }
}
