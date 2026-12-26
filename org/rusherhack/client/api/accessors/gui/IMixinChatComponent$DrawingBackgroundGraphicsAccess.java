/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.accessors.gui;

import net.minecraft.client.gui.GuiGraphics;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(targets={"net.minecraft.client.gui.components.ChatComponent$DrawingBackgroundGraphicsAccess"})
public interface IMixinChatComponent$DrawingBackgroundGraphicsAccess {
    @Accessor(value="graphics")
    public GuiGraphics rusherhack$getGraphics();
}

