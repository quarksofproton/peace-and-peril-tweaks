# Peace & Peril Tweaks

Small NeoForge 1.21.1 mod for the Peace & Peril modpack: mixin fixes for other mods and a client tweak. Each fix applies only when its target mod is loaded and can be switched off in `config/peace_and_peril_tweaks-common.toml` (client tweak: `peace_and_peril_tweaks-client.toml`).

Build: `JAVA_HOME=<JDK 21> ./gradlew build`. The target mod jars are compile-only and are expected in `libs/` (copied from the modpack, not committed).
