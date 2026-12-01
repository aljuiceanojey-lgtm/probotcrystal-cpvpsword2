package com.probot;

import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class TargetMenu extends Screen {
    public TargetMenu() {
        super(Component.literal("ProBot Targets"));
    }

    @Override
    protected void init() {
        int x = this.width / 2 - 100;
        int y = this.height / 2 - 50;

        this.addRenderableWidget(Button.builder(
                label("Nearest only", TargetSettings.nearestOnly),
                button -> {
                    TargetSettings.nearestOnly = !TargetSettings.nearestOnly;
                    button.setMessage(label("Nearest only", TargetSettings.nearestOnly));
                }
        ).bounds(x, y, 200, 20).build());

        this.addRenderableWidget(Button.builder(
                label("Players", TargetSettings.players),
                button -> {
                    TargetSettings.players = !TargetSettings.players;
                    button.setMessage(label("Players", TargetSettings.players));
                }
        ).bounds(x, y + 24, 200, 20).build());

        this.addRenderableWidget(Button.builder(
                label("Mobs", TargetSettings.mobs),
                button -> {
                    TargetSettings.mobs = !TargetSettings.mobs;
                    button.setMessage(label("Mobs", TargetSettings.mobs));
                }
        ).bounds(x, y + 48, 200, 20).build());

        this.addRenderableWidget(Button.builder(
                Component.literal("Done"),
                button -> this.onClose()
        ).bounds(x, y + 76, 200, 20).build());
    }

    private static Component label(String name, boolean enabled) {
        return Component.literal(name + ": " + (enabled ? "ON" : "OFF"));
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
