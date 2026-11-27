package dev.quark.quarkspacktweaks.mixin;

import java.util.List;
import java.util.Map;
import java.util.Set;
import net.neoforged.fml.loading.LoadingModList;
import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;

/** Applies each mixin only when the mod it patches is present, so a missing or changed mod never stops the game. */
public final class TweaksMixinPlugin implements IMixinConfigPlugin {
    private static final Map<String, String> REQUIRED_MOD = Map.of(
            "champions.", "champions",
            "smallships.", "smallships",
            "dynamictrees.", "dynamictrees",
            "wildernature.", "wildernature",
            "spellengine.", "spell_engine");

    @Override public void onLoad(String mixinPackage) {}
    @Override public String getRefMapperConfig() { return null; }

    @Override
    public boolean shouldApplyMixin(String targetClassName, String mixinClassName) {
        String rel = mixinClassName.substring(mixinClassName.indexOf(".mixin.") + 7);
        for (Map.Entry<String, String> e : REQUIRED_MOD.entrySet()) {
            if (rel.startsWith(e.getKey())) {
                LoadingModList list = LoadingModList.get();
                return list != null && list.getModFileById(e.getValue()) != null;
            }
        }
        return true;
    }

    @Override public void acceptTargets(Set<String> myTargets, Set<String> otherTargets) {}
    @Override public List<String> getMixins() { return null; }
    @Override public void preApply(String t, ClassNode c, String m, IMixinInfo i) {}
    @Override public void postApply(String t, ClassNode c, String m, IMixinInfo i) {}
}
