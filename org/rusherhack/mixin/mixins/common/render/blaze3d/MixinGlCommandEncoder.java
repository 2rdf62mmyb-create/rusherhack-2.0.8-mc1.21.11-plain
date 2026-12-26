/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.mixin.mixins.common.render.blaze3d;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.opengl.GlCommandEncoder;
import org.lwjgl.opengl.GL32;
import org.rusherhack.mixin.duck.ExtRenderPipeline;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={GlCommandEncoder.class})
public abstract class MixinGlCommandEncoder {
    @Inject(method={"applyPipelineState"}, at={@At(value="INVOKE", target="Lcom/mojang/blaze3d/opengl/GlStateManager;_polygonMode(II)V")})
    private void applyPipelineState$lineSmooth(RenderPipeline renderPipeline, CallbackInfo callbackInfo) {
        if (((ExtRenderPipeline)renderPipeline).rusherhack$getLineSmooth()) {
            GL32.glEnable((int)2881);
            GL32.glHint((int)3155, (int)4354);
        } else {
            GL32.glDisable((int)2881);
        }
    }
}

