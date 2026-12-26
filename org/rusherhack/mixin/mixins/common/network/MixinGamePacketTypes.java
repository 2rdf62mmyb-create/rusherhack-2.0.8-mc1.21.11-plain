/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.mixin.mixins.common.network;

import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.PacketFlow;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ServerGamePacketListener;
import net.minecraft.network.protocol.game.GamePacketTypes;
import net.minecraft.network.protocol.PacketType;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={GamePacketTypes.class})
public class MixinGamePacketTypes {
    @Inject(method={"createClientbound"}, at={@At(value="RETURN")})
    private static <T extends Packet<ClientGamePacketListener>> void createClientbound(String string, CallbackInfoReturnable<PacketType<T>> callbackInfoReturnable) {
        PacketType class_91452 = (PacketType)callbackInfoReturnable.getReturnValue();
        MixinHelper.onRegisterPacket(PacketFlow.CLIENTBOUND, class_91452);
    }

    @Inject(method={"createServerbound"}, at={@At(value="RETURN")})
    private static <T extends Packet<ServerGamePacketListener>> void createServerbound(String string, CallbackInfoReturnable<PacketType<T>> callbackInfoReturnable) {
        PacketType class_91452 = (PacketType)callbackInfoReturnable.getReturnValue();
        MixinHelper.onRegisterPacket(PacketFlow.SERVERBOUND, class_91452);
    }
}

