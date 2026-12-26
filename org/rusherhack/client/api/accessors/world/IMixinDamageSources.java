/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.accessors.world;

import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.damagesource.DamageSources;
import net.minecraft.world.damagesource.DamageType;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(value={DamageSources.class})
public interface IMixinDamageSources {
    @Invoker(value="source")
    public DamageSource invokeSource(ResourceKey<DamageType> var1, @Nullable Entity var2, @Nullable Entity var3);
}

