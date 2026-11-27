package dev.quark.quarkspacktweaks.mixin.dynamictrees;

import com.dtteam.dynamictrees.api.season.ClimateZoneType;
import com.dtteam.dynamictrees.systems.season.SeasonContext;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import dev.quark.quarkspacktweaks.Config;
import org.spongepowered.asm.mixin.Mixin;

/**
 * Dynamic Trees 1.7.2 caches season factors in plain HashMaps that C2ME worldgen threads fill at the same time,
 * which threw ConcurrentModificationException during feature placement. One lock per SeasonContext; the work inside
 * is pure math and config reads.
 */
@Mixin(value = SeasonContext.class, remap = false)
public abstract class SeasonContextMixin {
    @WrapMethod(method = "getGrowthFactor(FLcom/dtteam/dynamictrees/api/season/ClimateZoneType;)F")
    private float qpt$syncGrowth(float offset, ClimateZoneType climate, Operation<Float> original) {
        if (!Config.get(Config.DYNAMICTREES_SEASON_FIX)) return original.call(offset, climate);
        synchronized (this) { return original.call(offset, climate); }
    }

    @WrapMethod(method = "getSeedDropFactor(FLcom/dtteam/dynamictrees/api/season/ClimateZoneType;)F")
    private float qpt$syncSeed(float offset, ClimateZoneType climate, Operation<Float> original) {
        if (!Config.get(Config.DYNAMICTREES_SEASON_FIX)) return original.call(offset, climate);
        synchronized (this) { return original.call(offset, climate); }
    }

    @WrapMethod(method = "getFruitProductionFactor(FLcom/dtteam/dynamictrees/api/season/ClimateZoneType;)F")
    private float qpt$syncFruit(float offset, ClimateZoneType climate, Operation<Float> original) {
        if (!Config.get(Config.DYNAMICTREES_SEASON_FIX)) return original.call(offset, climate);
        synchronized (this) { return original.call(offset, climate); }
    }

    @WrapMethod(method = "clearCache()V")
    private void qpt$syncClear(Operation<Void> original) {
        synchronized (this) { original.call(); }
    }
}
