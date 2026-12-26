/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.accessors.entity;

import net.minecraft.world.entity.projectile.ThrowableProjectile;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(value={ThrowableProjectile.class})
public interface IMixinThrowableProjectile {
    @Invoker(value="getDefaultGravity")
    public double invokeGetGravity();
}

