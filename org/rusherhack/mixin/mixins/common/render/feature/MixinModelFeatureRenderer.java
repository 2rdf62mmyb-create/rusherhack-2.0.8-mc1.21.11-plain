/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.mixin.mixins.common.render.feature;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.model.Model;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(value={ModelFeatureRenderer.class})
public class MixinModelFeatureRenderer {
    @WrapOperation(method={"renderModel"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/model/Model;renderToBuffer(Lcom/mojang/blaze3d/vertex/PoseStack;Lcom/mojang/blaze3d/vertex/VertexConsumer;III)V", ordinal=0)})
    private void onRenderBaseModel(Model class_38792, PoseStack class_45872, VertexConsumer class_45882, int n, int n2, int n3, Operation<Void> operation) {
        if (!MixinHelper.shouldCancelBaseFeatureRendering()) {
            operation.call(new Object[]{class_38792, class_45872, class_45882, n, n2, n3});
        }
    }
}

