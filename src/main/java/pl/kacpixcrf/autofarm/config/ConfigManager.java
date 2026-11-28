package pl.kacpixcrf.autofarm.config;

public final class ConfigManager {
    public static boolean isEnabled = true;
    public static boolean replantTrees = false;
    public static boolean replantSaplings = false;

    private ConfigManager() {}

    public static void load() {
        ConfigSerializer.load();
    }

    public static void save() {
        ConfigSerializer.save();
    }
}
