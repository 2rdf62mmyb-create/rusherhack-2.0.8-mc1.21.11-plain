/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.mixin.mixins.common.network;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.core.particles.ExplosionParticleInfo;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.world.phys.Vec3;
import net.minecraft.network.protocol.game.ClientboundSetHealthPacket;
import net.minecraft.util.random.WeightedList;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.ClientLevel;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={ClientPacketListener.class})
public class MixinClientPacketListener {
    @Inject(method={"sendChat"}, at={@At(value="HEAD")}, cancellable=true)
    private void sendChat(String string, CallbackInfo callbackInfo) {
        MixinHelper.sendChatMessage(string, callbackInfo, (ClientPacketListener)ClientPacketListener.class.cast(this));
    }

    @Inject(method={"sendCommand"}, at={@At(value="HEAD")}, cancellable=true)
    private void sendCommand(String string, CallbackInfo callbackInfo) {
        MixinHelper.sendChatCommand(string, callbackInfo, (ClientPacketListener)ClientPacketListener.class.cast(this));
    }

    @Inject(method={"close"}, at={@At(value="HEAD")})
    private void onDisconnect(CallbackInfo callbackInfo) {
        MixinHelper.onDisconnect(1, callbackInfo);
    }

    @Inject(method={"handleSetHealth"}, at={@At(value="RETURN")})
    private void handleSetHealth(ClientboundSetHealthPacket class_27492, CallbackInfo callbackInfo) {
        MixinHelper.onHealthUpdate(class_27492.method_11833());
    }

    @WrapOperation(method={"handleExplosion"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/multiplayer/ClientLevel;addParticle(Lnet/minecraft/core/particles/ParticleOptions;DDDDDD)V")})
    private void addExplosionParticle(ClientLevel NarrationElementOutput, ParticleOptions class_23942, double d, double d2, double d3, double d4, double d5, double d6, Operation<Void> operation) {
        if (MixinHelper.shouldAddExplosionEffect()) {
            operation.call(new Object[]{NarrationElementOutput, class_23942, d, d2, d3, d4, d5, d6});
        }
    }

    @WrapOperation(method={"handleExplosion"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/multiplayer/ClientLevel;trackExplosionEffects(Lnet/minecraft/world/phys/Vec3;FILnet/minecraft/util/random/WeightedList;)V")})
    private void trackExplosionEffect(ClientLevel NarrationElementOutput, Vec3 VanillaChestLoot, float f, int n, WeightedList<ExplosionParticleInfo> class_60122, Operation<Void> operation) {
        if (MixinHelper.shouldAddExplosionEffect()) {
            operation.call(new Object[]{NarrationElementOutput, VanillaChestLoot, Float.valueOf(f), n, class_60122});
        }
    }
}

