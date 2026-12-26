/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.accessors.gui;

import net.minecraft.client.gui.screens.inventory.AbstractSignEditScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={AbstractSignEditScreen.class})
public interface IMixinAbstractSignEditScreen {
    @Accessor(value="messages")
    public String[] getMessages();
}

