/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.mixin.mixins.common.client.gui.screen;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.world.inventory.Slot;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={AbstractContainerScreen.class})
public class MixinAbstractContainerScreen {
    @Inject(method={"keyPressed"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/gui/screens/inventory/AbstractContainerScreen;onClose()V", shift=At.Shift.BEFORE)}, cancellable=true)
    private void onContainerClose(KeyEvent class_119082, CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
        MixinHelper.onContainerClose(callbackInfoReturnable);
    }

    @WrapMethod(method={"renderSlot"})
    private void onRenderSlot(GuiGraphics class_3322, Slot class_17352, int n, int n2, Operation<Void> operation) {
        CallbackInfo callbackInfo = new CallbackInfo("rusherhack_onRenderSlot", true);
        MixinHelper.onRenderItemSlot(class_3322, class_17352, -1, callbackInfo);
        if (callbackInfo.isCancelled()) {
            return;
        }
        operation.call(new Object[]{class_3322, class_17352, n, n2});
        MixinHelper.onRenderItemSlot(class_3322, class_17352, 1, callbackInfo);
    }
}

