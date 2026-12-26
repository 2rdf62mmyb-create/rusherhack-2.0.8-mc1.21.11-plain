/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.accessors.gui;

import net.minecraft.world.inventory.Slot;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={AbstractContainerScreen.class})
public interface IMixinAbstractContainerScreen {
    @Accessor(value="hoveredSlot")
    public Slot getHoveredSlot();

    @Accessor(value="imageWidth")
    public int getImageWidth();

    @Accessor(value="imageHeight")
    public int getImageHeight();
}

