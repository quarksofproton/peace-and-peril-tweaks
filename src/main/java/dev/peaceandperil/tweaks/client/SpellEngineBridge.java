package dev.peaceandperil.tweaks.client;

import dev.peaceandperil.tweaks.PeaceAndPerilTweaks;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.util.List;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.Entity;
import net.neoforged.fml.ModList;

/** Reaches Spell Engine's internal cast state by name, so an API change turns the outline off instead of crashing. */
final class SpellEngineBridge {
    private static Class<?> casterClient;
    private static MethodHandle isCasting;
    private static MethodHandle targets;
    private static volatile boolean ok;

    private SpellEngineBridge() {}

    static void init() {
        if (!ModList.get().isLoaded("spell_engine")) return;
        try {
            casterClient = Class.forName("net.spell_engine.internals.casting.SpellCaster$Client");
            MethodHandles.Lookup lookup = MethodHandles.publicLookup();
            isCasting = lookup.findVirtual(casterClient, "isCastingSpell", MethodType.methodType(boolean.class));
            targets = lookup.findVirtual(casterClient, "getCurrentTargets", MethodType.methodType(List.class));
            ok = true;
        } catch (ReflectiveOperationException | LinkageError e) {
            PeaceAndPerilTweaks.LOGGER.warn("Spell Engine API not found; spell-cast outline disabled", e);
        }
    }

    static boolean isCasting(LocalPlayer player) {
        if (!ok || !casterClient.isInstance(player)) return false;
        try {
            return (boolean) isCasting.invoke(player);
        } catch (Throwable t) {
            disable(t);
            return false;
        }
    }

    @SuppressWarnings("unchecked")
    static List<Entity> targets(LocalPlayer player) {
        if (!ok) return List.of();
        try {
            List<Entity> list = (List<Entity>) targets.invoke(player);
            return list != null ? list : List.of();
        } catch (Throwable t) {
            disable(t);
            return List.of();
        }
    }

    private static void disable(Throwable t) {
        ok = false;
        PeaceAndPerilTweaks.LOGGER.warn("Spell-cast outline disabled after a Spell Engine error", t);
    }
}
