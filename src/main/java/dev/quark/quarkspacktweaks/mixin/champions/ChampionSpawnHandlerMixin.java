package dev.quark.quarkspacktweaks.mixin.champions;

import dev.quark.quarkspacktweaks.Config;
import dev.quark.quarkspacktweaks.compat.HostileCheck;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Champions-Unofficial 21.1.1.7 rolls a tier for any Mob on spawn; skip non-hostile mobs. Eggs and commands are untouched. */
@Mixin(targets = "top.theillusivec4.champions.common.champion.ChampionSpawnHandler", remap = false)
public abstract class ChampionSpawnHandlerMixin {
    @Inject(method = "trySpawn(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/server/level/ServerLevel;)V", at = @At("HEAD"), cancellable = true)
    private static void qpt$hostileOnly(LivingEntity entity, ServerLevel level, CallbackInfo ci) {
        if (Config.get(Config.CHAMPIONS_HOSTILE_ONLY) && !HostileCheck.isHostile(entity)) ci.cancel();
    }
}
