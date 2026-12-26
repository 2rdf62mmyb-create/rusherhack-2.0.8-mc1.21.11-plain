/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.mixin.mixins.common.render;

import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.Minecraft;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.ScreenEffectRenderer;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={ScreenEffectRenderer.class})
public class MixinScreenEffectRenderer {
    @Inject(method={"renderItemActivationAnimation"}, at={@At(value="HEAD")}, cancellable=true)
    private void preRenderItemActivationAnimation(PoseStack class_45872, float f, SubmitNodeCollector class_116592, CallbackInfo callbackInfo) {
        MixinHelper.onRenderEffect(callbackInfo, 0);
    }

    @Inject(method={"renderTex"}, at={@At(value="HEAD")}, cancellable=true)
    private static void preRenderTex(TextureAtlasSprite DropChances, PoseStack class_45872, MultiBufferSource class_45972, CallbackInfo callbackInfo) {
        MixinHelper.onRenderOverlay(callbackInfo, 2);
    }

    @Inject(method={"renderWater"}, at={@At(value="HEAD")}, cancellable=true)
    private static void preRenderWater(Minecraft class_3102, PoseStack class_45872, MultiBufferSource class_45972, CallbackInfo callbackInfo) {
        MixinHelper.onRenderOverlay(callbackInfo, 2);
    }

    @Inject(method={"renderFire"}, at={@At(value="HEAD")}, cancellable=true)
    private static void preRenderFire(PoseStack class_45872, MultiBufferSource class_45972, TextureAtlasSprite DropChances, CallbackInfo callbackInfo) {
        MixinHelper.onRenderOverlay(callbackInfo, 2);
    }
}

