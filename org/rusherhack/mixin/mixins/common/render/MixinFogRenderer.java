/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.mixin.mixins.common.render;

import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.fog.FogData;
import net.minecraft.client.renderer.fog.FogRenderer;
import net.minecraft.client.DeltaTracker;
import org.joml.Vector4f;
import org.rusherhack.client.impl.events.game.render.EventRenderFog;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={FogRenderer.class}, priority=500)
public class MixinFogRenderer {
    @Inject(method={"setupFog"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/renderer/fog/FogRenderer;updateBuffer(Ljava/nio/ByteBuffer;ILorg/joml/Vector4f;FFFFFF)V")})
    private void modifyFogDataBeforeSodium(Camera class_41842, int n, DeltaTracker class_97792, float f, ClientLevel NarrationElementOutput, CallbackInfoReturnable<Vector4f> callbackInfoReturnable, @Local FogData class_72852, @Local Vector4f vector4f) {
        EventRenderFog eventRenderFog = MixinHelper.onSetupFog(FogRenderer.class_4596.WORLD, vector4f.x, vector4f.y, vector4f.z, vector4f.w, class_72852.environmentalStart, class_72852.environmentalEnd, class_72852.renderDistanceStart, class_72852.renderDistanceEnd, class_72852.skyEnd, class_72852.cloudEnd);
        vector4f.set(eventRenderFog.getRed(), eventRenderFog.getGreen(), eventRenderFog.getBlue(), eventRenderFog.getAlpha());
        class_72852.environmentalStart = eventRenderFog.getEnvironmentalStart();
        class_72852.environmentalEnd = eventRenderFog.getEnvironmentalEnd();
        class_72852.renderDistanceStart = eventRenderFog.getRenderDistanceStart();
        class_72852.renderDistanceEnd = eventRenderFog.getRenderDistanceEnd();
        class_72852.skyEnd = eventRenderFog.getSkyEnd();
        class_72852.cloudEnd = eventRenderFog.getCloudEnd();
    }
}

