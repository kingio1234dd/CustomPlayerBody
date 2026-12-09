package dev.custombody.client;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;
import net.fabricmc.loader.api.FabricLoader;

/** Persistent, bounded settings for the player-body customization model. */
public final class BodyConfig {
    private static final Path FILE = FabricLoader.getInstance().getConfigDir()
            .resolve("custom-player-body.properties");

    public static float overallScale = 1.0f;
    public static float width = 1.0f;
    public static float depth = 1.0f;
    public static float separation = 1.0f;
    public static float verticalOffset = 0.0f;
    public static float leftScale = 1.0f;
    public static float rightScale = 1.0f;
    public static boolean enabled = true;
    public static boolean showWithArmor = true;
    public static boolean thirdPerson = true;

    private BodyConfig() {}

    public static void resetDefaults() {
        overallScale = 1.0f;
        width = 1.0f;
        depth = 1.0f;
        separation = 1.0f;
        verticalOffset = 0.0f;
        leftScale = 1.0f;
        rightScale = 1.0f;
        enabled = true;
        showWithArmor = true;
        thirdPerson = true;
    }

    public static void applyNaturalPreset() {
        overallScale = 0.90f;
        width = 0.95f;
        depth = 0.90f;
        separation = 0.95f;
        verticalOffset = 0.0f;
        leftScale = 1.0f;
        rightScale = 1.0f;
        enabled = true;
    }

    public static void applyFullPreset() {
        overallScale = 1.10f;
        width = 1.15f;
        depth = 1.15f;
        separation = 1.05f;
        verticalOffset = 0.0f;
        leftScale = 1.0f;
        rightScale = 1.0f;
        enabled = true;
    }

    public static void load() {
        Properties p = new Properties();
        if (Files.isRegularFile(FILE)) {
            try (InputStream in = Files.newInputStream(FILE)) {
                p.load(in);
            } catch (IOException e) {
                System.err.println("[Custom Player Body] Config read failed: " + e.getMessage());
            }
        }
        overallScale = read(p, "overallScale", 1.0f, 0.0f, 2.0f);
        width = read(p, "width", 1.0f, 0.0f, 2.0f);
        depth = read(p, "depth", 1.0f, 0.0f, 2.0f);
        separation = read(p, "separation", 1.0f, 0.0f, 2.0f);
        verticalOffset = read(p, "verticalOffset", 0.0f, -2.0f, 2.0f);
        leftScale = read(p, "leftScale", 1.0f, 0.0f, 2.0f);
        rightScale = read(p, "rightScale", 1.0f, 0.0f, 2.0f);
        enabled = Boolean.parseBoolean(p.getProperty("enabled", "true"));
        showWithArmor = Boolean.parseBoolean(p.getProperty("showWithArmor", "true"));
        thirdPerson = Boolean.parseBoolean(p.getProperty("thirdPerson", "true"));
        save();
    }

    public static void save() {
        Properties p = new Properties();
        p.setProperty("overallScale", Float.toString(overallScale));
        p.setProperty("width", Float.toString(width));
        p.setProperty("depth", Float.toString(depth));
        p.setProperty("separation", Float.toString(separation));
        p.setProperty("verticalOffset", Float.toString(verticalOffset));
        p.setProperty("leftScale", Float.toString(leftScale));
        p.setProperty("rightScale", Float.toString(rightScale));
        p.setProperty("enabled", Boolean.toString(enabled));
        p.setProperty("showWithArmor", Boolean.toString(showWithArmor));
        p.setProperty("thirdPerson", Boolean.toString(thirdPerson));
        try {
            Files.createDirectories(FILE.getParent());
            try (OutputStream out = Files.newOutputStream(FILE)) {
                p.store(out, "Custom Player Body settings");
            }
        } catch (IOException e) {
            System.err.println("[Custom Player Body] Config save failed: " + e.getMessage());
        }
    }

    private static float read(Properties p, String key, float fallback, float min, float max) {
        try {
            float value = Float.parseFloat(p.getProperty(key, Float.toString(fallback)));
            if (!Float.isFinite(value)) return fallback;
            return Math.max(min, Math.min(max, value));
        } catch (NumberFormatException ignored) {
            return fallback;
        }
    }
}
