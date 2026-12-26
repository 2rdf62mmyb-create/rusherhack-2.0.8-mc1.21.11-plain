/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.mixin.mixins.common.client.gui;

import java.util.List;
import net.minecraft.resources.Identifier;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipPositioner;
import org.jetbrains.annotations.Nullable;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={GuiGraphics.class})
public class MixinGuiGraphics {
    @Inject(method={"renderTooltip"}, at={@At(value="HEAD")}, cancellable=true)
    private void preRenderTooltip(Font PackMetadataSection, List<ClientTooltipComponent> list, int n, int n2, ClientTooltipPositioner class_80002, @Nullable Identifier class_29602, CallbackInfo callbackInfo) {
        MixinHelper.onRenderTooltip((GuiGraphics)GuiGraphics.class.cast(this), list, n, n2, class_80002, -1, callbackInfo);
    }

    @Inject(method={"renderTooltip"}, at={@At(value="TAIL")}, cancellable=true)
    private void postRenderTooltip(Font PackMetadataSection, List<ClientTooltipComponent> list, int n, int n2, ClientTooltipPositioner class_80002, @Nullable Identifier class_29602, CallbackInfo callbackInfo) {
        MixinHelper.onRenderTooltip((GuiGraphics)GuiGraphics.class.cast(this), list, n, n2, class_80002, 1, callbackInfo);
    }
}

