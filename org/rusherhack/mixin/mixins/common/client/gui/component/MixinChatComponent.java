/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.mixin.mixins.common.client.gui.component;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.network.chat.Component;
import net.minecraft.client.GuiMessage;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.ChatComponent;
import net.minecraft.network.chat.MessageSignature;
import net.minecraft.client.GuiMessageTag;
import net.minecraft.util.ARGB;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;

@Mixin(value={ChatComponent.class})
public class MixinChatComponent {
    @ModifyConstant(method={"addMessageToDisplayQueue"}, constant={@Constant(intValue=100)}, require=0)
    private int modifyLineLimitSize1(int n) {
        return MixinHelper.getChatLineLimit(n);
    }

    @ModifyConstant(method={"addMessageToQueue"}, constant={@Constant(intValue=100)}, require=0)
    private int modifyLineLimitSize2(int n) {
        return MixinHelper.getChatLineLimit(n);
    }

    @ModifyConstant(method={"addRecentChat"}, constant={@Constant(intValue=100)}, require=0)
    private int modifyLineLimitSize3(int n) {
        return MixinHelper.getChatLineLimit(n);
    }

    @Inject(method={"clearMessages"}, at={@At(value="HEAD")}, cancellable=true, locals=LocalCapture.CAPTURE_FAILSOFT)
    private void onClearMessages(boolean bl, CallbackInfo callbackInfo) {
        MixinHelper.onClearChatMessages(callbackInfo, bl);
    }

    @WrapMethod(method={"render(Lnet/minecraft/client/gui/GuiGraphics;Lnet/minecraft/client/gui/Font;IIIZZ)V"})
    private void onRenderChat(GuiGraphics class_3322, Font PackMetadataSection, int n, int n2, int n3, boolean bl, boolean bl2, Operation<Void> operation) {
        CallbackInfo callbackInfo = new CallbackInfo("", true);
        MixinHelper.onRenderChat(class_3322, n, n2, n3, -1, callbackInfo);
        if (callbackInfo.isCancelled()) {
            return;
        }
        operation.call(new Object[]{class_3322, PackMetadataSection, n, n2, n3, bl, bl2});
        MixinHelper.onRenderChat(class_3322, n, n2, n3, 1, callbackInfo);
    }

    @ModifyVariable(method={"render(Lnet/minecraft/client/gui/GuiGraphics;Lnet/minecraft/client/gui/Font;IIIZZ)V"}, at=@At(value="HEAD"), argsOnly=true)
    private Font modifyChatFont(Font PackMetadataSection) {
        return MixinHelper.getChatFont(PackMetadataSection);
    }

    @ModifyVariable(method={"addMessage(Lnet/minecraft/network/chat/Component;Lnet/minecraft/network/chat/MessageSignature;Lnet/minecraft/client/GuiMessageTag;)V"}, at=@At(value="HEAD"), argsOnly=true)
    private Component preAddMessage(Component class_25612) {
        return MixinHelper.onAddMessage(class_25612);
    }

    @Inject(method={"addMessage(Lnet/minecraft/network/chat/Component;Lnet/minecraft/network/chat/MessageSignature;Lnet/minecraft/client/GuiMessageTag;)V"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/gui/components/ChatComponent;logChatMessage(Lnet/minecraft/client/GuiMessage;)V", shift=At.Shift.BEFORE, ordinal=0)}, cancellable=true)
    private void preAddMessage2(Component class_25612, MessageSignature class_74692, GuiMessageTag class_75912, CallbackInfo callbackInfo) {
        if (class_25612 == null) {
            callbackInfo.cancel();
        }
    }

    @Inject(method={"lambda$render$1"}, at={@At(value="HEAD")}, cancellable=true, require=0)
    private static void shouldRenderChatBackground(int n, int n2, ChatComponent.class_12233 class_122332, int n3, float f, GuiMessage.class_7590 class_75902, int n4, float f2, CallbackInfo callbackInfo) {
        GuiGraphics class_3322 = MixinHelper.unwrapChatGraphics(class_122332);
        if (class_3322 == null) {
            return;
        }
        int n5 = n - n4 * n2;
        int n6 = n5 - n2;
        int n7 = ARGB.method_75607((float)(f2 * f));
        class_3322.method_51448().pushMatrix();
        Object[] objectArray = MixinHelper.shouldRenderChatBackground(class_75902, class_3322, -4, n6, n3 + 8, n5, n7);
        if (((Boolean)objectArray[0]).booleanValue()) {
            int[] nArray = (int[])objectArray[1];
            class_122332.method_75809(nArray[0], nArray[1], nArray[2], nArray[3], ((Integer)objectArray[2]).intValue());
        }
        class_3322.method_51448().popMatrix();
        callbackInfo.cancel();
    }
}

