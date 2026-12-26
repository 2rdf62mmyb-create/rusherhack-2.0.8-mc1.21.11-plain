/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.accessors.packet;

import net.minecraft.network.protocol.game.ClientboundEntityEventPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={ClientboundEntityEventPacket.class})
public interface IMixinClientboundEntityEventPacket {
    @Accessor(value="entityId")
    public int getEntityId();
}

