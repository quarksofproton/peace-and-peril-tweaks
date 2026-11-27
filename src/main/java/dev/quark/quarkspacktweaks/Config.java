package dev.quark.quarkspacktweaks;

import net.neoforged.neoforge.common.ModConfigSpec;

public final class Config {
    public static final ModConfigSpec COMMON_SPEC;
    public static final ModConfigSpec CLIENT_SPEC;

    public static final ModConfigSpec.BooleanValue CHAMPIONS_HOSTILE_ONLY;
    public static final ModConfigSpec.BooleanValue CHAMPIONS_CLEAN_EXISTING;
    public static final ModConfigSpec.BooleanValue SMALLSHIPS_UNLOAD_FIX;
    public static final ModConfigSpec.BooleanValue DYNAMICTREES_SEASON_FIX;
    public static final ModConfigSpec.BooleanValue WILDERNATURE_TERMITE_CAP;

    public static final ModConfigSpec.BooleanValue SPELL_OUTLINE_ENABLED;
    public static final ModConfigSpec.IntValue SPELL_OUTLINE_RADIUS;
    public static final ModConfigSpec.ConfigValue<String> SPELL_OUTLINE_COLOR;

    static {
        ModConfigSpec.Builder c = new ModConfigSpec.Builder();
        c.push("champions");
        CHAMPIONS_HOSTILE_ONLY = c.comment("Only hostile mobs can become Champions (Champions-Unofficial 21.1.1.7 also picks passive mobs).")
                .define("hostileOnly", true);
        CHAMPIONS_CLEAN_EXISTING = c.comment("When a non-hostile mob that is already a champion loads, remove its champion data and stat modifiers.")
                .define("cleanExistingPassiveChampions", true);
        c.pop();
        c.push("smallships");
        SMALLSHIPS_UNLOAD_FIX = c.comment("Skip Small Ships' config handler on ModConfigEvent.Unloading (it throws at every server stop).")
                .define("configUnloadFix", true);
        c.pop();
        c.push("dynamictrees");
        DYNAMICTREES_SEASON_FIX = c.comment("Make the Dynamic Trees season cache thread-safe for multithreaded world generation (C2ME).")
                .define("seasonCacheFix", true);
        c.pop();
        c.push("wildernature");
        WILDERNATURE_TERMITE_CAP = c.comment("Make the termite mound population cap effective (WilderNature 1.1.4 counts too small an area).")
                .define("termiteCap", true);
        c.pop();
        COMMON_SPEC = c.build();

        ModConfigSpec.Builder k = new ModConfigSpec.Builder();
        k.push("spellOutline");
        SPELL_OUTLINE_ENABLED = k.comment("While you cast a Spell Engine spell, outline nearby hostile mobs so spell particles do not hide them.")
                .define("enabled", true);
        SPELL_OUTLINE_RADIUS = k.comment("Radius in blocks.").defineInRange("radius", 16, 4, 64);
        SPELL_OUTLINE_COLOR = k.comment("Outline colour as RRGGBB hex (default yellow; Spell Engine colours its own targets by spell school, fire is FF3300, and those are kept).")
                .define("color", "FFD700");
        k.pop();
        CLIENT_SPEC = k.build();
    }

    private Config() {}

    public static boolean get(ModConfigSpec.BooleanValue v) {
        try { return v.get(); } catch (IllegalStateException notLoaded) { return v.getDefault(); }
    }
}
