/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.mixin.mixins.common.render.entity;

import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.state.CameraRenderState;
import net.minecraft.world.entity.Entity;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.entity.EntityRenderer;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={EntityRenderer.class})
public class MixinEntityRenderer<T extends Entity, S extends EntityRenderState> {
    @Inject(method={"submitNameTag"}, at={@At(value="HEAD")}, cancellable=true)
    private void preSubmitNametag(S s, PoseStack class_45872, SubmitNodeCollector class_116592, CameraRenderState class_120752, CallbackInfo callbackInfo) {
        if (((EntityRenderState)s).nameTag != null) {
            ((EntityRenderState)s).nameTag = MixinHelper.onRenderEntityNametag(MixinHelper.getCurrentRenderEntity(), ((EntityRenderState)s).nameTag, class_45872, class_116592, ((EntityRenderState)s).lightCoords, callbackInfo, -1);
        }
    }

    @Inject(method={"submitNameTag"}, at={@At(value="RETURN")}, cancellable=true)
    private void postSubmitNametag(S s, PoseStack class_45872, SubmitNodeCollector class_116592, CameraRenderState class_120752, CallbackInfo callbackInfo) {
        if (((EntityRenderState)s).nameTag != null) {
            MixinHelper.onRenderEntityNametag(MixinHelper.getCurrentRenderEntity(), ((EntityRenderState)s).nameTag, class_45872, class_116592, ((EntityRenderState)s).lightCoords, callbackInfo, 1);
        }
    }

    @Inject(method={"shouldShowName"}, at={@At(value="RETURN")}, cancellable=true)
    private void shouldShowName(T t, double d, CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
        MixinHelper.shouldShowEntityNametag(t, callbackInfoReturnable);
    }

    @Inject(method={"createRenderState(Lnet/minecraft/world/entity/Entity;F)Lnet/minecraft/client/renderer/entity/state/EntityRenderState;"}, at={@At(value="RETURN")})
    private void extractRenderState(T t, float f, CallbackInfoReturnable<EntityRenderState> callbackInfoReturnable) {
        MixinHelper.onRenderEntityState(t, f, callbackInfoReturnable);
    }
}

