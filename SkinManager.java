package com.cs2mod.skins;

import java.util.List;

public class SkinManager {
    public record Skin(String name, float r, float g, float b) {}

    public static final List<Skin> SKINS = List.of(
        new Skin("Default", 1.00f, 1.00f, 1.00f),
        new Skin("Doppler", 0.35f, 0.55f, 0.95f),
        new Skin("Fade",    0.95f, 0.45f, 0.55f),
        new Skin("Gold",    0.95f, 0.80f, 0.30f),
        new Skin("Emerald", 0.20f, 0.90f, 0.50f),
        new Skin("Crimson", 0.90f, 0.15f, 0.20f)
    );

    public static int selected = 0;
}
