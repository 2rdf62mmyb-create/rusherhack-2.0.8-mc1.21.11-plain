/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.mixin.mixins.common.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import org.jetbrains.annotations.Nullable;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={Minecraft.class})
public class MixinMinecraft {
    @Unique
    private Screen toScreen = null;

    @Inject(method={"<init>"}, at={@At(value="RETURN")})
    private void postStartGame(CallbackInfo callbackInfo) {
        MixinHelper.postGameStart();
    }

    @Inject(method={"close"}, at={@At(value="HEAD")})
    private void shutdown(CallbackInfo callbackInfo) {
        MixinHelper.onGameShutdown();
    }

    @Inject(method={"continueAttack"}, at={@At(value="HEAD")})
    private void onContinueAttackHead(boolean bl, CallbackInfo callbackInfo) {
        MixinHelper.multiTaskHook(-1, null);
    }

    @Inject(method={"continueAttack"}, at={@At(value="RETURN")})
    private void onContinueAttackReturn(boolean bl, CallbackInfo callbackInfo) {
        MixinHelper.multiTaskHook(1, null);
    }

    @Redirect(method={"startUseItem"}, at=@At(value="INVOKE", target="Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;isDestroying()Z"), require=0)
    private boolean isPlayerDestroying(MultiPlayerGameMode class_6362) {
        return MixinHelper.isPlayerDestroyingBlock(class_6362);
    }

    @Inject(method={"stop"}, at={@At(value="HEAD")}, cancellable=true)
    private void stop(CallbackInfo callbackInfo) {
        MixinHelper.onGameStop(callbackInfo);
    }

    @Inject(method={"tick"}, at={@At(value="HEAD")})
    private void preTick(CallbackInfo callbackInfo) {
        MixinHelper.onTick(-1);
    }

    @Inject(method={"tick"}, at={@At(value="RETURN")})
    private void postTick(CallbackInfo callbackInfo) {
        MixinHelper.onTick(1);
    }

    @Inject(method={"resizeDisplay"}, at={@At(value="RETURN")})
    private void resizeDisplay(CallbackInfo callbackInfo) {
        MixinHelper.resizeDisplay();
    }

    @Inject(method={"setLevel"}, at={@At(value="HEAD")})
    private void preWorldLoad(CallbackInfo callbackInfo) {
        MixinHelper.loadWorld(true);
    }

    @Inject(method={"setLevel"}, at={@At(value="RETURN")})
    private void postWorldLoad(CallbackInfo callbackInfo) {
        MixinHelper.loadWorld(false);
    }

    @Inject(method={"setScreen"}, at={@At(value="HEAD")}, cancellable=true)
    private void preSetScreen(@Nullable Screen class_4372, CallbackInfo callbackInfo) {
        this.toScreen = MixinHelper.onSetScreen(class_4372, callbackInfo, -1);
    }

    @ModifyVariable(method={"setScreen"}, at=@At(value="FIELD", target="Lnet/minecraft/client/Minecraft;screen:Lnet/minecraft/client/gui/screens/Screen;", ordinal=0), ordinal=0, argsOnly=true)
    private Screen modifyScreen(Screen class_4372) {
        Screen class_4373 = this.toScreen;
        if (class_4373 != null) {
            this.toScreen = null;
            return class_4373;
        }
        return class_4372;
    }
}

