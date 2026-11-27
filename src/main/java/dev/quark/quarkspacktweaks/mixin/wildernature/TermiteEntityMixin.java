package dev.quark.quarkspacktweaks.mixin.wildernature;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.level.Level;
import net.satisfy.wildernature.core.entity.TermiteEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

/** WilderNature 1.1.4 never saves a termite's home mound, so after a reload every termite is unlinked and the mound spawns more. */
@Mixin(TermiteEntity.class)
public abstract class TermiteEntityMixin extends Animal {
    @Shadow private BlockPos homePos;

    protected TermiteEntityMixin(EntityType<? extends Animal> type, Level level) {
        super(type, level);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        if (this.homePos != null) tag.putLong("QPTHome", this.homePos.asLong());
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.contains("QPTHome", Tag.TAG_LONG)) this.homePos = BlockPos.of(tag.getLong("QPTHome"));
    }
}
