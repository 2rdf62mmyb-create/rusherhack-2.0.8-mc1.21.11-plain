/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.accessors.render;

import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.ByteBufferBuilder;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(value={BufferBuilder.class})
public interface IMixinBufferBuilder {
    @Accessor(value="building")
    public boolean isBuilding();

    @Accessor(value="buffer")
    public ByteBufferBuilder getBuffer();

    @Accessor(value="vertexPointer")
    public long getVertexPointer();

    @Invoker(value="beginVertex")
    public long invokeBeginVertex();

    @Accessor(value="format")
    public VertexFormat getFormat();
}

