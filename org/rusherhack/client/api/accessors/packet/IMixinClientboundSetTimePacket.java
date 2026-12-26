/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.accessors.packet;

import net.minecraft.network.protocol.game.ClientboundSetTimePacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={ClientboundSetTimePacket.class})
public interface IMixinClientboundSetTimePacket {
    @Mutable
    @Accessor(value="dayTime")
    public void setDayTime(long var1);
}

