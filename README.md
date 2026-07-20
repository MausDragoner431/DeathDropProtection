# Death Item Protection

A lightweight PaperMC plugin that protects items dropped on player death from configurable damage causes (e.g. explosions, lava, fire, and the void).

## Features

- Protects dropped items after a player's death
- Configurable protection using Bukkit/Paper `DamageCause`
- Supports causes such as:
  - `ENTITY_EXPLOSION`
  - `BLOCK_EXPLOSION`
  - `LAVA`
  - `FIRE`
  - `FIRE_TICK`
  - `VOID`
  - `CONTACT`
- Lightweight and easy to use

## Installation

1. Download the plugin `.jar`
2. Place it into your server's `plugins/` folder
3. Start or restart the server

## Configuration

Example `config.yml`:

```yml
protect_against:
  - "ENTITY_EXPLOSION"
  - "BLOCK_EXPLOSION"
  - "LAVA"
  - "FIRE"
  - "FIRE_TICK"
  - "VOID"
  - "CONTACT"
```

Only the listed damage causes will be prevented from destroying dropped death items.

## Compatibility

- **PaperMC** 1.20+
- Bukkit-compatible APIs

## License

This project is licensed under the MIT License.
