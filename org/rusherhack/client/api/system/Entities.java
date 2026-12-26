/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.system;

import net.minecraft.world.entity.Entity;

public interface Entities {
    public boolean isProjectileEntity(Entity var1);

    public boolean isHostileMob(Entity var1);

    public boolean isPassiveMob(Entity var1);

    public boolean isVehicleEntity(Entity var1);

    public boolean isNeutralMob(Entity var1);
}

