/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.mixin.mixins.common.render.entity;

import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.entity.player.AvatarRenderer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.state.CameraRenderState;
import net.minecraft.world.phys.Vec3;
import com.mojang.blaze3d.vertex.PoseStack;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={AvatarRenderer.class})
public class MixinAvatarRenderer {
    @Inject(method={"submitNameTag"}, at={@At(value="HEAD")}, cancellable=true)
    private void preSubmitNametag(AvatarRenderState class_100552, PoseStack class_45872, SubmitNodeCollector class_116592, CameraRenderState class_120752, CallbackInfo callbackInfo) {
        if (class_100552.nameTag != null) {
            class_100552.nameTag = MixinHelper.onRenderEntityNametag(MixinHelper.getCurrentRenderEntity(), class_100552.nameTag, class_45872, class_116592, class_100552.lightCoords, callbackInfo, -1);
        }
    }

    @Inject(method={"submitNameTag"}, at={@At(value="RETURN")}, cancellable=true)
    private void postSubmitNametag(AvatarRenderState class_100552, PoseStack class_45872, SubmitNodeCollector class_116592, CameraRenderState class_120752, CallbackInfo callbackInfo) {
        if (class_100552.nameTag != null) {
            MixinHelper.onRenderEntityNametag(MixinHelper.getCurrentRenderEntity(), class_100552.nameTag, class_45872, class_116592, class_100552.lightCoords, callbackInfo, 1);
        }
    }

    @Redirect(method={"extractFlightData"}, at=@At(value="INVOKE", target="Lnet/minecraft/world/phys/Vec3;horizontalDistanceSqr()D"))
    private double getSpin(Vec3 VanillaChestLoot) {
        if (MixinHelper.shouldCancelElytraSpin()) {
            return 0.0;
        }
        return VanillaChestLoot.method_37268();
    }
}

