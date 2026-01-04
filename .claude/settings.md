# No Advancements - Project Context

## Overview
A Minecraft Forge 1.20.1 mod that disables the advancement system for performance optimization.

## Architecture

### Mixins
All functionality is implemented via Mixin bytecode injection:

- **DisableTriggersMixin**: Injects into `SimpleCriterionTrigger.trigger()` to block advancement criterion checks
- **PreventLoadingMixin**: Injects into `ServerAdvancementManager.apply()` to filter/clear advancement loading
- **DisablePlayerAdvancementsMixin**: Injects into `PlayerAdvancements` to skip save/load/sync operations
- **HideAdvancementScreenMixin**: Client-side mixin to prevent advancement screen from opening

### Configuration
Uses Forge's config system with a COMMON config type stored in `noadvancements.toml`.

Key options:
- `disableTriggers` - Blocks trigger checks (CPU savings)
- `preventLoading` - Prevents advancement loading (memory savings)
- `hideGui` - Hides advancement screen
- `allowedNamespaces` - Whitelist for mods when preventLoading=true

## Known Issues

### Patchouli Compatibility
When `disableTriggers=true`, Patchouli guidebooks may fail to load content. This appears to be because Patchouli's book loading is triggered by receiving advancement packets, and blocking triggers somehow interferes with this mechanism.

Workaround: Use `preventLoading=true` with Patchouli's own `disableAdvancementLocking` config option, or use `disableTriggers=false`.

## Build Commands
```bash
./gradlew build          # Build the mod
./gradlew clean build    # Clean and rebuild
```

Output: `build/libs/noadvancements-1.0.0.jar`

## Testing
Test in a modpack with various mods that interact with advancements. Key mods to test with:
- Patchouli (guidebooks)
- Minecolonies (has many advancements)
- Any mod that gates content behind advancements
