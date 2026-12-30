# FUCKPATPAT

A small client-side Fabric add-on for Minecraft 26.3.

Adds a separate **PatPat volume** slider to Options → Music & Sounds. It scales PatPat playback without changing Minecraft's master volume or other sound categories. The value is stored in `config/fuckpatpat.properties`.

## Requirements

- Minecraft 26.3
- Fabric Loader 0.20.1 or newer
- Fabric API for 26.3
- PatPat 1.3.2+26.3+fabric

Install the built `fuckpatpat-*.jar` alongside PatPat in the client's `mods` folder.

## Build

GitHub Actions builds the mod on every push and uploads the remapped JAR as an Actions artifact.
