package ru.veryverybadly.fuckpatpat;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.fabricmc.fabric.api.client.screen.v1.Screens;
import net.minecraft.client.gui.components.AbstractSliderButton;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.options.SoundOptionsScreen;
import net.minecraft.network.chat.Component;

import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;

public final class FuckPatPatClient implements ClientModInitializer {
    private static final Map<Screen, VolumeSlider> SLIDERS = new WeakHashMap<>();
    private static final Set<Screen> RENDER_HOOKS = Collections.newSetFromMap(new WeakHashMap<>());

    @Override
    public void onInitializeClient() {
        VolumeConfig.load();

        ScreenEvents.AFTER_INIT.register((client, screen, scaledWidth, scaledHeight) -> {
            if (!(screen instanceof SoundOptionsScreen)) {
                return;
            }

            VolumeSlider slider = new VolumeSlider(
                    (scaledWidth - 220) / 2,
                    Math.max(48, scaledHeight - 68),
                    220,
                    VolumeConfig.get()
            );

            Screens.getWidgets(screen).add(0, slider);
            SLIDERS.put(screen, slider);

            if (RENDER_HOOKS.add(screen)) {
                ScreenEvents.afterExtract(screen).register((currentScreen, graphics, mouseX, mouseY, tickProgress) -> {
                    VolumeSlider currentSlider = SLIDERS.get(currentScreen);
                    if (currentSlider != null) {
                        currentSlider.extractWidgetRenderState(graphics, mouseX, mouseY, tickProgress);
                    }
                });
            }
        });
    }

    private static final class VolumeSlider extends AbstractSliderButton {
        private VolumeSlider(int x, int y, int width, float initialValue) {
            super(x, y, width, 20, Component.empty(), initialValue);
            updateMessage();
        }

        @Override
        protected void updateMessage() {
            setMessage(Component.translatable(
                    "options.fuckpatpat.volume",
                    Math.round(value * 100.0)
            ));
        }

        @Override
        protected void applyValue() {
            VolumeConfig.set((float) value);
        }
    }
}
