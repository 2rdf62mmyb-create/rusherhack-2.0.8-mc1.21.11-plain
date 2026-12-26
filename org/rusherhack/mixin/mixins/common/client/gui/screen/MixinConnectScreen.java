/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.mixin.mixins.common.client.gui.screen;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.ConnectScreen;
import net.minecraft.client.multiplayer.resolver.ServerAddress;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.multiplayer.TransferState;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={ConnectScreen.class})
public class MixinConnectScreen {
    @Inject(method={"connect"}, at={@At(value="HEAD")})
    private void onConnect(Minecraft class_3102, ServerAddress class_6392, ServerData class_6422, TransferState class_91122, CallbackInfo callbackInfo) {
        MixinHelper.onConnectToServer(class_6392, class_6422);
    }
}

