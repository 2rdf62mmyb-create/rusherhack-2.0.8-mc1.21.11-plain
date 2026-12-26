/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.accessors.gui;

import net.minecraft.client.gui.screens.PauseScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(value={PauseScreen.class})
public interface IMixinPauseScreen {
    @Invoker(value="lambda$createPauseMenu$6")
    public void disconnect();
}

