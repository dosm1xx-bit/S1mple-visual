package com.cs2mod.gui;

import com.cs2mod.skins.SkinManager;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class SkinMenuScreen extends Screen {
    private static final int ROW_H = 24;

    public SkinMenuScreen() {
        super(Text.literal("Knife Skins"));
    }

    @Override
    protected void init() {
        int centerX = width / 2;
        int boxTop = height / 2 - 90;

        for (int i = 0; i < SkinManager.SKINS.size(); i++) {
            int idx = i;
            SkinManager.Skin skin = SkinManager.SKINS.get(idx);
            String mark = SkinManager.selected == idx ? "\u00bb " : "   ";

            addDrawableChild(ButtonWidget.builder(
                        Text.literal(mark + skin.name()),
                        btn -> {
                            SkinManager.selected = idx;
                            close();
                        })
                    .dimensions(centerX - 80, boxTop + 20 + i * ROW_H, 160, 20)
                    .build());
        }
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        super.render(context, mouseX, mouseY, delta);
        context.drawCenteredTextWithShadow(textRenderer, title, width / 2, height / 2 - 105, 0xFFFFFF);
    }

    @Override
    public boolean shouldPause() {
        return false; // мир крутится, как в КС
    }
}
