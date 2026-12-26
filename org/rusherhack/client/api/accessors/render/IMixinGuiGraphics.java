/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.accessors.render;

import net.minecraft.client.gui.render.state.GuiRenderState;
import net.minecraft.client.gui.GuiGraphics;
import org.joml.Matrix3x2fStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={GuiGraphics.class})
public interface IMixinGuiGraphics {
    @Accessor(value="scissorStack")
    public GuiGraphics.class_8214 getScissorStack();

    @Accessor(value="guiRenderState")
    public GuiRenderState getGuiRenderState();

    @Accessor(value="guiRenderState")
    @Mutable
    public void setGuiRenderState(GuiRenderState var1);

    @Accessor(value="pose")
    @Mutable
    public void setPose(Matrix3x2fStack var1);
}

