/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.accessors.world;

import net.minecraft.world.level.block.entity.BeaconBlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={BeaconBlockEntity.class})
public interface IMixinBeaconBlockEntity {
    @Accessor(value="levels")
    public int getLevels();
}

