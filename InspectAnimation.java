package com.cs2mod.animation;

import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Hand;
import net.minecraft.util.math.RotationAxis;

public class InspectAnimation {
    public static boolean playing = false;
    private static int tick = 0;
    public static final int DURATION = 46; // около 2.2 секунды, как в CS2

    // {время 0..1, наклон pitch, поворот yaw, крен roll (градусы), x, y, z}
    private static final float[][] KEYS = {
        {0.00f,   0f,   0f,   0f, 0,      0,      0},
        {0.08f,  40f, -25f,  20f, 0, -0.02f,     0},
        {0.25f,  95f, -50f,  75f, 0.01f, -0.05f, 0},
        {0.45f, 150f, -65f, 160f, 0.02f, -0.07f, 0},
        {0.62f, 185f, -45f, 245f, 0.01f, -0.05f, 0},
        {0.80f, 105f, -25f, 320f, 0, -0.03f,     0},
        {0.93f,  25f,  -5f, 350f, 0, -0.01f,     0},
        {1.00f,   0f,   0f, 360f, 0,      0,      0}
    };

    public static void start() { playing = true; tick = 0; }
    public static void stop()  { playing = false; tick = 0; }

    public static void clientTick() {
        if (playing && ++tick >= DURATION) stop();
    }

    public static void apply(MatrixStack matrices, float tickDelta, float swingProgress, Hand hand) {
        if (!playing || hand != Hand.MAIN_HAND) return;
        if (swingProgress > 0.01f) { stop(); return; } // удар отменяет осмотр, как в CS2

        float t = (tick + tickDelta) / DURATION;

        int i = 0;
        while (i < KEYS.length - 2 && t > KEYS[i + 1][0]) i++;

        float[] a = KEYS[i], b = KEYS[i + 1];
        float f = (t - a[0]) / (b[0] - a[0]);
        f = f * f * (3 - 2 * f); // плавное ускорение и торможение

        matrices.translate(lerp(a[4], b[4], f), lerp(a[5], b[5], f), lerp(a[6], b[6], f));
        matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(lerp(a[2], b[2], f)));
        matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(lerp(a[1], b[1], f)));
        matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(lerp(a[3], b[3], f)));
    }

    private static float lerp(float a, float b, float f) { return a + (b - a) * f; }
}
