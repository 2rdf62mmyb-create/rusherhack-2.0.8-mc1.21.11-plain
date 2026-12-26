/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.mixin.mixins.common.render.blaze3d;

import com.mojang.blaze3d.vertex.VertexFormatElement;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.VertexConsumer;
import org.lwjgl.system.MemoryUtil;
import org.rusherhack.mixin.duck.ExtBufferBuilder;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(value={BufferBuilder.class})
public abstract class MixinBufferBuilder
implements ExtBufferBuilder {
    @Shadow
    private static void method_60797(long l, int n) {
    }

    @Shadow
    protected abstract long method_60798(VertexFormatElement var1);

    @Override
    public VertexConsumer rusherhack$setRadius(float f) {
        long l = this.method_60798(RADIUS_VERTEX_ATTRIBUTE_ELEMENT);
        if (l != -1L) {
            MemoryUtil.memPutFloat((long)l, (float)f);
        }
        return (VertexConsumer)BufferBuilder.class.cast(this);
    }

    @Override
    public VertexConsumer rusherhack$setOutlineColor(int n) {
        long l = this.method_60798(OUTLINE_COLOR_VERTEX_ATTRIBUTE_ELEMENT);
        if (l != -1L) {
            MixinBufferBuilder.method_60797(l, n);
        }
        return (VertexConsumer)BufferBuilder.class.cast(this);
    }

    @Override
    public VertexConsumer rusherhack$setLocalCoord(float f, float f2) {
        long l = this.method_60798(LOCAL_COORD_VERTEX_ATTRIBUTE_ELEMENT);
        if (l != -1L) {
            MemoryUtil.memPutFloat((long)l, (float)f);
            MemoryUtil.memPutFloat((long)(l + 4L), (float)f2);
        }
        return (VertexConsumer)BufferBuilder.class.cast(this);
    }

    @Override
    public VertexConsumer rusherhack$setDimensions(float f, float f2) {
        long l = this.method_60798(DIMENSIONS_VERTEX_ATTRIBUTE_ELEMENT);
        if (l != -1L) {
            MemoryUtil.memPutFloat((long)l, (float)f);
            MemoryUtil.memPutFloat((long)(l + 4L), (float)f2);
        }
        return (VertexConsumer)BufferBuilder.class.cast(this);
    }
}

