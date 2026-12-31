package com.cs2mod.mixin;

import com.cs2mod.animation.InspectAnimation;
import com.cs2mod.items.ButterflyKnifeItem;
import com.cs2mod.skins.SkinManager;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.HeldItemRenderer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Hand;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(HeldItemRenderer.class)
public class HeldItemRendererMixin {
    private static final String RENDER_MODEL =
            "Lnet/minecraft/client/render/item/HeldItemRenderer;renderModel(Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;ILnet/minecraft/item/ItemStack;Lnet/minecraft/client/render/model/BakedModel;)V";

    @Inject(method = "renderFirstPersonItem", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/client/render/item/HeldItemRenderer;applyEquipOffset(Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/util/Arm;F)V",
            shift = At.Shift.AFTER))
    private void cs2mod$inspect(AbstractClientPlayerEntity player, float tickDelta, float pitch,
                                Hand hand, float swingProgress, ItemStack item, float equipProgress,
                                MatrixStack matrices, VertexConsumerProvider vertexConsumers, int light,
                                CallbackInfo ci) {
        InspectAnimation.apply(matrices, tickDelta, swingProgress, hand);
    }

    @Inject(method = "renderFirstPersonItem", at = @At(value = "INVOKE",
            target = RENDER_MODEL, shift = At.Shift.BEFORE))
    private void cs2mod$tintBefore(AbstractClientPlayerEntity player, float tickDelta, float pitch,
                                   Hand hand, float swingProgress, ItemStack item, float equipProgress,
                                   MatrixStack matrices, VertexConsumerProvider vertexConsumers, int light,
                                   CallbackInfo ci) {
        if (hand == Hand.MAIN_HAND && item.getItem() instanceof ButterflyKnifeItem) {
            SkinManager.Skin skin = SkinManager.SKINS.get(SkinManager.selected);
            RenderSystem.setShaderColor(skin.r(), skin.g(), skin.b(), 1.0f);
        }
    }

    @Inject(method = "renderFirstPersonItem", at = @At(value = "INVOKE",
            target = RENDER_MODEL, shift = At.Shift.AFTER))
    private void cs2mod$tintAfter(AbstractClientPlayerEntity player, float tickDelta, float pitch,
                                  Hand hand, float swingProgress, ItemStack item, float equipProgress,
                                  MatrixStack matrices, VertexConsumerProvider vertexConsumers, int light,
                                  CallbackInfo ci) {
        RenderSystem.setShaderColor(1.0f, 1.0f, 1.0f, 1.0f);
    }
}
