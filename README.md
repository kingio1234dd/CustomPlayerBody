# Custom Player Body

A client-side Minecraft Fabric mod for adjustable, non-explicit player-body customization.

**Status:** development scaffold. This repository is not yet a tested, working Minecraft 26.3 release. The player renderer integration must pass CI and be tested in-game before a release JAR is advertised.

## Target
- Minecraft Java 26.3
- Java 25
- Fabric Loader 0.20.1
- Fabric API 0.169.0+26.3
- Fabric Loom 1.19-SNAPSHOT

## Build
Install JDK 25, clone this repository, then run `gradle build`. The output JAR is placed in `build/libs/`.

See [ROADMAP.md](ROADMAP.md) for the customization GUI, presets, and compatibility work planned next. Prototype settings are stored in `config/custom-player-body.properties`; the default toggle key is K.

## License
MIT. See [LICENSE](LICENSE).
