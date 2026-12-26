/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.mixin.mixins.common.render;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.VertexFormat;
import net.minecraft.client.gui.render.GuiRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(value={GuiRenderer.class})
public class MixinGuiRenderer {
    @WrapOperation(method={"executeDraw"}, at={@At(value="INVOKE", target="Lcom/mojang/blaze3d/systems/RenderPass;setIndexBuffer(Lcom/mojang/blaze3d/buffers/GpuBuffer;Lcom/mojang/blaze3d/vertex/VertexFormat$IndexType;)V")})
    private void onExecuteDraw(RenderPass renderPass, GpuBuffer gpuBuffer, VertexFormat.class_5595 class_55952, Operation<Void> operation, @Local(ordinal=0) GuiRenderer.class_11230 class_112302) {
        VertexFormat.class_5596 class_55962 = class_112302.mode();
        if (class_55962 != VertexFormat.class_5596.field_27382) {
            RenderSystem.class_5590 class_55902 = RenderSystem.getSequentialBuffer((VertexFormat.class_5596)class_55962);
            operation.call(new Object[]{renderPass, class_55902.method_68274(class_112302.indexCount()), class_55902.method_31924()});
            return;
        }
        operation.call(new Object[]{renderPass, gpuBuffer, class_55952});
    }
}

