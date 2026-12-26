/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.mixin.mixins.common.render.feature;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.renderer.feature.ModelPartFeatureRenderer;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.geom.ModelPart;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(value={ModelPartFeatureRenderer.class})
public class MixinModelPartFeatureRenderer {
    @WrapOperation(method={"render"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/model/geom/ModelPart;render(Lcom/mojang/blaze3d/vertex/PoseStack;Lcom/mojang/blaze3d/vertex/VertexConsumer;III)V", ordinal=0)})
    private void onRenderBaseModelPart(ModelPart class_6302, PoseStack class_45872, VertexConsumer class_45882, int n, int n2, int n3, Operation<Void> operation) {
        if (!MixinHelper.shouldCancelBaseFeatureRendering()) {
            operation.call(new Object[]{class_6302, class_45872, class_45882, n, n2, n3});
        }
    }
}

