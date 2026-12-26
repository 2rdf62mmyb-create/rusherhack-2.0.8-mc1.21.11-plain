/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.accessors.entity;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.FireworkRocketEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={FireworkRocketEntity.class})
public interface IMixinFireworkRocketEntity {
    @Accessor(value="attachedToEntity")
    public LivingEntity getAttachedEntity();

    @Accessor(value="life")
    public int getLife();

    @Accessor(value="lifetime")
    public int getLifeTime();
}

