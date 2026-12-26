/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.mixin.mixins.common.render.entity;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.state.CameraRenderState;
import net.minecraft.world.entity.Entity;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import org.rusherhack.mixin.MixinHelper;
import org.rusherhack.mixin.duck.ExtEntityRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={EntityRenderDispatcher.class})
public class MixinEntityRenderDispatcher<E extends Entity, S extends EntityRenderState> {
    @Inject(method={"extractEntity"}, at={@At(value="RETURN")})
    private void extractEntity(E e, float f, CallbackInfoReturnable<EntityRenderState> callbackInfoReturnable) {
        MixinHelper.setEntityRenderStateEntity((EntityRenderState)callbackInfoReturnable.getReturnValue(), e, f);
    }

    @Inject(method={"submit"}, at={@At(value="HEAD")}, cancellable=true)
    private void preSubmit(EntityRenderState class_100172, CameraRenderState class_120752, double d, double d2, double d3, PoseStack class_45872, SubmitNodeCollector class_116592, CallbackInfo callbackInfo) {
        Entity class_12972 = MixinHelper.getEntityRenderStateEntity(class_100172);
        if (class_12972 == null) {
            return;
        }
        boolean bl = MixinHelper.onRenderEntity(class_12972, class_100172, d, d2, d3, class_45872, class_116592, callbackInfo, -1);
        if (class_100172 instanceof ExtEntityRenderState) {
            ExtEntityRenderState extEntityRenderState = (ExtEntityRenderState)class_100172;
            extEntityRenderState.rusherhack$setShouldRenderModel(bl);
        }
    }

    @Inject(method={"submit"}, at={@At(value="RETURN")})
    private void postSubmit(EntityRenderState class_100172, CameraRenderState class_120752, double d, double d2, double d3, PoseStack class_45872, SubmitNodeCollector class_116592, CallbackInfo callbackInfo) {
        Entity class_12972 = MixinHelper.getEntityRenderStateEntity(class_100172);
        if (class_12972 != null) {
            MixinHelper.onRenderEntity(class_12972, class_100172, d, d2, d3, class_45872, class_116592, callbackInfo, 1);
        }
    }

    @WrapOperation(method={"submit"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/renderer/entity/EntityRenderer;submit(Lnet/minecraft/client/renderer/entity/state/EntityRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/CameraRenderState;)V")})
    private void submit(EntityRenderer<?, ?> BreezeAnimation, EntityRenderState class_100172, PoseStack class_45872, SubmitNodeCollector class_116592, CameraRenderState class_120752, Operation<Void> operation) {
        ExtEntityRenderState extEntityRenderState;
        Entity class_12972 = MixinHelper.getEntityRenderStateEntity(class_100172);
        if (class_12972 == null) {
            operation.call(new Object[]{BreezeAnimation, class_100172, class_45872, class_116592, class_120752});
            return;
        }
        SubmitNodeCollector class_116593 = MixinHelper.onRenderEntityMain(class_12972, class_100172, class_45872, class_116592);
        if (class_100172 instanceof ExtEntityRenderState && !(extEntityRenderState = (ExtEntityRenderState)class_100172).rusherhack$shouldRenderModel()) {
            return;
        }
        operation.call(new Object[]{BreezeAnimation, class_100172, class_45872, class_116593, class_120752});
    }
}

