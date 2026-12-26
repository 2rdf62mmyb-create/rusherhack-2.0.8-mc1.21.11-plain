/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.mixin.mixins.common.render.model;

import java.awt.Color;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.geom.ModelPart;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={ModelPart.class})
public class MixinModelPart {
    @Unique
    private Color rh_currentModelColor = null;

    @Inject(method={"render(Lcom/mojang/blaze3d/vertex/PoseStack;Lcom/mojang/blaze3d/vertex/VertexConsumer;III)V"}, at={@At(value="HEAD")})
    private void preRenderModelPart(PoseStack class_45872, VertexConsumer class_45882, int n, int n2, int n3, CallbackInfo callbackInfo) {
        this.rh_currentModelColor = MixinHelper.getCurrentModelColor();
    }

    @ModifyVariable(method={"render(Lcom/mojang/blaze3d/vertex/PoseStack;Lcom/mojang/blaze3d/vertex/VertexConsumer;III)V"}, at=@At(value="FIELD", target="Lnet/minecraft/client/model/geom/ModelPart;visible:Z", shift=At.Shift.BEFORE), argsOnly=true, ordinal=2, require=0)
    private int modifyColor(int n) {
        if (this.rh_currentModelColor != null) {
            return this.rh_currentModelColor.getRGB();
        }
        return n;
    }
}

