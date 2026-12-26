/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.accessors.packet;

import net.minecraft.world.InteractionHand;
import net.minecraft.network.protocol.game.ServerboundUseItemOnPacket;
import net.minecraft.world.phys.BlockHitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={ServerboundUseItemOnPacket.class})
public interface IMixinServerboundUseItemOnPacket {
    @Accessor(value="blockHit")
    @Mutable
    public void setBlockHit(BlockHitResult var1);

    @Accessor(value="hand")
    @Mutable
    public void setHand(InteractionHand var1);
}

