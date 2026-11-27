package dev.quark.quarkspacktweaks.mixin.client;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import dev.quark.quarkspacktweaks.client.CastGlow;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Entity.class)
public abstract class EntityTeamColorMixin {
    @ModifyReturnValue(method = "getTeamColor()I", at = @At("RETURN"))
    private int qpt$castGlowColor(int original) {
        Entity self = (Entity) (Object) this;
        if (!self.level().isClientSide()) return original;
        return CastGlow.colorFor(self, original);
    }
}
