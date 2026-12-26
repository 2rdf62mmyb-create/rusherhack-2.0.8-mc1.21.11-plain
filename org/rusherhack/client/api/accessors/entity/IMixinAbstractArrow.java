/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.accessors.entity;

import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(value={AbstractArrow.class})
public interface IMixinAbstractArrow {
    @Invoker(value="isInGround")
    public boolean rh_invokeIsInGround();
}

