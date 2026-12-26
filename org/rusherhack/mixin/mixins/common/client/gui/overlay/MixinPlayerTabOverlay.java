/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.mixin.mixins.common.client.gui.overlay;

import java.util.Comparator;
import java.util.List;
import net.minecraft.network.chat.Component;
import net.minecraft.client.Options;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.PlayerTabOverlay;
import net.minecraft.client.multiplayer.PlayerInfo;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={PlayerTabOverlay.class})
public class MixinPlayerTabOverlay {
    @Shadow
    @Final
    private static Comparator<net.minecraft.client.multiplayer.PlayerInfo> PLAYER_COMPARATOR;

    @Inject(method={"getPlayerInfos"}, at={@At(value="RETURN")}, cancellable=true)
    private void getPlayerInfos(CallbackInfoReturnable<List<net.minecraft.client.multiplayer.PlayerInfo>> callbackInfoReturnable) {
        MixinHelper.getTabListPlayers(callbackInfoReturnable, PLAYER_COMPARATOR);
    }

    @Inject(method={"getNameForDisplay"}, at={@At(value="RETURN")}, cancellable=true)
    private void decorateName(net.minecraft.client.multiplayer.PlayerInfo ServerMetricsSamplersProvider, CallbackInfoReturnable<Component> callbackInfoReturnable) {
        MixinHelper.decorateName(ServerMetricsSamplersProvider, callbackInfoReturnable);
    }

    @Redirect(method={"render"}, at=@At(value="INVOKE", target="Lnet/minecraft/client/Options;getBackgroundColor(I)I"))
    private int getTablistItemColor(Options ReplaceBlockFeature, int n) {
        return MixinHelper.getTabListItemColor(ReplaceBlockFeature, n);
    }

    @ModifyConstant(method={"render"}, constant={@Constant(intValue=20)}, require=0)
    private int changeHeight(int n) {
        return MixinHelper.getTabListHeight(n);
    }

    @ModifyConstant(method={"render"}, constant={@Constant(intValue=-2147483648)})
    private int changeBackgroundColor(int n) {
        return MixinHelper.getTabListBackgroundColor(n);
    }

    @Inject(method={"renderPingIcon"}, at={@At(value="HEAD")}, cancellable=true)
    private void renderPingIcon(GuiGraphics class_3322, int n, int n2, int n3, net.minecraft.client.multiplayer.PlayerInfo ServerMetricsSamplersProvider, CallbackInfo callbackInfo) {
        MixinHelper.onRenderTablistPingIcon(class_3322, n + n2, n3, ServerMetricsSamplersProvider, callbackInfo);
    }
}

