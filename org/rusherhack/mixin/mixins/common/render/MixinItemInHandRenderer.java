/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.mixin.mixins.common.render;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.world.entity.HumanoidArm;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.ItemInHandRenderer;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={ItemInHandRenderer.class})
public class MixinItemInHandRenderer {
    @WrapMethod(method={"renderHandsWithItems"})
    private void onRenderHandsWithItems(float f, PoseStack class_45872, SubmitNodeCollector class_116592, LocalPlayer class_7462, int n, Operation<Void> operation) {
        CallbackInfo callbackInfo = new CallbackInfo("rusherhack.renderhands", true);
        class_116592 = MixinHelper.onRenderHands(f, class_45872, class_116592, class_7462, n, callbackInfo, -1);
        if (callbackInfo.isCancelled()) {
            return;
        }
        operation.call(new Object[]{Float.valueOf(f), class_45872, class_116592, class_7462, n});
        MixinHelper.onRenderHands(f, class_45872, class_116592, class_7462, n, callbackInfo, 1);
    }

    @Inject(method={"applyItemArmTransform"}, at={@At(value="RETURN")})
    private void onApplyItemTransforms(PoseStack class_45872, HumanoidArm class_13062, float f, CallbackInfo callbackInfo) {
        MixinHelper.onApplyItemTransforms(class_45872, class_13062, false, callbackInfo);
    }

    @Inject(method={"renderPlayerArm"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/renderer/entity/EntityRenderDispatcher;getPlayerRenderer(Lnet/minecraft/client/player/AbstractClientPlayer;)Lnet/minecraft/client/renderer/entity/player/AvatarRenderer;", shift=At.Shift.BEFORE)})
    private void onApplyArmTransforms(PoseStack class_45872, SubmitNodeCollector class_116592, int n, float f, float f2, HumanoidArm class_13062, CallbackInfo callbackInfo) {
        MixinHelper.onApplyItemTransforms(class_45872, class_13062, true, callbackInfo);
    }
}

