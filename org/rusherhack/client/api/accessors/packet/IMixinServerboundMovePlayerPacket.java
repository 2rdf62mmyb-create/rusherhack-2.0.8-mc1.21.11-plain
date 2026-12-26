/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.accessors.packet;

import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={ServerboundMovePlayerPacket.class})
public interface IMixinServerboundMovePlayerPacket {
    @Accessor(value="x")
    @Mutable
    public void setX(double var1);

    @Accessor(value="y")
    @Mutable
    public void setY(double var1);

    @Accessor(value="z")
    @Mutable
    public void setZ(double var1);

    @Accessor(value="yRot")
    @Mutable
    public void setYaw(float var1);

    @Accessor(value="xRot")
    @Mutable
    public void setPitch(float var1);

    @Accessor(value="onGround")
    @Mutable
    public void setOnGround(boolean var1);
}

