/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.mixin.mixins.common.client.gui.render.state;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import net.minecraft.client.gui.render.TextureSetup;
import net.minecraft.client.gui.render.state.GlyphRenderState;
import net.minecraft.client.gui.font.TextRenderable;
import com.mojang.blaze3d.textures.GpuSampler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={GlyphRenderState.class})
public abstract class MixinGlyphRenderState {
    @Shadow
    public abstract TextRenderable renderable();

    @Inject(method={"textureSetup"}, at={@At(value="HEAD")}, cancellable=true)
    private void textureSetup(CallbackInfoReturnable<TextureSetup> callbackInfoReturnable) {
        String string;
        try (GpuTextureView gpuTextureView = this.renderable().textureView();){
            string = gpuTextureView.texture().getLabel();
        }
        if (string == null || !string.startsWith("rusherhack:custom_font/")) {
            return;
        }
        callbackInfoReturnable.setReturnValue((Object)TextureSetup.method_70902((GpuTextureView)this.renderable().textureView(), (GpuSampler)RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR)));
    }
}

