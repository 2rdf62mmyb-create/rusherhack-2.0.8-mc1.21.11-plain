/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.mixin.mixins.common.client.gui.component;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.GuiMessage;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.ChatComponent;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.util.ARGB;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(targets={"net.minecraft.client.gui.components.ChatComponent$1"})
public abstract class MixinChatComponentLineConsumer {
    @Shadow
    @Final
    ChatComponent.class_12233 val$graphics;

    @WrapMethod(method={"accept"})
    private void onRenderChatLine(GuiMessage.class_7590 class_75902, int n, float f, Operation<Void> operation) {
        GuiGraphics class_3322 = MixinHelper.unwrapChatGraphics(this.val$graphics);
        if (class_3322 != null) {
            class_3322.method_51448().pushMatrix();
        }
        operation.call(new Object[]{class_75902, n, Float.valueOf(f)});
        if (class_3322 != null) {
            class_3322.method_51448().popMatrix();
        }
    }

    @WrapOperation(method={"accept(Lnet/minecraft/client/GuiMessage$Line;IF)V"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/gui/components/ChatComponent$ChatGraphicsAccess;handleMessage(IFLnet/minecraft/util/FormattedCharSequence;)Z")})
    private boolean shouldDrawString(ChatComponent.class_12233 class_122332, int n, float f, FormattedCharSequence class_54812, Operation<Boolean> operation, GuiMessage.class_7590 class_75902) {
        int n2;
        GuiGraphics class_3322 = MixinHelper.unwrapChatGraphics(class_122332);
        if (class_3322 == null) {
            return (Boolean)operation.call(new Object[]{class_122332, n, Float.valueOf(f), class_54812});
        }
        Font PackMetadataSection = MixinHelper.getChatFont(Minecraft.method_1551().font);
        if (!MixinHelper.shouldRenderString(class_122332, class_3322, PackMetadataSection, class_54812, 0, n, n2 = ARGB.method_71346((float)f, (int)-1), class_75902)) {
            return false;
        }
        return (Boolean)operation.call(new Object[]{class_122332, n, Float.valueOf(f), class_54812});
    }
}

