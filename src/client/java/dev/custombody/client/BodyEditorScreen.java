package dev.custombody.client;

import java.util.Locale;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import java.util.function.Supplier;

import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

/**
 * Compact editor for the local player model. Values are saved to the client config.
 */
public final class BodyEditorScreen extends Screen {
    private final Screen parent;

    public BodyEditorScreen(Screen parent) {
        super(Component.translatable("screen.custom_player_body.title"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        int left = this.width / 2 - 155;
        int right = this.width / 2 + 5;
        int firstY = 38;
        int rowGap = 25;

        addControl("Overall", () -> BodyConfig.overallScale, v -> BodyConfig.overallScale = v, 0.0f, 2.0f, left, firstY);
        addControl("Width", () -> BodyConfig.width, v -> BodyConfig.width = v, 0.0f, 2.0f, left, firstY + rowGap);
        addControl("Left side", () -> BodyConfig.leftScale, v -> BodyConfig.leftScale = v, 0.0f, 2.0f, left, firstY + rowGap * 2);
        addControl("Height offset", () -> BodyConfig.verticalOffset, v -> BodyConfig.verticalOffset = v, -2.0f, 2.0f, left, firstY + rowGap * 3);

        addControl("Depth", () -> BodyConfig.depth, v -> BodyConfig.depth = v, 0.0f, 2.0f, right, firstY);
        addControl("Spacing", () -> BodyConfig.separation, v -> BodyConfig.separation = v, 0.0f, 2.0f, right, firstY + rowGap);
        addControl("Right side", () -> BodyConfig.rightScale, v -> BodyConfig.rightScale = v, 0.0f, 2.0f, right, firstY + rowGap * 2);

        addToggle("Enabled", () -> BodyConfig.enabled, v -> BodyConfig.enabled = v, left, 145);
        addToggle("Show with armor", () -> BodyConfig.showWithArmor, v -> BodyConfig.showWithArmor = v, right, 145);
        addToggle("Third-person display", () -> BodyConfig.thirdPerson, v -> BodyConfig.thirdPerson = v, left, 169);

        int presetY = this.height - 52;
        addRenderableWidget(Button.builder(Component.literal("Natural"), b -> applyPreset(BodyConfig::applyNaturalPreset))
                .bounds(this.width / 2 - 150, presetY, 96, 20).build());
        addRenderableWidget(Button.builder(Component.literal("Full"), b -> applyPreset(BodyConfig::applyFullPreset))
                .bounds(this.width / 2 - 48, presetY, 96, 20).build());
        addRenderableWidget(Button.builder(Component.literal("Reset"), b -> applyPreset(BodyConfig::resetDefaults))
                .bounds(this.width / 2 + 54, presetY, 96, 20).build());

        addRenderableWidget(Button.builder(Component.translatable("gui.done"), b -> onClose())
                .bounds(this.width / 2 - 55, this.height - 26, 110, 20).build());
    }

    private void addControl(String label, Supplier<Float> getter, Consumer<Float> setter,
                            float min, float max, int x, int y) {
        Button valueButton = addRenderableWidget(Button.builder(valueText(label, getter.get()), b -> { })
                .bounds(x + 25, y, 100, 20).build());

        addRenderableWidget(Button.builder(Component.literal("-"), b -> {
            setter.accept(clamp(getter.get() - 0.1f, min, max));
            BodyConfig.save();
            valueButton.setMessage(valueText(label, getter.get()));
        }).bounds(x, y, 22, 20).build());

        addRenderableWidget(Button.builder(Component.literal("+"), b -> {
            setter.accept(clamp(getter.get() + 0.1f, min, max));
            BodyConfig.save();
            valueButton.setMessage(valueText(label, getter.get()));
        }).bounds(x + 128, y, 22, 20).build());
    }

    private void addToggle(String label, BooleanSupplier getter, Consumer<Boolean> setter, int x, int y) {
        Button toggle = addRenderableWidget(Button.builder(toggleText(label, getter.getAsBoolean()), b -> {
            setter.accept(!getter.getAsBoolean());
            b.setMessage(toggleText(label, getter.getAsBoolean()));
            BodyConfig.save();
        }).bounds(x, y, 150, 20).build());
    }

    private void applyPreset(Runnable preset) {
        preset.run();
        BodyConfig.save();
        this.minecraft.gui.setScreen(new BodyEditorScreen(this.parent));
    }

    private static Component valueText(String label, float value) {
        return Component.literal(label + ": " + String.format(Locale.ROOT, "%.2f", value));
    }

    private static Component toggleText(String label, boolean value) {
        return Component.literal(label + ": " + (value ? "ON" : "OFF"));
    }

    private static float clamp(float value, float min, float max) {
        return Math.max(min, Math.min(max, value));
    }

    @Override
    public void onClose() {
        BodyConfig.save();
        this.minecraft.gui.setScreen(this.parent);
    }
}
