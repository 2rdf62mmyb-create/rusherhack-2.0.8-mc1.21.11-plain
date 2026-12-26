/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.mixin.mixins.common.render;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import net.minecraft.client.Camera;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.DeltaTracker;
import com.mojang.blaze3d.framegraph.FrameGraphBuilder;
import com.mojang.blaze3d.framegraph.FramePass;
import com.mojang.blaze3d.resource.GraphicsResourceAllocator;
import com.mojang.blaze3d.resource.ResourceHandle;
import net.minecraft.client.renderer.LevelTargetBundle;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={LevelRenderer.class})
public abstract class MixinLevelRenderer {
    @Unique
    private static final boolean DEBUG_3D = "false".equalsIgnoreCase("true");
    @Shadow
    @Final
    private LevelTargetBundle targets;

    @Shadow
    protected abstract void method_22979(PoseStack var1);

    @Inject(method={"renderLevel"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/renderer/LevelRenderer;addLateDebugPass(Lcom/mojang/blaze3d/framegraph/FrameGraphBuilder;Lnet/minecraft/client/renderer/state/CameraRenderState;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;Lorg/joml/Matrix4f;)V", shift=At.Shift.AFTER)})
    private void postRenderLevel(GraphicsResourceAllocator class_99222, DeltaTracker class_97792, boolean bl, Camera class_41842, Matrix4f matrix4f, Matrix4f matrix4f2, Matrix4f matrix4f3, GpuBufferSlice gpuBufferSlice, Vector4f vector4f, boolean bl2, CallbackInfo callbackInfo, @Local Frustum class_46042, @Local FrameGraphBuilder class_99092) {
        MixinHelper.updateMatrices(class_41842, matrix4f, matrix4f2, matrix4f3, class_46042);
        if (DEBUG_3D) {
            return;
        }
        FramePass class_99162 = class_99092.method_61911("rusherhack_3d");
        ResourceHandle class_99252 = this.targets.main = class_99162.method_61933(this.targets.main);
        class_99162.method_61929(() -> {
            PoseStack class_45872 = new PoseStack();
            MixinHelper.onRender3D(class_45872, class_97792.method_60637(false), 0);
            this.method_22979(class_45872);
        });
    }

    @WrapOperation(method={"extractVisibleEntities"}, constant={@Constant(classValue=LocalPlayer.class)}, require=0)
    private boolean isCameraEntityInstanceOfLocalPlayer(Object object, Operation<Boolean> operation) {
        return (Boolean)operation.call(new Object[]{MixinHelper.getCameraEntity(object)});
    }

    @ModifyExpressionValue(method={"renderLevel"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/player/LocalPlayer;isSpectator()Z")})
    private boolean isSpectator(boolean bl) {
        return MixinHelper.isSpectator(bl);
    }
}

