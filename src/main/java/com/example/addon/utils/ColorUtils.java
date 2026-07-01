package com.example.addon.utils;

import meteordevelopment.meteorclient.utils.render.color.Color;

public final class ColorUtils {
    private ColorUtils() {}

    public static Color rainbow(int alpha) {
        double time = System.currentTimeMillis() / 1000.0;
        int r = (int) (Math.sin(time) * 127 + 128);
        int g = (int) (Math.sin(time + 2) * 127 + 128);
        int b = (int) (Math.sin(time + 4) * 127 + 128);
        return new Color(r, g, b, alpha);
    }

    public static int rainbowRed() {
        return (int) (Math.sin(System.currentTimeMillis() / 1000.0) * 127 + 128);
    }

    public static int rainbowGreen() {
        return (int) (Math.sin(System.currentTimeMillis() / 1000.0 + 2) * 127 + 128);
    }

    public static int rainbowBlue() {
        return (int) (Math.sin(System.currentTimeMillis() / 1000.0 + 4) * 127 + 128);
    }
}
