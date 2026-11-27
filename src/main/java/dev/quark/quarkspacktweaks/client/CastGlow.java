package dev.quark.quarkspacktweaks.client;

import dev.quark.quarkspacktweaks.Config;
import dev.quark.quarkspacktweaks.compat.HostileCheck;
import it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet;
import java.util.List;
import java.util.Set;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.boss.EnderDragonPart;
import net.neoforged.neoforge.client.event.ClientTickEvent;

/**
 * While the local player casts a Spell Engine spell, nearby hostile mobs get the vanilla outline in our colour, client
 * side only. Spell Engine's own targets keep its spell-school colour. The set is rebuilt once per client tick.
 */
public final class CastGlow {
    private static volatile Set<Entity> glow = Set.of();
    private static volatile Set<Entity> spellTargets = Set.of();
    private static int color = 0xFFD700;
    private static String colorSource = "";

    private CastGlow() {}

    public static void init() {
        SpellEngineBridge.init();
    }

    public static boolean shouldGlow(Entity entity) {
        Set<Entity> set = glow;
        return !set.isEmpty() && set.contains(entity);
    }

    public static int colorFor(Entity entity, int original) {
        Set<Entity> set = glow;
        if (set.isEmpty() || !set.contains(entity) || spellTargets.contains(entity)) return original;
        return color;
    }

    public static void onClientTick(ClientTickEvent.Post event) {
        Minecraft mc = Minecraft.getInstance();
        LocalPlayer player = mc.player;
        if (player == null || mc.level == null || !Config.get(Config.SPELL_OUTLINE_ENABLED) || !SpellEngineBridge.isCasting(player)) {
            if (!glow.isEmpty()) {
                glow = Set.of();
                spellTargets = Set.of();
            }
            return;
        }
        updateColor();
        int radius;
        try { radius = Config.SPELL_OUTLINE_RADIUS.get(); } catch (IllegalStateException e) { radius = 16; }
        double r2 = (double) radius * radius;
        List<Entity> found = mc.level.getEntities(player, player.getBoundingBox().inflate(radius),
                e -> e instanceof LivingEntity living && living.isAlive() && HostileCheck.isHostile(living)
                        && !e.isInvisibleTo(player) && e.distanceToSqr(player) <= r2);
        Set<Entity> next = new ReferenceOpenHashSet<>(found);
        Set<Entity> se = new ReferenceOpenHashSet<>();
        for (Entity target : SpellEngineBridge.targets(player)) {
            se.add(target instanceof EnderDragonPart part ? part.parentMob : target);
        }
        spellTargets = se;
        glow = next;
    }

    private static void updateColor() {
        String hex;
        try { hex = Config.SPELL_OUTLINE_COLOR.get(); } catch (IllegalStateException e) { return; }
        if (hex.equals(colorSource)) return;
        colorSource = hex;
        try {
            color = Integer.parseInt(hex.startsWith("#") ? hex.substring(1) : hex, 16) & 0xFFFFFF;
        } catch (NumberFormatException e) {
            color = 0xFFD700;
        }
    }
}
