package dev.quark.quarkspacktweaks.mixin.wildernature;

import dev.quark.quarkspacktweaks.Config;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.satisfy.wildernature.core.block.TermiteBlock;
import net.satisfy.wildernature.core.entity.TermiteEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** The mound's cap of 2 only counted termites linked to it inside a 6-block box; count every termite within 24 blocks instead. */
@Mixin(TermiteBlock.class)
public abstract class TermiteBlockMixin {
    @Unique private static final double QPT_RADIUS = 24.0D;

    @Inject(method = "activeCount(Lnet/minecraft/world/level/Level;Lnet/minecraft/core/BlockPos;)I", at = @At("HEAD"), cancellable = true)
    private void qpt$countAllNearby(Level level, BlockPos pos, CallbackInfoReturnable<Integer> cir) {
        if (level.isClientSide || !Config.get(Config.WILDERNATURE_TERMITE_CAP)) return;
        cir.setReturnValue(level.getEntitiesOfClass(TermiteEntity.class, new AABB(pos).inflate(QPT_RADIUS), TermiteEntity::isAlive).size());
    }
}
