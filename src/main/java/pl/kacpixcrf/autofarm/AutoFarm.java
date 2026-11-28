package pl.kacpixcrf.autofarm;

import net.fabricmc.api.ModInitializer;
import net.minecraft.resources.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import pl.kacpixcrf.autofarm.constants.AutoFarmConstants;

public class AutoFarm implements ModInitializer {
    public static final Logger LOGGER = LoggerFactory.getLogger(AutoFarmConstants.MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("AutoFarm initialized.");
    }

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(AutoFarmConstants.MOD_ID, path);
    }
}
