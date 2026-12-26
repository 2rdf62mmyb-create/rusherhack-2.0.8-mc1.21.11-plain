/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.mixin.mixins.common.client.gui.screen;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import java.util.List;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Renderable;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.player.LocalPlayer;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={Screen.class})
public class MixinScreen {
    @Shadow
    @Final
    private List<Renderable> renderables;

    @Inject(method={"keyPressed"}, at={@At(value="INVOKE_ASSIGN", target="Lnet/minecraft/client/gui/screens/Screen;createArrowEvent(Lnet/minecraft/client/gui/navigation/ScreenDirection;)Lnet/minecraft/client/gui/navigation/FocusNavigationEvent$ArrowNavigation;")}, cancellable=true)
    private void preStupidArrowKeyShit(KeyEvent class_119082, CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
        MixinHelper.preStupidArrowKeyShitInScreens(callbackInfoReturnable);
    }

    @Inject(method={"init(II)V"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/gui/screens/Screen;init()V", shift=At.Shift.BEFORE)})
    private void preScreenFirstInit(int n, int n2, CallbackInfo callbackInfo) {
        MixinHelper.onScreenInit((Screen)Screen.class.cast(this), this.renderables, -1, false);
    }

    @Inject(method={"init(II)V"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/gui/screens/Screen;init()V", shift=At.Shift.AFTER)})
    private void postScreenFirstInit(int n, int n2, CallbackInfo callbackInfo) {
        MixinHelper.onScreenInit((Screen)Screen.class.cast(this), this.renderables, 1, false);
    }

    @Inject(method={"init(II)V"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/gui/screens/Screen;repositionElements()V", shift=At.Shift.BEFORE)})
    private void preRepositionElements1(int n, int n2, CallbackInfo callbackInfo) {
        MixinHelper.onScreenInit((Screen)Screen.class.cast(this), this.renderables, -1, true);
    }

    @Inject(method={"init(II)V"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/gui/screens/Screen;repositionElements()V", shift=At.Shift.AFTER)})
    private void postRepositionElements1(int n, int n2, CallbackInfo callbackInfo) {
        MixinHelper.onScreenInit((Screen)Screen.class.cast(this), this.renderables, 1, true);
    }

    @Inject(method={"resize"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/gui/screens/Screen;repositionElements()V", shift=At.Shift.BEFORE)})
    private void preRepositionElements2(CallbackInfo callbackInfo) {
        MixinHelper.onScreenInit((Screen)Screen.class.cast(this), this.renderables, -1, true);
    }

    @Inject(method={"resize"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/gui/screens/Screen;repositionElements()V", shift=At.Shift.AFTER)})
    private void postRepositionElements2(CallbackInfo callbackInfo) {
        MixinHelper.onScreenInit((Screen)Screen.class.cast(this), this.renderables, 1, true);
    }

    @Inject(method={"render"}, at={@At(value="HEAD")}, cancellable=true)
    private void onRenderScreen(GuiGraphics class_3322, int n, int n2, float f, CallbackInfo callbackInfo) {
        CallbackInfoReturnable callbackInfoReturnable = new CallbackInfoReturnable("mouseX", true, n);
        CallbackInfoReturnable callbackInfoReturnable2 = new CallbackInfoReturnable("mouseY", true, n2);
        if (!MixinHelper.onRenderScreen((Screen)Screen.class.cast(this), class_3322, (CallbackInfoReturnable<Integer>)callbackInfoReturnable, (CallbackInfoReturnable<Integer>)callbackInfoReturnable2, f, 0)) {
            callbackInfo.cancel();
        }
    }

    @WrapMethod(method={"renderWithTooltipAndSubtitles"})
    private void onRenderScreenWithTooltip(GuiGraphics class_3322, int n, int n2, float f, Operation<Void> operation) {
        CallbackInfoReturnable callbackInfoReturnable = new CallbackInfoReturnable("mouseX", true, n);
        CallbackInfoReturnable callbackInfoReturnable2 = new CallbackInfoReturnable("mouseY", true, n2);
        if (MixinHelper.onRenderScreen((Screen)Screen.class.cast(this), class_3322, (CallbackInfoReturnable<Integer>)callbackInfoReturnable, (CallbackInfoReturnable<Integer>)callbackInfoReturnable2, f, -1)) {
            operation.call(new Object[]{class_3322, callbackInfoReturnable.getReturnValueI(), callbackInfoReturnable2.getReturnValueI(), Float.valueOf(f)});
            MixinHelper.onRenderScreen((Screen)Screen.class.cast(this), class_3322, (CallbackInfoReturnable<Integer>)callbackInfoReturnable, (CallbackInfoReturnable<Integer>)callbackInfoReturnable2, f, 1);
        }
    }

    @Inject(method={"renderBackground"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/gui/screens/Screen;renderBlurredBackground(Lnet/minecraft/client/gui/GuiGraphics;)V", shift=At.Shift.BEFORE)}, cancellable=true, require=0)
    private void preRenderScreenBackground(GuiGraphics class_3322, int n, int n2, float f, CallbackInfo callbackInfo) {
        MixinHelper.onRenderScreenBackground((Screen)Screen.class.cast(this), class_3322, callbackInfo);
    }

    @Inject(method={"renderTransparentBackground"}, at={@At(value="HEAD")}, cancellable=true)
    private void onRenderTransparentBackground(GuiGraphics class_3322, CallbackInfo callbackInfo) {
        MixinHelper.onRenderScreenBackground((Screen)Screen.class.cast(this), class_3322, callbackInfo);
    }

    @Inject(method={"clickCommandAction"}, at={@At(value="HEAD")}, cancellable=true)
    private static void onClickCommand(LocalPlayer class_7462, String string, Screen class_4372, CallbackInfo callbackInfo) {
        if (MixinHelper.onClickCommand(string)) {
            callbackInfo.cancel();
        }
    }
}

