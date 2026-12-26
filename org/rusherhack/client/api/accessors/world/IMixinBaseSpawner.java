/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.accessors.world;

import net.minecraft.world.level.BaseSpawner;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={BaseSpawner.class})
public interface IMixinBaseSpawner {
    @Accessor(value="spawnDelay")
    public int getSpawnDelay();
}

