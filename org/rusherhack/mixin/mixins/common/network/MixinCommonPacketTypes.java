/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.mixin.mixins.common.network;

import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.PacketFlow;
import net.minecraft.network.protocol.common.ClientCommonPacketListener;
import net.minecraft.network.protocol.common.ServerCommonPacketListener;
import net.minecraft.network.protocol.PacketType;
import net.minecraft.network.protocol.common.CommonPacketTypes;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={CommonPacketTypes.class})
public class MixinCommonPacketTypes {
    @Inject(method={"createClientbound"}, at={@At(value="RETURN")})
    private static <T extends Packet<ClientCommonPacketListener>> void createClientbound(String string, CallbackInfoReturnable<PacketType<T>> callbackInfoReturnable) {
        PacketType class_91452 = (PacketType)callbackInfoReturnable.getReturnValue();
        MixinHelper.onRegisterPacket(PacketFlow.CLIENTBOUND, class_91452);
    }

    @Inject(method={"createServerbound"}, at={@At(value="RETURN")})
    private static <T extends Packet<ServerCommonPacketListener>> void createServerbound(String string, CallbackInfoReturnable<PacketType<T>> callbackInfoReturnable) {
        PacketType class_91452 = (PacketType)callbackInfoReturnable.getReturnValue();
        MixinHelper.onRegisterPacket(PacketFlow.SERVERBOUND, class_91452);
    }
}

