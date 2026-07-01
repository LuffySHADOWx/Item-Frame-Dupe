package com.example.addon.util;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class ColorUtilsTest {

    @Test
    void rainbowComponent_atZeroTime_returnsExpectedValue() {
        // sin(0) = 0, so 0 * 127 + 128 = 128
        int result = ColorUtils.rainbowComponent(0, 0);
        assertEquals(128, result);
    }

    @Test
    void rainbowComponent_withPhaseOffset() {
        // sin(0 + 2) ≈ 0.909, so 0.909 * 127 + 128 ≈ 243
        int result = ColorUtils.rainbowComponent(0, 2);
        assertEquals((int) (Math.sin(2) * 127 + 128), result);
    }

    @Test
    void rainbowComponent_atPeakSin_returnsNearMax() {
        // sin(pi/2) = 1, so time needs to be at pi/2 * 1000 ≈ 1571
        // Due to integer truncation of the long time, value may be 254 or 255
        long time = (long) (Math.PI / 2 * 1000);
        int result = ColorUtils.rainbowComponent(time, 0);
        assertTrue(result >= 254 && result <= 255,
            "Expected near-max value but got " + result);
    }

    @Test
    void rainbowComponent_atTroughSin_returnsNearMin() {
        // sin(3*pi/2) = -1, so time = 3*pi/2 * 1000 ≈ 4712
        // Due to integer truncation, value may be 0 or 1
        long time = (long) (3 * Math.PI / 2 * 1000);
        int result = ColorUtils.rainbowComponent(time, 0);
        assertTrue(result >= 0 && result <= 1,
            "Expected near-min value but got " + result);
    }

    @ParameterizedTest
    @ValueSource(longs = {0, 500, 1000, 1500, 2000, 3000, 5000, 10000})
    void rainbowComponent_alwaysInValidRange(long timeMillis) {
        int result = ColorUtils.rainbowComponent(timeMillis, 0);
        assertTrue(result >= 0 && result <= 255,
            "Color component " + result + " is outside valid range [0, 255]");
    }

    @ParameterizedTest
    @ValueSource(doubles = {0.0, 2.0, 4.0})
    void rainbowComponent_allPhasesInRange(double phase) {
        for (long time = 0; time < 10000; time += 100) {
            int result = ColorUtils.rainbowComponent(time, phase);
            assertTrue(result >= 0 && result <= 255,
                "Phase=" + phase + " time=" + time + " produced value " + result);
        }
    }

    @Test
    void rainbowRGB_returnsThreeComponents() {
        int[] rgb = ColorUtils.rainbowRGB(1000);
        assertEquals(3, rgb.length);
    }

    @Test
    void rainbowRGB_allComponentsInRange() {
        for (long time = 0; time < 10000; time += 100) {
            int[] rgb = ColorUtils.rainbowRGB(time);
            for (int i = 0; i < 3; i++) {
                assertTrue(rgb[i] >= 0 && rgb[i] <= 255,
                    "Component " + i + " at time " + time + " = " + rgb[i] + " is out of range");
            }
        }
    }

    @Test
    void rainbowRGB_componentsAreDifferentDueToPhaseOffset() {
        // At most times, the three components should differ due to different phase offsets
        int[] rgb = ColorUtils.rainbowRGB(1000);
        // They can't all be equal unless at a very specific moment
        boolean allEqual = (rgb[0] == rgb[1]) && (rgb[1] == rgb[2]);
        // This assertion is probabilistic but at t=1000 the phases ensure different values
        assertFalse(allEqual, "RGB components should differ due to phase offsets at t=1000");
    }

    @Test
    void rainbowRGB_atZeroTime_matchesIndividualComponents() {
        int[] rgb = ColorUtils.rainbowRGB(0);
        assertEquals(ColorUtils.rainbowComponent(0, 0), rgb[0]);
        assertEquals(ColorUtils.rainbowComponent(0, 2), rgb[1]);
        assertEquals(ColorUtils.rainbowComponent(0, 4), rgb[2]);
    }

    @Test
    void rainbowComponent_isPeriodic() {
        // sin has period 2*pi, so time period is 2*pi*1000 ≈ 6283ms
        long period = (long) (2 * Math.PI * 1000);
        int val1 = ColorUtils.rainbowComponent(0, 0);
        int val2 = ColorUtils.rainbowComponent(period, 0);
        assertEquals(val1, val2, 1); // Allow 1 unit tolerance for float precision
    }

    @Test
    void rainbowComponent_variesOverTime() {
        int val1 = ColorUtils.rainbowComponent(0, 0);
        int val2 = ColorUtils.rainbowComponent(1000, 0);
        assertNotEquals(val1, val2, "Color should change over time");
    }
}
