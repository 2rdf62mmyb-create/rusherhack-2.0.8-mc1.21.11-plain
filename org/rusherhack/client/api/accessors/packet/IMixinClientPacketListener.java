/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.accessors.packet;

import java.util.Map;
import java.util.UUID;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.network.chat.SignedMessageChain;
import net.minecraft.network.chat.LastSeenMessagesTracker;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={ClientPacketListener.class})
public interface IMixinClientPacketListener {
    @Accessor(value="lastSeenMessages")
    public LastSeenMessagesTracker getLastSeenMessages();

    @Accessor(value="signedMessageEncoder")
    public SignedMessageChain.class_7612 getSignedMessageEncoder();

    @Accessor(value="playerInfoMap")
    public Map<UUID, net.minecraft.client.multiplayer.PlayerInfo> getPlayerInfoMap();
}

