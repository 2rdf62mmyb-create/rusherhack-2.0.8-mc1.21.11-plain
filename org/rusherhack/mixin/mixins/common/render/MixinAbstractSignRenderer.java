/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.mixin.mixins.common.render;

import net.minecraft.client.renderer.blockentity.AbstractSignRenderer;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={AbstractSignRenderer.class})
public class MixinAbstractSignRenderer {
    @Inject(method={"submitSignText"}, at={@At(value="HEAD")}, cancellable=true)
    private void onRenderSignText(CallbackInfo callbackInfo) {
        MixinHelper.onRenderSignText(callbackInfo);
    }
}

