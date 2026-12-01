package dev.peaceandperil.tweaks.compat;

import dev.peaceandperil.tweaks.Config;
import dev.peaceandperil.tweaks.PeaceAndPerilTweaks;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.event.entity.EntityJoinLevelEvent;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

/**
 * Strips champion status from non-hostile mobs made champions before the spawn fix existed. Runs at HIGH priority on
 * entity join, before Champions' own listener and before client tracking starts.
 */
public final class ChampionsCleanup {
    private static final ResourceLocation DATA_ID = ResourceLocation.fromNamespaceAndPath("champions", "champion_data");
    private static final AtomicInteger CLEANED = new AtomicInteger();
    private static AttachmentType<?> dataType;
    private static boolean lookedUp;

    private ChampionsCleanup() {}

    @SuppressWarnings({"unchecked", "rawtypes"})
    public static void onJoin(EntityJoinLevelEvent event) {
        if (event.getLevel().isClientSide() || !(event.getEntity() instanceof LivingEntity entity)) return;
        if (!Config.get(Config.CHAMPIONS_CLEAN_EXISTING) || HostileCheck.isHostile(entity)) return;
        if (!lookedUp) { dataType = NeoForgeRegistries.ATTACHMENT_TYPES.get(DATA_ID); lookedUp = true; }

        boolean changed = false;
        if (dataType != null && entity.hasData((AttachmentType) dataType)) {
            entity.removeData((AttachmentType) dataType);
            changed = true;
        }
        for (Holder<Attribute> attribute : BuiltInRegistries.ATTRIBUTE.holders().toList()) {
            AttributeInstance instance = entity.getAttributes().getInstance(attribute);
            if (instance == null) continue;
            for (AttributeModifier modifier : List.copyOf(instance.getModifiers())) {
                if ("champions".equals(modifier.id().getNamespace())) {
                    instance.removeModifier(modifier.id());
                    changed = true;
                }
            }
        }
        if (!changed) return;
        if (entity.getHealth() > entity.getMaxHealth()) entity.setHealth(entity.getMaxHealth());
        int n = CLEANED.incrementAndGet();
        if (n <= 20 || n % 100 == 0) {
            PeaceAndPerilTweaks.LOGGER.info("Removed champion status from non-hostile {} at {} ({} so far)",
                    BuiltInRegistries.ENTITY_TYPE.getKey(entity.getType()), entity.blockPosition().toShortString(), n);
        }
    }
}
