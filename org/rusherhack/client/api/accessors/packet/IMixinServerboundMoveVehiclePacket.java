/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.accessors.packet;

import net.minecraft.world.phys.Vec3;
import net.minecraft.network.protocol.game.ServerboundMoveVehiclePacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={ServerboundMoveVehiclePacket.class})
public interface IMixinServerboundMoveVehiclePacket {
    @Accessor(value="position")
    @Mutable
    public void setPosition(Vec3 var1);

    @Accessor(value="yRot")
    @Mutable
    public void setYaw(float var1);

    @Accessor(value="xRot")
    @Mutable
    public void setPitch(float var1);
}

