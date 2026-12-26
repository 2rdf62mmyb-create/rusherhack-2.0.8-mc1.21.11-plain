/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.accessors.client;

import io.netty.channel.Channel;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandlerContext;
import net.minecraft.network.Connection;
import net.minecraft.network.PacketListener;
import net.minecraft.network.protocol.Packet;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(value={net.minecraft.network.Connection.class})
public interface IMixinConnection {
    @Accessor(value="channel")
    public Channel getChannel();

    @Invoker(value="doSendPacket")
    public void invokeDoSendPacket(Packet<?> var1, @Nullable ChannelFutureListener var2, boolean var3);

    @Invoker(value="channelRead0")
    public void invokeChannelRead0(ChannelHandlerContext var1, Packet<?> var2);

    @Invoker(value="genericsFtw")
    public static <T extends PacketListener> void invokeGenericsFtw(Packet<T> class_25962, PacketListener class_25472) {
    }
}

