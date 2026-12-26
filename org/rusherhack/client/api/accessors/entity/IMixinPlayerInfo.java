/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.accessors.entity;

import net.minecraft.world.level.GameType;
import net.minecraft.client.multiplayer.PlayerInfo;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(value={net.minecraft.client.multiplayer.PlayerInfo.class})
public interface IMixinPlayerInfo {
    @Invoker(value="setGameMode")
    public void invokeSetGameMode(GameType var1);
}

