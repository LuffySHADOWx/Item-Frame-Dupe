package com.example.addon.hud;

import com.example.addon.ItemFrameDupeAddon;
import com.example.addon.utils.ColorUtils;
import meteordevelopment.meteorclient.systems.hud.HudElement;
import meteordevelopment.meteorclient.systems.hud.HudElementInfo;
import meteordevelopment.meteorclient.systems.hud.HudRenderer;
import meteordevelopment.meteorclient.utils.render.color.Color;

import static meteordevelopment.meteorclient.MeteorClient.mc;

public class HudExample extends HudElement {
    public static final HudElementInfo<HudExample> INFO = new HudElementInfo<>(ItemFrameDupeAddon.HUD_GROUP, "Duper", "HUD element for duper.", HudExample::new);

    public HudExample() {
        super(INFO);
    }

    private Color rainbowColor = new Color(128, 128, 128, 100);

    @Override
    public void tick(HudRenderer renderer) {
        rainbowColor = ColorUtils.rainbow(100);
    }

    @Override
    public void render(HudRenderer renderer) {
        setSize(renderer.textWidth("AutoDuper", true), renderer.textHeight(true));

        renderer.quad(x, y, getWidth(), getHeight(), rainbowColor);

        renderer.text("Example element", x, y, Color.WHITE, true);
    }
}
