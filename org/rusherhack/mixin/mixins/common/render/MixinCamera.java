/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.mixin.mixins.common.render;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.client.Camera;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={Camera.class})
public class MixinCamera {
    @Inject(method={"setup"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/Camera;setPosition(DDD)V", ordinal=0, shift=At.Shift.AFTER)})
    private void onCameraSetup(Level class_19372, Entity class_12972, boolean bl, boolean bl2, float f, CallbackInfo callbackInfo) {
        MixinHelper.onCameraSetup((Camera)Camera.class.cast(this), class_12972, 0);
    }

    @Inject(method={"getMaxZoom"}, at={@At(value="RETURN")}, cancellable=true)
    private void onGetMaxZoom(float f, CallbackInfoReturnable<Float> callbackInfoReturnable) {
        MixinHelper.getCameraDistance((Camera)Camera.class.cast(this), callbackInfoReturnable);
    }
}

