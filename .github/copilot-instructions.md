Minecraft Version: 1.21.1
NeoForge Version: 21.1.268
Do not use net.minecraftforge.* imports.
Do not port code to 26.1.2 / Java 25 without being told to.
Mod ID: minerology
Base Package: com.theredinventor.minerology
Metadata lives in META-INF/neoforge.mods.toml
Generated resources belong in src/main/resources
Package & registry conventions: 
    Keep registries split across registry/ (DeferredRegister classes), 
    worldgen/dimensions in worldgen/, 
    datagen providers in datagen/, 
    entities in entity/, and 
    optional integrations isolated in compat/{jei,emi}
Compatibility rules: Use NeoForge c: shared tags for cross-mod materials (FTB Materials, Alltheores, Silent Gear) alongside minerology: tags; keep JEI/EMI plugins isolated and optional so dedicated servers are never affected.
Prefer small, scoped edits; do not alter build.gradle, gradle.properties, or run configs during feature/class work unless explicitly requested; leave TODOs with exact symbols instead of inventing APIs.
