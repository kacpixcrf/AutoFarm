package pl.kacpixcrf.autofarm.config;

import net.fabricmc.loader.api.FabricLoader;
import pl.kacpixcrf.autofarm.AutoFarm;
import pl.kacpixcrf.autofarm.constants.ConfigConstants;
import pl.kacpixcrf.autofarm.constants.ConfigKeys;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public final class ConfigSerializer {
    private static final Path CONFIG_DIR = FabricLoader.getInstance().getConfigDir().resolve(ConfigConstants.CONFIG_DIR_NAME);
    private static final Path CONFIG_FILE = CONFIG_DIR.resolve(ConfigConstants.CONFIG_FILE_NAME);

    private ConfigSerializer() {}

    public static void load() {
        ensureDirectory();
        if (!Files.exists(CONFIG_FILE)) {
            save();
            return;
        }
        try {
            List<String> lines = Files.readAllLines(CONFIG_FILE);
            for (String line : lines) {
                line = line.trim();
                if (line.isEmpty() || line.startsWith("#")) continue;
                String[] parts = line.split(":", 2);
                if (parts.length < 2) continue;
                applyValue(parts[0].trim(), parts[1].trim());
            }
        } catch (IOException e) {
            AutoFarm.LOGGER.error("Failed to load AutoFarm config", e);
        }
    }

    public static void save() {
        ensureDirectory();
        try {
            String content = ConfigKeys.ENABLED + ": " + ConfigManager.isEnabled + "\n"
                    + ConfigKeys.REPLANT_TREES + ": " + ConfigManager.replantTrees + "\n"
                    + ConfigKeys.REPLANT_SAPLINGS + ": " + ConfigManager.replantSaplings + "\n";
            Files.writeString(CONFIG_FILE, content);
        } catch (IOException e) {
            AutoFarm.LOGGER.error("Failed to save AutoFarm config", e);
        }
    }

    private static void applyValue(String key, String value) {
        switch (key) {
            case ConfigKeys.ENABLED -> ConfigManager.isEnabled = Boolean.parseBoolean(value);
            case ConfigKeys.REPLANT_TREES -> ConfigManager.replantTrees = Boolean.parseBoolean(value);
            case ConfigKeys.REPLANT_SAPLINGS -> ConfigManager.replantSaplings = Boolean.parseBoolean(value);
        }
    }

    private static void ensureDirectory() {
        if (!Files.exists(CONFIG_DIR)) {
            try {
                Files.createDirectories(CONFIG_DIR);
            } catch (IOException e) {
                AutoFarm.LOGGER.error("Failed to create AutoFarm config directory", e);
            }
        }
    }
}
