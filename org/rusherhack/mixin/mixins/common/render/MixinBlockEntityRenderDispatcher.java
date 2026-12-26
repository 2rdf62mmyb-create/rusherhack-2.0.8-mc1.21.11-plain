/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.mixin.mixins.common.render;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.state.CameraRenderState;
import net.minecraft.world.level.block.entity.BlockEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderDispatcher;
import org.jetbrains.annotations.Nullable;
import org.rusherhack.client.api.events.render.EventRenderBlockEntity;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={BlockEntityRenderDispatcher.class})
public class MixinBlockEntityRenderDispatcher {
    @Inject(method={"tryExtractRenderState"}, at={@At(value="RETURN")})
    private <E extends BlockEntity, S extends BlockEntityRenderState> void tryExtractRenderState(E e, float f, @Nullable ModelFeatureRenderer.class_11792 class_117922, CallbackInfoReturnable<S> callbackInfoReturnable) {
        if (callbackInfoReturnable.getReturnValue() != null) {
            MixinHelper.setBlockEntityRenderStateBlockEntity((BlockEntityRenderState)callbackInfoReturnable.getReturnValue(), e, f);
        }
    }

    @WrapMethod(method={"submit"})
    private void onSubmit(BlockEntityRenderState class_119542, PoseStack class_45872, SubmitNodeCollector class_116592, CameraRenderState class_120752, Operation<Void> operation) {
        BlockEntity class_25862 = MixinHelper.getBlockEntityRenderStateBlockEntity(class_119542);
        if (class_25862 == null) {
            operation.call(new Object[]{class_119542, class_45872, class_116592, class_120752});
            return;
        }
        EventRenderBlockEntity eventRenderBlockEntity = MixinHelper.onRenderBlockEntity(class_25862, class_119542, class_45872, class_116592, -1);
        if (eventRenderBlockEntity.isCancelled()) {
            return;
        }
        EventRenderBlockEntity eventRenderBlockEntity2 = MixinHelper.onRenderBlockEntity(class_25862, class_119542, class_45872, class_116592, 0);
        if (eventRenderBlockEntity2.isCancelled()) {
            return;
        }
        operation.call(new Object[]{class_119542, class_45872, eventRenderBlockEntity2.getNodeCollector() != null ? eventRenderBlockEntity2.getNodeCollector() : class_116592, class_120752});
        MixinHelper.onRenderBlockEntity(class_25862, class_119542, class_45872, class_116592, 1);
    }
}

