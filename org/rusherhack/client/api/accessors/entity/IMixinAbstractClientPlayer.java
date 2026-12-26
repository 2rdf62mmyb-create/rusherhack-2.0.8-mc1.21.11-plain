/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.accessors.entity;

import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.client.player.AbstractClientPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(value={AbstractClientPlayer.class})
public interface IMixinAbstractClientPlayer {
    @Accessor(value="playerInfo")
    public void setPlayerInfo(net.minecraft.client.multiplayer.PlayerInfo var1);

    @Invoker(value="getPlayerInfo")
    public net.minecraft.client.multiplayer.PlayerInfo invokeGetPlayerInfo();
}

