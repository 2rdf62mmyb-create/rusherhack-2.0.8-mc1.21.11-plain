/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.accessors.render;

import net.minecraft.client.renderer.MultiBufferSource;
import com.mojang.blaze3d.vertex.ByteBufferBuilder;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={MultiBufferSource.class_4598.class})
public interface IMixinMultiBufferSource$BufferSource {
    @Accessor(value="sharedBuffer")
    public ByteBufferBuilder getSharedBuffer();

    @Accessor(value="sharedBuffer")
    @Mutable
    public void setSharedBuffer(ByteBufferBuilder var1);
}

