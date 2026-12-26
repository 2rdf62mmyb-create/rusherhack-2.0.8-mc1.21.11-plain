/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.accessors.packet;

import net.minecraft.world.phys.Vec3;
import net.minecraft.network.protocol.game.ClientboundSetEntityMotionPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={ClientboundSetEntityMotionPacket.class})
public interface IMixinClientboundSetEntityMotionPacket {
    @Accessor(value="movement")
    public Vec3 getMotion();

    @Accessor(value="movement")
    @Mutable
    public void setMotion(Vec3 var1);
}

