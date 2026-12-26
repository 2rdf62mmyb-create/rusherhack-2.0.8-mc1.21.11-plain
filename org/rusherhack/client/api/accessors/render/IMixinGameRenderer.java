/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.accessors.render;

import net.minecraft.client.gui.render.GuiRenderer;
import net.minecraft.client.Camera;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.fog.FogRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(value={GameRenderer.class})
public interface IMixinGameRenderer {
    @Accessor(value="renderBlockOutline")
    public void setRenderBlockOutline(boolean var1);

    @Accessor(value="fogRenderer")
    public FogRenderer getFogRenderer();

    @Accessor(value="guiRenderer")
    public GuiRenderer getGuiRenderer();

    @Invoker(value="bobView")
    public void invokeBobView(PoseStack var1, float var2);

    @Invoker(value="getFov")
    public float invokeGetFov(Camera var1, float var2, boolean var3);
}

