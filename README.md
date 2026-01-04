# No Advancements

A Minecraft Forge mod for 1.20.1 that disables the advancement system for improved performance.

## Features

- **Disable Trigger Checks** (`disableTriggers`): Blocks `SimpleCriterionTrigger.trigger()` calls, providing approximately 9% CPU savings by eliminating constant advancement criterion checking.

- **Prevent Advancement Loading** (`preventLoading`): Prevents advancements from loading entirely, saving memory and startup time. Supports namespace-based exceptions via `allowedNamespaces` config.

- **Hide Advancement GUI** (`hideGui`): Prevents the advancement screen from opening.

## Configuration

Configuration is stored in `config/noadvancements.toml`:

```toml
# Disable all advancement trigger checks (~9% CPU savings)
disableTriggers = true

# Prevent advancements from loading at all (memory + startup savings)
preventLoading = false

# Hide the advancement GUI screen
hideGui = false

# Mod namespaces whose advancements should still load when preventLoading=true
# Example: ["minecraft", "mymod"]
allowedNamespaces = []
```

## Requirements

- Minecraft 1.20.1
- Forge 47.x

## Building

```bash
./gradlew build
```

The built JAR will be in `build/libs/`.

## License

MIT License
