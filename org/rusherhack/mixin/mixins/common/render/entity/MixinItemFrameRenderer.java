/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.mixin.mixins.common.render.entity;

import net.minecraft.client.renderer.entity.state.ItemFrameRenderState;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.state.CameraRenderState;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.entity.ItemFrameRenderer;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={ItemFrameRenderer.class})
public class MixinItemFrameRenderer {
    @Inject(method={"submit(Lnet/minecraft/client/renderer/entity/state/ItemFrameRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/CameraRenderState;)V"}, at={@At(value="HEAD")})
    private void preRender(ItemFrameRenderState class_100402, PoseStack class_45872, SubmitNodeCollector class_116592, CameraRenderState class_120752, CallbackInfo callbackInfo) {
        if (MixinHelper.shouldCancelItemFramePart(0)) {
            class_100402.isInvisible = true;
        }
        if (MixinHelper.shouldCancelItemFramePart(1)) {
            class_100402.item.method_65605();
        }
    }
}

