package dev.quark.quarkspacktweaks.mixin.client;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import dev.quark.quarkspacktweaks.client.CastGlow;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Minecraft.class)
public abstract class MinecraftGlowMixin {
    @ModifyReturnValue(method = "shouldEntityAppearGlowing(Lnet/minecraft/world/entity/Entity;)Z", at = @At("RETURN"))
    private boolean qpt$castGlow(boolean original, Entity entity) {
        return original || CastGlow.shouldGlow(entity);
    }
}
