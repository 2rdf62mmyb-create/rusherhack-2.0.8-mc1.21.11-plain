/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.mixin.mixins.common.client.gui.component;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.toasts.ToastManager;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={ToastManager.class})
public class MixinToastManager {
    @Inject(method={"render"}, at={@At(value="HEAD")}, cancellable=true)
    private void postRenderChat(GuiGraphics class_3322, CallbackInfo callbackInfo) {
        MixinHelper.onRenderOverlay(callbackInfo, 7);
    }
}

