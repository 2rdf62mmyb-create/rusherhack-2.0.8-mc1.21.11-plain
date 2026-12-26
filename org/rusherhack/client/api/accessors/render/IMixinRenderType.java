/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.accessors.render;

import net.minecraft.client.renderer.rendertype.RenderSetup;
import net.minecraft.client.renderer.rendertype.RenderType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={RenderType.class})
public interface IMixinRenderType {
    @Accessor(value="state")
    public RenderSetup getRenderSetup();
}

