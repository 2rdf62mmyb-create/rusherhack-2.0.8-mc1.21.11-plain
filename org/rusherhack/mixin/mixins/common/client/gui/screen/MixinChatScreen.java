/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.mixin.mixins.common.client.gui.screen;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.ChatScreen;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={ChatScreen.class})
public class MixinChatScreen {
    @Shadow
    protected EditBox input;

    @Inject(method={"onEdited"}, at={@At(value="RETURN")})
    private void postChatEdited(String string, CallbackInfo callbackInfo) {
        MixinHelper.postChatEdited(this.input);
    }

    @Inject(method={"render"}, at={@At(value="HEAD")}, cancellable=true)
    private void renderChatInputHead(GuiGraphics class_3322, int n, int n2, float f, CallbackInfo callbackInfo) {
        if (MixinHelper.onRenderChatInput(class_3322, -1, this.input)) {
            callbackInfo.cancel();
        }
    }

    @Inject(method={"render"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/gui/screens/Screen;render(Lnet/minecraft/client/gui/GuiGraphics;IIF)V", shift=At.Shift.BEFORE)}, cancellable=true)
    private void renderChatInput(GuiGraphics class_3322, int n, int n2, float f, CallbackInfo callbackInfo) {
        if (MixinHelper.onRenderChatInput(class_3322, 0, this.input)) {
            callbackInfo.cancel();
        }
    }

    @Inject(method={"render"}, at={@At(value="RETURN")}, cancellable=true)
    private void renderChatInputPost(GuiGraphics class_3322, int n, int n2, float f, CallbackInfo callbackInfo) {
        if (MixinHelper.onRenderChatInput(class_3322, 1, this.input)) {
            callbackInfo.cancel();
        }
    }
}

