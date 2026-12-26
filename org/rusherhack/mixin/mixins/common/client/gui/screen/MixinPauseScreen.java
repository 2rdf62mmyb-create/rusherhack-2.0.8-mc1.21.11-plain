/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.mixin.mixins.common.client.gui.screen;

import net.minecraft.client.gui.screens.PauseScreen;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={PauseScreen.class})
public class MixinPauseScreen {
    @Inject(method={"lambda$createPauseMenu$7"}, at={@At(value="HEAD")}, cancellable=true)
    private void onDisconnect(CallbackInfo callbackInfo) {
        MixinHelper.onDisconnect(-1, callbackInfo);
    }
}

