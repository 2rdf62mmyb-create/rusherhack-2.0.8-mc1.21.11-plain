/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.mixin.mixins.common.render;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.Camera;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.DeltaTracker;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={GameRenderer.class})
public class MixinGameRenderer {
    @Shadow
    @Final
    private Minecraft minecraft;
    @Shadow
    @Final
    private Camera mainCamera;
    @Shadow
    @Final
    private LightTexture lightTexture;

    @Inject(method={"pick(F)V"}, at={@At(value="RETURN")})
    private void updateHitResult(float f, CallbackInfo callbackInfo) {
        MixinHelper.onUpdateHitResult(f);
    }

    @Redirect(method={"pick(F)V"}, at=@At(value="INVOKE", target="Lnet/minecraft/client/Minecraft;getCameraEntity()Lnet/minecraft/world/entity/Entity;"), require=0)
    private Entity getCameraEntity(Minecraft class_3102) {
        return MixinHelper.getCameraEntityForPick(class_3102);
    }

    @Inject(method={"render"}, at={@At(value="FIELD", target="Lnet/minecraft/client/Minecraft;level:Lnet/minecraft/client/multiplayer/ClientLevel;", ordinal=3, shift=At.Shift.BEFORE)})
    private void onPreRender2D(DeltaTracker class_97792, boolean bl, CallbackInfo callbackInfo, @Local GuiGraphics class_3322) {
        MixinHelper.onRender2D(class_3322, class_97792.method_60637(false), -1);
    }

    @Inject(method={"render"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/gui/render/GuiRenderer;render(Lcom/mojang/blaze3d/buffers/GpuBufferSlice;)V", shift=At.Shift.BEFORE)})
    private void onPostRender2D(DeltaTracker class_97792, boolean bl, CallbackInfo callbackInfo, @Local GuiGraphics class_3322) {
        MixinHelper.onRender2D(class_3322, class_97792.method_60637(false), 1);
    }

    @WrapOperation(method={"updateCamera"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/Camera;setup(Lnet/minecraft/world/level/Level;Lnet/minecraft/world/entity/Entity;ZZF)V")})
    private void onCameraSetup(Camera class_41842, Level class_19372, Entity class_12972, boolean bl, boolean bl2, float f, Operation<Void> operation) {
        MixinHelper.onCameraSetup(this.mainCamera, this.minecraft.method_1560(), -1);
        operation.call(new Object[]{class_41842, class_19372, class_12972, bl, bl2, Float.valueOf(f)});
        MixinHelper.onCameraSetup(this.mainCamera, this.minecraft.method_1560(), 1);
    }

    @Inject(method={"getFov"}, at={@At(value="RETURN")}, cancellable=true)
    private void getFov(Camera class_41842, float f, boolean bl, CallbackInfoReturnable<Float> callbackInfoReturnable) {
        MixinHelper.getCameraFov(class_41842, f, bl, callbackInfoReturnable);
    }

    @Inject(method={"bobHurt"}, at={@At(value="HEAD")}, cancellable=true)
    private void bobHurt(PoseStack class_45872, float f, CallbackInfo callbackInfo) {
        MixinHelper.onViewTransform(callbackInfo, 2);
    }

    @Inject(method={"bobView"}, at={@At(value="HEAD")}, cancellable=true)
    private void bobView(PoseStack class_45872, float f, CallbackInfo callbackInfo) {
        MixinHelper.onViewTransform(callbackInfo, 1);
    }

    @Inject(method={"render"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/renderer/LevelRenderer;doEntityOutline()V", shift=At.Shift.BEFORE)})
    private void postRender3D(DeltaTracker class_97792, boolean bl, CallbackInfo callbackInfo) {
        MixinHelper.onRender3D(new PoseStack(), class_97792.method_60637(false), 1);
    }

    @WrapMethod(method={"renderLevel"})
    private void onRenderLevel(DeltaTracker class_97792, Operation<Void> operation) {
        MixinHelper.onRenderLevel(class_97792, this.lightTexture, operation);
    }
}

