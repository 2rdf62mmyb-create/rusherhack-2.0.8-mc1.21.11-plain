/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.accessors.entity;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.entity.EntityDimensions;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(value={Entity.class})
public interface IMixinEntity {
    @Accessor(value="onGround")
    public void setOnGround(boolean var1);

    @Accessor
    public EntityDimensions getDimensions();

    @Accessor
    public Vec3 getStuckSpeedMultiplier();

    @Accessor(value="stuckSpeedMultiplier")
    public void setStuckSpeedMultiplier(Vec3 var1);

    @Accessor(value="wasTouchingWater")
    public void setTouchingWater(boolean var1);

    @Invoker(value="collide")
    public Vec3 callCollide(Vec3 var1);

    @Invoker(value="getSharedFlag")
    public boolean invokeGetSharedFlag(int var1);

    @Invoker(value="setSharedFlag")
    public void invokeSetSharedFlag(int var1, boolean var2);

    @Invoker(value="calculateViewVector")
    public Vec3 invokeCalculateViewVector(float var1, float var2);

    @Invoker(value="canAddPassenger")
    public boolean invokeCanAddPassenger(Entity var1);
}

