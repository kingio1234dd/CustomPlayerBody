# Custom Player Body

A client-side Fabric mod for adjustable, non-explicit player torso shaping in Minecraft Java 26.3.

## Features

- In-game body editor, opened with **O** by default (rebind it under Options → Controls).
- Adjustable overall scale, width, depth, spacing, vertical offset, and independent left/right scale.
- Natural and Full presets, plus Reset.
- Enable/disable display, show-with-armor option, and third-person display toggle.
- Settings are saved in `config/custom-player-body.properties`.

The model changes are visual only. They do not change the player's server-side hitbox, collision, or gameplay attributes.

## Requirements

- Minecraft Java Edition **26.3**
- Java **25**
- Fabric Loader **0.20.1** or newer compatible with 26.3
- Fabric API **0.169.0+26.3**

## Install the build

1. Open the [latest successful Build workflow](https://github.com/kingio1234dd/CustomPlayerBody/actions/runs/48264018215).
2. In **Artifacts**, download **custom-player-body** and extract the ZIP.
3. Put `custom-player-body-0.1.0.jar` in your Minecraft `mods` folder. Do not use the `-sources.jar` file if one is included.
4. Launch Minecraft 26.3 with Fabric Loader and Fabric API installed.
5. Press **O** in-game to open the editor. The key can be changed in Controls.

## Build from source

Use JDK 25 and Gradle 9.9.3 or newer compatible with the project's Loom version:

```bash
gradle build --no-daemon
```

The distributable JAR is written to `build/libs/`.

## Verification status

GitHub Actions has successfully compiled and packaged the current source for Minecraft 26.3. The mod has not been launched inside a live Minecraft client in this environment, so first in-game verification and compatibility checks across third-party skins, armor, and other player-renderer mods remain outstanding.

## License

MIT. See [LICENSE](LICENSE).
