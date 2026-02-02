package com.menulogger.util;

import java.awt.Color;
import java.util.Random;

public class GreenColorUtil {

    private final Random rng = new Random();

    // Holds both the hue value and the Color object
    public static class GreenResult {

        private final float hue;
        private final Color color;

        public GreenResult(float hue, Color color) {
            this.hue = hue;
            this.color = color;
        }

        public float hue() {
            return hue;
        }

        public Color color() {
            return color;
        }
    }

    /**
     * Generates a vivid green color using HSV/HSB color space.
     * Saturation and brightness are maxed for strong contrast.
     */
    public GreenResult randomGreen() {

        // Wide green band
        float hue = 0.22f + rng.nextFloat() * 0.20f;   // 0.22 → 0.42

        // Full intensity
        float saturation = 1.0f;
        float brightness = 1.0f;

        Color color = Color.getHSBColor(hue, saturation, brightness);

        return new GreenResult(hue, color);
    }
}
