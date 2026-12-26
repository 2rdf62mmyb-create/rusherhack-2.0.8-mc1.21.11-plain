/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.accessors.gui;

import net.minecraft.client.gui.screens.DisconnectedScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.DisconnectionDetails;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={DisconnectedScreen.class})
public interface IMixinDisconnectedScreen {
    @Accessor(value="parent")
    public Screen getParent();

    @Accessor(value="details")
    public DisconnectionDetails getDetails();
}

