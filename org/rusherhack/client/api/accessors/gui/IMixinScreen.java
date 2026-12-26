/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.accessors.gui;

import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.components.Renderable;
import net.minecraft.client.gui.screens.Screen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(value={Screen.class})
public interface IMixinScreen {
    @Accessor(value="initialized")
    public boolean isInitialized();

    @Invoker(value="addRenderableWidget")
    public <T extends GuiEventListener & Renderable> T invokeAddRenderableWidget(T var1);

    @Invoker(value="removeWidget")
    public void invokeRemoveWidget(GuiEventListener var1);
}

