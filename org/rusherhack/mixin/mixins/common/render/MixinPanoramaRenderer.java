/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.mixin.mixins.common.render;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.PanoramaRenderer;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={PanoramaRenderer.class})
public class MixinPanoramaRenderer {
    @Inject(method={"render"}, at={@At(value="HEAD")}, cancellable=true)
    private void onRenderPanorama(GuiGraphics class_3322, int n, int n2, boolean bl, CallbackInfo callbackInfo) {
        MixinHelper.onRenderPanorama(class_3322, callbackInfo);
    }
}

