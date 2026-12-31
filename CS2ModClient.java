package com.cs2mod;

import com.cs2mod.animation.InspectAnimation;
import com.cs2mod.gui.SkinMenuScreen;
import com.cs2mod.items.ButterflyKnifeItem;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public class CS2ModClient implements ClientModInitializer {
    public static KeyBinding inspectKey;
    public static KeyBinding skinMenuKey;

    @Override
    public void onInitializeClient() {
        inspectKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.cs2mod.inspect",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_F,
                "category.cs2mod"));

        skinMenuKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.cs2mod.skinmenu",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_K,
                "category.cs2mod"));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (inspectKey.wasPressed()) {
                if (client.player != null
                        && client.player.getMainHandStack().getItem() instanceof ButterflyKnifeItem) {
                    InspectAnimation.start();
                }
            }

            while (skinMenuKey.wasPressed()) {
                client.setScreen(new SkinMenuScreen());
            }

            InspectAnimation.clientTick();
        });
    }
}
