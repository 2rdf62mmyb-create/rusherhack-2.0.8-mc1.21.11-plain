/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.mixin.mixins.common.entity;

import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.world.entity.player.PlayerSkin;
import org.jetbrains.annotations.Nullable;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={AbstractClientPlayer.class})
public abstract class MixinAbstractClientPlayer {
    @Shadow
    @Nullable
    protected abstract net.minecraft.client.multiplayer.PlayerInfo method_3123();

    @Inject(method={"getSkin"}, at={@At(value="RETURN")}, cancellable=true)
    private void getPlayerSkin(CallbackInfoReturnable<PlayerSkin> callbackInfoReturnable) {
        MixinHelper.getPlayerSkin(callbackInfoReturnable, (AbstractClientPlayer)AbstractClientPlayer.class.cast(this), this.method_3123());
    }
}

