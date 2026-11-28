package pl.kacpixcrf.autofarm.gui;

import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.metadata.ModMetadata;
import net.fabricmc.loader.api.metadata.Person;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.CycleButton;
import net.minecraft.client.gui.components.StringWidget;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import pl.kacpixcrf.autofarm.config.ConfigManager;

import java.util.stream.Collectors;

public class AutoFarmConfigScreen extends Screen {
    private static final int HEADER_Y = 20;
    private static final int LIST_TOP = 50;
    private static final int BUTTON_WIDTH = 200;
    private static final int BUTTON_HEIGHT = 20;
    private static final int BUTTON_SPACING = 25;
    private static final int BOTTOM_MARGIN = 30;

    private final Screen parent;
    private boolean currentEnabled;
    private boolean currentTrees;
    private boolean currentSaplings;
    private String headerText = "AutoFarm by kacpixcrf";

    public AutoFarmConfigScreen(Screen parent) {
        super(Component.literal("AutoFarm Configuration"));
        this.parent = parent;
        this.currentEnabled = ConfigManager.isEnabled;
        this.currentTrees = ConfigManager.replantTrees;
        this.currentSaplings = ConfigManager.replantSaplings;

        FabricLoader.getInstance().getModContainer("autofarm").ifPresent(mod -> {
            ModMetadata meta = mod.getMetadata();
            String authors = meta.getAuthors().stream()
                    .map(Person::getName)
                    .collect(Collectors.joining(", "));
            this.headerText = meta.getName() + " by " + (authors.isEmpty() ? "Unknown" : authors);
        });
    }

    @Override
    protected void init() {
        int centerX = this.width / 2;

        StringWidget headerWidget = new StringWidget(Component.literal(this.headerText), this.font);
        headerWidget.setPosition(centerX - headerWidget.getWidth() / 2, HEADER_Y);
        this.addRenderableWidget(headerWidget);

        this.addRenderableWidget(CycleButton.onOffBuilder(currentEnabled)
                .create(centerX - BUTTON_WIDTH / 2, LIST_TOP, BUTTON_WIDTH, BUTTON_HEIGHT,
                        Component.literal("AutoFarm"), (button, value) -> {
                            currentEnabled = value;
                            ConfigManager.isEnabled = currentEnabled;
                        }));

        this.addRenderableWidget(CycleButton.onOffBuilder(currentTrees)
                .create(centerX - BUTTON_WIDTH / 2, LIST_TOP + BUTTON_SPACING, BUTTON_WIDTH, BUTTON_HEIGHT,
                        Component.literal("Replant Trees"), (button, value) -> {
                            currentTrees = value;
                            ConfigManager.replantTrees = currentTrees;
                        }));

        this.addRenderableWidget(CycleButton.onOffBuilder(currentSaplings)
                .create(centerX - BUTTON_WIDTH / 2, LIST_TOP + BUTTON_SPACING * 2, BUTTON_WIDTH, BUTTON_HEIGHT,
                        Component.literal("Replant Saplings"), (button, value) -> {
                            currentSaplings = value;
                            ConfigManager.replantSaplings = currentSaplings;
                        }));

        this.addRenderableWidget(Button.builder(Component.translatable("gui.done"), button -> this.onClose())
                .bounds(centerX - BUTTON_WIDTH / 2, this.height - BOTTOM_MARGIN, BUTTON_WIDTH, BUTTON_HEIGHT).build());
    }

    @Override
    public void onClose() {
        ConfigManager.isEnabled = currentEnabled;
        ConfigManager.replantTrees = currentTrees;
        ConfigManager.replantSaplings = currentSaplings;
        ConfigManager.save();
        if (this.minecraft != null) {
            this.minecraft.setScreenAndShow(this.parent);
        }
    }
}
