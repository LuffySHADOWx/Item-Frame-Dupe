package com.example.addon.util;

/**
 * Utility class for color calculations used by HUD elements.
 */
public final class ColorUtils {

    private ColorUtils() {
    }

    /**
     * Calculates a rainbow color component (R, G, or B) based on the current time.
     *
     * @param timeMillis the current time in milliseconds
     * @param phaseOffset the phase offset for this component (0 for R, 2 for G, 4 for B)
     * @return the color component value in range [1, 255]
     */
    public static int rainbowComponent(long timeMillis, double phaseOffset) {
        return (int) (Math.sin(timeMillis / 1000.0 + phaseOffset) * 127 + 128);
    }

    /**
     * Calculates full RGB rainbow values at a given time.
     *
     * @param timeMillis the current time in milliseconds
     * @return int array [r, g, b] with values in range [1, 255]
     */
    public static int[] rainbowRGB(long timeMillis) {
        return new int[]{
            rainbowComponent(timeMillis, 0),
            rainbowComponent(timeMillis, 2),
            rainbowComponent(timeMillis, 4)
        };
    }
}
