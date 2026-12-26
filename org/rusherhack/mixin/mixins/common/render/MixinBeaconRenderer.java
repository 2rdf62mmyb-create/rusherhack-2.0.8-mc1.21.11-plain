/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.mixin.mixins.common.render;

import net.minecraft.client.renderer.blockentity.BeaconRenderer;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={BeaconRenderer.class})
public class MixinBeaconRenderer {
    @Inject(method={"submitBeaconBeam(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/resources/Identifier;FFIIIFF)V"}, at={@At(value="HEAD")}, cancellable=true)
    private static void onRenderBeaconBeam(CallbackInfo callbackInfo) {
        MixinHelper.onRenderBeaconBeam(callbackInfo);
    }
}

