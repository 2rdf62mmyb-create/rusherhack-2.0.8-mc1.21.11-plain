/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.accessors.entity;

import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(value={LivingEntity.class})
public interface IMixinLivingEntity {
    @Accessor(value="noJumpDelay")
    public int getNoJumpDelay();

    @Accessor(value="noJumpDelay")
    public void setNoJumpDelay(int var1);

    @Accessor(value="attackStrengthTicker")
    public int getAttackStrengthTicker();

    @Invoker(value="calculateFallDamage")
    public int invokeCalculateFallDamage(double var1, float var3);
}

