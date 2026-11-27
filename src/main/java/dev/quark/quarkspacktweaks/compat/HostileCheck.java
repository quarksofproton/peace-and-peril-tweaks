package dev.quark.quarkspacktweaks.compat;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.monster.Enemy;

public final class HostileCheck {
    private HostileCheck() {}

    /** Monster category or the Enemy interface: catches slimes, ghasts, phantoms, hoglins, shulkers and modded hostiles in either form. */
    public static boolean isHostile(LivingEntity entity) {
        return entity.getType().getCategory() == MobCategory.MONSTER || entity instanceof Enemy;
    }
}
