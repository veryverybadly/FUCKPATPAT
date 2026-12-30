package ru.veryverybadly.fuckpatpat;

import net.fabricmc.loader.api.FabricLoader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

public final class VolumeConfig {
    private static final Logger LOGGER = LoggerFactory.getLogger("FUCKPATPAT");
    private static final Path FILE = FabricLoader.getInstance()
            .getConfigDir()
            .resolve("fuckpatpat.properties");

    private static float volume = 1.0F;

    private VolumeConfig() {
    }

    public static float get() {
        return volume;
    }

    public static void set(float value) {
        float next = clamp(value);
        if (Float.compare(volume, next) == 0) {
            return;
        }

        volume = next;
        save();
    }

    public static void load() {
        if (!Files.exists(FILE)) {
            return;
        }

        Properties properties = new Properties();

        try (Reader reader = Files.newBufferedReader(FILE, StandardCharsets.UTF_8)) {
            properties.load(reader);
            volume = clamp(Float.parseFloat(properties.getProperty("volume", "1.0")));
        } catch (IOException | NumberFormatException exception) {
            LOGGER.warn("Could not load PatPat volume setting", exception);
        }
    }

    private static void save() {
        Properties properties = new Properties();
        properties.setProperty("volume", Float.toString(volume));

        try {
            Files.createDirectories(FILE.getParent());
            try (Writer writer = Files.newBufferedWriter(FILE, StandardCharsets.UTF_8)) {
                properties.store(writer, "FUCKPATPAT settings");
            }
        } catch (IOException exception) {
            LOGGER.warn("Could not save PatPat volume setting", exception);
        }
    }

    private static float clamp(float value) {
        if (!Float.isFinite(value)) {
            return 1.0F;
        }
        return Math.max(0.0F, Math.min(1.0F, value));
    }
}
