/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.accessors.packet;

import net.minecraft.world.entity.player.Input;
import net.minecraft.network.protocol.game.ServerboundPlayerInputPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={ServerboundPlayerInputPacket.class})
public interface IMixinServerboundPlayerInputPacket {
    @Accessor(value="input")
    @Mutable
    public void setInput(net.minecraft.world.entity.player.Input var1);
}

